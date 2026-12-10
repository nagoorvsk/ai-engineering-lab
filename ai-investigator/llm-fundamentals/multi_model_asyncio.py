import time
import ollama
import anthropic
import pandas as pd
import os
import asyncio

from pathlib import Path
from dotenv import load_dotenv

load_dotenv()
SYSTEM = "Answer in 2 sentences"
QUESTION = "Explain about Python programming"

async def invoke_ollama():
    start = time.perf_counter()   
    ollama_client = ollama.AsyncClient()
    try:
        response = await ollama_client.chat(model="qwen3.5:4b", messages=[
            {"role":"system", "content": SYSTEM},
            {"role":"user", "content": QUESTION}], 
            think=False)
    except ConnectionError:
        print("Ollama error: not running")
        return
    except ollama.ResponseError as e:
        print(f"Ollama error: {e.error}")
        return
    except Exception as e:
        print(f"Ollama unexpected error: {e}")
        return

    latency = time.perf_counter() - start

    save_to_csv(response.model, response.message.content, response.prompt_eval_count, response.eval_count, latency)


async def invoke_anthropic():
    client = anthropic.AsyncAnthropic()    # Async in the name

    start = time.perf_counter()
    try:
        response = await client.messages.create(
            model= os.getenv("ANTHROPIC_MODEL", "claude-haiku-5-5"),              # Get the value of given key from environment. Else default it.
            max_tokens=200,  
            system= SYSTEM, 
            messages=[{"role":"user", "content":QUESTION}]
        )
    except anthropic.AuthenticationError:
        print("Anthropic error: invalid API key")
        return
    except anthropic.RateLimitError:
        print("Anthropic error: rate limited")
        return
    except anthropic.APIError as e:
        print(f"Anthropic error: {e}")
        return

    latency = time.perf_counter() - start

    save_to_csv(response.model,response.content[0].text,response.usage.input_tokens,response.usage.output_tokens,latency)


def save_to_csv(modeltype: str,message: str, input_token_count: int, output_token_count: int, latency: float):
    
    file_name = Path(__file__).parent / "compare.csv"
    row = {"Model":modeltype, "Message": message, "Input Token Count": input_token_count, 
           "Output Token Count": output_token_count, "Latency": round(latency,2)}
    pd.DataFrame([row]).to_csv(file_name,mode='a',index=False,header=not file_name.exists())

async def main():
    start = time.perf_counter()
    await asyncio.gather(invoke_ollama(), invoke_anthropic())
    print(f"Total time: {time.perf_counter() - start:.2f}s")

asyncio.run(main())
