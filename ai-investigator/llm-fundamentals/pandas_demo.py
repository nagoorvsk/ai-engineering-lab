import pandas as pd
from pathlib import Path

# data is a list
# each element is a HashMap (K,V)

data = [ 
    {"provider": "ollama", "prompt_id": 1, "latency_s": 2.1, "input_tokens": 21, "output_tokens": 60},
    {"provider": "anthropic", "prompt_id": 1, "latency_s": 0.9, "input_tokens": 19, "output_tokens": 45},
    {"provider": "ollama", "prompt_id": 2, "latency_s": 3.4, "input_tokens": 30, "output_tokens": 110},
    {"provider": "anthropic", "prompt_id": 2, "latency_s": 1.2, "input_tokens": 28, "output_tokens": 80}
]

"""Create or load a DataFrame: pd.DataFrame(data) or pd.read_csv(...)
Inspect it: head(), info(), describe()
Clean it: handle missing values, fix types
Transform it: filter, sort, add columns
Analyse it: groupby, averages, counts
Save or show the results: to_csv(), print, or plot"""

# Create data frame with given data
df = pd.DataFrame(data)

# Write to CSV
df.to_csv(Path(__file__).parent / "results2.csv", index=False)

# Create data frame with given CSV
dfcsv = pd.read_csv(Path(__file__).parent / "results2.csv")
print(dfcsv)