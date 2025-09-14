import requests
import pandas as pd

API_URL = "http://127.0.0.1:8000"
TABLE_NAME = "sample_events"
CSV_PATH = "testing_data/sample_events.csv"

# 1. Create the table
create_resp = requests.post(f"{API_URL}/tables/{TABLE_NAME}")
print("Create table response:", create_resp.json())

# 2. Read CSV data
df = pd.read_csv(CSV_PATH)
data = df.to_dict(orient="records")

# 3. Append data to the table
append_resp = requests.post(
    f"{API_URL}/tables/{TABLE_NAME}/append",
    json={"data": data}
)
print("Append data response:", append_resp.json())