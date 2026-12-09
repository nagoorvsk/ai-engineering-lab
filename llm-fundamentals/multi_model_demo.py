# Add a system prompt and compare how well each model follows it.
# Request JSON output and validate it with Pydantic.
# Log token usage, cost and response time to the CSV.
# Use asyncio to call both models at the same time.
# Add retries and error handling for timeouts and rate limits.
# Move prompts into reusable templates instead of hard-coding them.
# Cache repeated prompts so you don't pay twice.
# Write a few simple tests for the parsing logic.
# Push it to GitHub with a clear README. It makes a great portfolio piece.

import time
import ollama
import anthropic
import pandas as pd
import os

from pathlib import Path
from dotenv import load_dotenv

load_dotenv()
SYSTEM = "Answer in 2 sentences"
QUESTION = "Explain about Python programming"

def invoke_ollama():
    start = time.perf_counter()

    response = ollama.chat(model="qwen3.5:4b", messages=[
        {"role":"system", "content": SYSTEM},
        {"role":"user", "content": QUESTION}], 
        think=False)

    latency = time.perf_counter() - start

    save_to_csv(response.model, response.message.content, response.prompt_eval_count, response.eval_count, latency)


def invoke_anthropic():
    client = anthropic.Anthropic()

    start = time.perf_counter()
    response = client.messages.create(
        model= os.getenv("ANTHROPIC_MODEL", "claude-haiku-5-5"),              # Get the value of given key from environment. Else default it.
        max_tokens=200,  
        system= SYSTEM, 
        messages=[{"role":"user", "content":QUESTION}]
    )

    latency = time.perf_counter() - start

    save_to_csv(response.model,response.content[0].text,response.usage.input_tokens,response.usage.output_tokens,latency)


def save_to_csv(modeltype: str,message: str, input_token_count: int, output_token_count: int, latency: float):
    
    file_name = Path(__file__).parent / "compare.csv"
    row = {"Model":modeltype, "Message": message, "Input Token Count": input_token_count, 
           "Output Token Count": output_token_count, "Latency": round(latency,2)}
    pd.DataFrame([row]).to_csv(file_name,mode='a',index=False,header=not file_name.exists())

start = time.perf_counter()
invoke_ollama()
invoke_anthropic()
print(f"Total time: {time.perf_counter() - start:.2f}s")