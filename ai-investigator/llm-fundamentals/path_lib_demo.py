from pathlib import Path
import pandas as pd

base_path = Path(__file__).parent           # The folder the script is in
file_path = base_path / "results.csv"       # file name (path name) is created by appending file name to base path
file_path.unlink(missing_ok=True)           # Delete file. Don't throw error if it is not available

# Define a function to append row
def append_row(entry: dict) -> None:
    pd.DataFrame([entry]).to_csv(file_path,mode='a',index=False,header=not file_path.exists())

append_row({"provider": "ollama", "prompt_id": 1, "latency_s": 2.1, "output_tokens": 60})
append_row({"provider": "anthropic", "prompt_id": 1, "latency_s": 0.9, "output_tokens": 45})
append_row({"provider": "ollama", "prompt_id": 2, "latency_s": 3.4, "output_tokens": 110})

print(pd.read_csv(file_path))