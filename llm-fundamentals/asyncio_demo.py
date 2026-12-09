import asyncio
import time

async def execute(name: str):
    print(f"Started {name}")
    await asyncio.sleep(2)
    print(f"Completed {name}")

async def main():
    await asyncio.gather(execute("API-101"), execute("API-102"))

start = time.perf_counter()
asyncio.run(main())
print(time.perf_counter() - start)