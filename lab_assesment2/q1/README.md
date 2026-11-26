# Sales Data Pipeline API

This Leiningen project is a Clojure practical assignment demonstrating a
sequence-processing pipeline, a Ring web API, SQLite persistence, and Java
interoperability through JDBC.

## Technologies

- Clojure 1.12.2 and Leiningen
- Ring Core 1.12.2 and Ring Jetty Adapter 1.11.0
- SQLite JDBC 3.46.1.0
- `clojure.data.json` 2.5.0

## Structure

```text
q1/
├── project.clj
├── README.md
├── sales.db                 # created when the server starts
├── src/q1/
│   ├── core.clj             # Ring routes and server startup
│   ├── database.clj         # SQLite/JDBC operations
│   └── pipeline.clj         # filter/map/reduce processing
└── test/q1/
    ├── core_test.clj
    ├── database_test.clj
    └── pipeline_test.clj
```

## How it works

`core.clj` receives a Ring request, selects a route, calls the database
namespace, and returns JSON. `database.clj` creates the `sales` table, seeds
five records only when it is empty, and reads or inserts records using
parameterized JDBC statements. `pipeline.clj` validates records with `filter`,
adds `:total` with `map` and `assoc`, and computes totals with `reduce`.

The pipeline uses `->>` to pass values through readable steps. Its summary
contains valid sale count, units sold, revenue, average sale value, and the
processed sales.

## Running

From this directory:

```bash
lein deps       # optional; Leiningen also downloads dependencies automatically
lein test
lein run
```

The server listens on `http://localhost:3000`. Stop it with Ctrl+C. The
database file is persistent; restarting does not duplicate seed records.

## API examples

```bash
curl http://localhost:3000/
curl http://localhost:3000/api/sales
curl http://localhost:3000/api/summary
curl -X POST http://localhost:3000/api/sales \
  -H 'Content-Type: application/json' \
  -d '{"product":"Keyboard","category":"Electronics","quantity":2,"unit-price":1800}'
```

`GET /` is a health check. `GET /api/sales` returns database records.
`GET /api/summary` processes database records with `filter`, `map`, and
`reduce`. A successful POST returns status 201. Invalid JSON or non-positive
values return 400; unknown routes return 404; unsupported methods return 405;
database failures return 500.

## JDBC and Java interoperability

`database.clj` calls Java classes directly:

- `(DriverManager/getConnection url)` is a static Java method.
- `(.createStatement connection)` and `(.executeQuery statement sql)` call
  instance methods.
- `(.getString result-set "product")` reads a JDBC `ResultSet`.
- `(.prepareStatement connection sql)` creates a `PreparedStatement`.

The general Clojure forms are `(Class/method arguments)`, `(.method object
arguments)`, and `(ClassName. arguments)` for object creation. `with-open`
closes connections, statements, and result sets automatically. Database
functions use `try/catch`, log the JDBC message, and rethrow the error so the
HTTP layer can return 500 rather than silently hiding it.

## Viva questions

1. **What does `filter` do?** It keeps values for which its predicate is true.
2. **Where is `filter` used?** `process-sales` filters with `valid-sale?`.
3. **What does `map` do?** It transforms every item in a sequence.
4. **Where is `map` used?** `process-sales` applies `add-total` to valid sales.
5. **What does `reduce` do?** It combines a sequence into one accumulated value.
6. **Where is `reduce` used?** It sums units and revenue in `process-sales`.
7. **Why use `assoc`?** It returns a new map with the calculated `:total`.
8. **What does `->>` mean?** It inserts the previous result as the last argument.
9. **Why is Clojure data safe to share?** Its normal collections are immutable.
10. **What is Ring?** A small interface between Clojure HTTP servers and handlers.
11. **What is a Ring handler?** A function receiving a request map and returning a response map.
12. **Why use SQLite?** It is relational, local, and needs no separate server.
13. **Why use prepared statements?** They bind values safely and avoid SQL injection.
14. **What does `with-open` provide?** Automatic closing of Java resources.
15. **Why use `try/catch`?** JDBC errors are logged and converted into an HTTP 500 response.
16. **When are sample rows inserted?** Only after checking that `all-sales` is empty.
17. **What does HTTP 201 mean here?** A POST successfully created a sale.
18. **Why validate before insertion?** It gives a clear 400 response before database constraints are reached.
19. **How is Java used?** Clojure calls `DriverManager`, `Connection`, `PreparedStatement`, and `ResultSet`.
20. **How do tests avoid changing `sales.db`?** Database tests use a unique temporary file in `target`.
