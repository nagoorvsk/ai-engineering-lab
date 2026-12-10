import os
import time
import anthropic
from dotenv import load_dotenv

load_dotenv()                   # puts the key into the environment

client = anthropic.Anthropic()  # reads ANTHROPIC_API_KEY
start = time.perf_counter()

response = client.messages.create(
    model= os.getenv("ANTHROPIC_MODEL", "claude-haiku-5-5"),              # Get the value of given key from environment. Else default it.
    max_tokens=200,  
    system= "Answer in 2 sentences", 
    messages=[{"role":"user", "content":"What is a token in an LLM?"}]
)

latency = time.perf_counter()-start

print("Answer:", response.content[0].text)
print(f"Latency: {latency:.2f}s")
print("Input tokens:", response.usage.input_tokens)
print("Output tokens:", response.usage.output_tokens)

