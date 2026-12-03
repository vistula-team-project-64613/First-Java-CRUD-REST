# First Java CRUD REST

Vistula student ID **64613**

## Run locally

Install Java 21. From the project root, run `bash mvnw spring-boot:run`.
Open <http://localhost:8080/> for the Vaadin customer interface.
The REST controller and Vaadin interface both use `CustomerRepository`, so they read and write the same customer records. Reload the Vaadin page after API changes to refresh its grid.

## API

Requests and responses use JSON except for the empty DELETE success response.
Customer creation and updates require a first and last name.

| Method | Path | Success |
| --- | --- | --- |
| GET | `/api/customers` | 200 |
| GET | `/api/customers/{id}` | 200 |
| GET | `/api/customers?name=John` | 200 |
| POST | `/api/customers` | 201 with a Location header |
| PUT | `/api/customers/{id}` | 200 |
| DELETE | `/api/customers/{id}` | 204 |
| GET | `/api/info` | 200 |

Invalid inputs return 400. A valid ID that does not exist returns 404.
The name filter matches part of either name, ignoring case.

## Example requests

Use the ID returned by POST in the subsequent commands.

```bash
base=http://localhost:8080
curl -i "$base/api/info"
curl -i "$base/api/customers"
curl -i -X POST "$base/api/customers" -H 'Content-Type: application/json' \
  -d '{"firstName":"John","lastName":"Example"}'
curl -i "$base/api/customers?name=John"

customer_id=123
curl -i "$base/api/customers/$customer_id"
curl -i -X PUT "$base/api/customers/$customer_id" -H 'Content-Type: application/json' \
  -d '{"firstName":"Jane","lastName":"Example"}'
curl -i -X DELETE "$base/api/customers/$customer_id"
curl -i "$base/api/customers/$customer_id"

curl -i -X POST "$base/api/customers" -H 'Content-Type: application/json' \
  -d '{"firstName":"","lastName":"Example"}'
```

Save screenshots in `doc/` showing the running UI, successful GET, POST, PUT and DELETE requests, filtering, a 400 or 404 response, and the statistics response after merging the partner contribution.


## Team Collaboration

- [Partner's merged PR — Student ID 74026](https://github.com/vistula-team-project-64613/First-Java-CRUD-REST/pull/1)
- [My merged PR — Student ID 64613](https://github.com/okavsar9-boop/First-Java-CRUD-REST/pull/1)
- [Statistics endpoint test screenshot](doc/06-statistics.webp)
