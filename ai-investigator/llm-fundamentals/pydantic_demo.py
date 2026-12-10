from pydantic import BaseModel, Field, ValidationError

class Person(BaseModel):
    name: str
    age: int = Field(ge=1)
    email: str | None = None
    skills: list[str]

try:
    p = Person(name="Nagoor", age=20, skills=["Java","Python"])
    print(p)
except ValidationError as e:
    print(e)

raw = '{"name": "Nagoor", "age": 20, "skills": ["Java", "Python"]}'

try:
    p = Person.model_validate_json(raw)
    print(p.name, p.skills)
    print(p.model_dump())
except ValidationError as e:
    print(e)