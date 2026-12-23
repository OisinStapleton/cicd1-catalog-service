CICD-1 Lab 1

Browser / Swagger
    |
    + - - > Catalog Service : port 8081 - - > temporary product List<>
    |
    + - - > Order Service : port 8082 - - > temporary Order List<>

    Seperate Github Repo's
    Seperate open pull requests

## SQL and Normalisation Lab 4
Final db<>fiddle session: <https://dbfiddle.uk/1F-DMlme>

## JPQL intro Lab 5
Updating catalog service to run JPQL

## Lab 9 - Mockito Questions & Answers
## 1. What is the difference between @Mock and @MockitoBean (or @MockBean)?
Mock creates a pure mockito object without loading Spring. MockitoBean creates a mock and injects it into Spring.

## 2. Why does ProductServiceTest mock two repositories?
ProductService depends on both ProductRepository and CategoryRepository. Mocking both isolates ProductService business logic.

## 3. Why would an HTTP 200 assertion alone be insufficient for the minimum-price endpoint?
HTTP status only verifies that the endpoint completed without crashing, it does not verify whether the correct structure in JSON was returned.

## 4. Why does the unknown-category test verify that save() is never called?
Because we don't want to save any invalid validation into the database.

## 5. Would these tests detect an incorrect JPQL JOIN in ProductRepository? What type of test would be needed?
No they will not detect incorrect JPQL. A JPA integration test would be needed.


