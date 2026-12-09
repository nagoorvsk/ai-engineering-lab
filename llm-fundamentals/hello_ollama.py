import time
import ollama
import pandas as pd
from pathlib import Path

start = time.perf_counter()

# response = ollama.chat(model="qwen3.5:4b", messages=[
#     {"role":"system", "content":"Answer in 2 sentences"},
#     {"role":"user", "content": "What is a token in LLM?"}
# ], 
# think=False
# )

response = ollama.chat(model="", messages=[
        {"role":"system", "content": "Answer in 2 sentences"},
        {"role":"user", "content": "Explain about Python programming"}], 
        think=False)
latency = time.perf_counter() - start

print("Answer:", response.message.content)
print(f"Latency: {latency:.2f}s")
print("Input tokens:", response["prompt_eval_count"])
print("Output tokens:", response["eval_count"])

# Write response into CSV file
file_name = Path(__file__).parent / "compare.csv"
row = {"Model": "ollama","Response": response["message"]["content"], "Latency": latency, "Input Tokens": response["prompt_eval_count"], 
       "Output tokens": response["eval_count"]}
pd.DataFrame([row]).to_csv(file_name,mode='a',index=False,float_format="%.6f",header=not file_name.exists())