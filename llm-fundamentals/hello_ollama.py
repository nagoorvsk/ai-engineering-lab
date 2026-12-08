import time
import ollama

start = time.perf_counter()

response = ollama.chat(model="qwen3.5:4b", messages=[
    {"role":"system", "content":"Answer in 2 sentences"},
    {"role":"user", "content": "What is a token in LLM?"}
], 
think=False
)
latency = time.perf_counter() - start

print("Answer:", response["message"]["content"])
print("Answer:", response["message"]["content"])
print(f"Latency: {latency:.2f}s")
print("Input tokens:", response["prompt_eval_count"])
print("Output tokens:", response["eval_count"])