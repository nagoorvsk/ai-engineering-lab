import time

def fetch_data(name: str) -> None:
    print(f"started {name}")
    time.sleep(2)
    print(f"completed {name}")

start = time.perf_counter()

fetch_data("API-101")
fetch_data("API-102")
fetch_data("API-103")

print(time.perf_counter()-start)