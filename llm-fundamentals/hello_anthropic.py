import os
import time
import anthropic
from dotenv import load_dotenv
from dotenv import find_dotenv


load_dotenv()                   # puts the key into the environment
print(find_dotenv())
client = anthropic.Anthropic()  # reads ANTHROPIC_API_KEY

start = time.perf_counter()
key = os.getenv("ANTHROPIC_API_KEY") or ""
print(f"start: {key[:12]}  end: {key[-4:]}  length: {len(key)}  has spaces: {key != key.strip()}")
response = client.messages.create(
    model= os.getenv("ANTHROPIC_MODEL", "claude-haiku-5-5"), 
    max_tokens=200,  
    system= "Answer in 2 sentences", 
    messages=[{"role":"user", "content":"What is a token in an LLM?"}]
)

latency = time.perf_counter()-start

print("Answer:", response.content[0].text)
print(f"Latency: {latency:.2f}s")
print("Input tokens:", response.usage.input_tokens)
print("Output tokens:", response.usage.output_tokens)