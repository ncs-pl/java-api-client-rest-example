import requests

api_url = "http://localhost:8000/api/people"
response = requests.get(api_url)
if response.status_code == 200:
    persons = response.json().get("member")
    for person in persons:
        print(person)
    for person in persons:
        id = person.get("id")
        age = person.get("age")
        headers = {"Content-Type": "application/merge-patch+json"}
        update = {"age": age + 1}
        response = requests.patch(api_url + f"/{id}", 
                                  json=update, headers=headers)
else:
    print("Server did not respond OK")
