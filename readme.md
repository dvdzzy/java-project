# Exercise 16 - First Two Spring Framework Apps

Davud Sahibzada - Student ID: 77831

## Application description

This project contains two Spring Boot applications.

**FirstProjectJavaSpring** is a simple web application. The home endpoint returns a text message. The `/greeting` endpoint reads a name from the URL and displays it on an HTML page with the Vistula logo. If no name is given, the page uses `World`.

**FirstRestAPI** manages products. Each product has an ID and a name. The API can create, find, update, list and delete products. Products are stored in an H2 database using Spring Data JPA and Hibernate. If a product does not exist, the application returns a JSON error message with status `404`.

## Technologies used

- Java 21
- Maven
- Spring Boot 4.2.0 and Spring Web MVC
- Thymeleaf for the HTML page
- Spring Data JPA and Hibernate for database operations
- H2 for the in-memory database
- springdoc-openapi 3.2.1 and Swagger UI for API documentation and testing

Lombok and Spring Boot DevTools are also included in the Maven dependencies from the exercise. Constructors, getters and setters are written manually.

## How to run

Install JDK 21 and Maven. Open the main `pom.xml` in IntelliJ IDEA and reload the Maven project, or build both applications from the project folder:

```bash
mvn clean package
```

The following commands use different ports so both applications can run at the same time. These are also the ports shown in the screenshots. Without the port option, each application uses port `8080`.

### FirstProjectJavaSpring

```bash
java -jar FirstProjectJavaSpring/target/first-project-java-spring-0.0.1-SNAPSHOT.jar --server.port=8082
```

Open the [home endpoint](http://localhost:8082/) or the [greeting page](http://localhost:8082/greeting?name=Vistula).

### FirstRestAPI

Open another terminal and run:

```bash
java -jar FirstRestAPI/target/first-rest-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

- [Swagger UI](http://localhost:8081/swagger-ui/index.html)
- [OpenAPI JSON](http://localhost:8081/v3/api-docs)
- [H2 console](http://localhost:8081/console/)

In the H2 console, use JDBC URL `jdbc:h2:mem:testdb`, username `sa` and an empty password. Hibernate creates the `PRODUCTS` table automatically. The database is kept in memory, so its contents disappear when the application stops.

## API endpoints

| Method | Endpoint | Operation | Success status |
| --- | --- | --- | --- |
| POST | `/api/v1/products` | Create a product | 201 |
| GET | `/api/v1/products/{id}` | Find one product | 200 |
| GET | `/api/v1/products` | List all products | 200 |
| PUT | `/api/v1/products/{id}` | Update a product | 200 |
| DELETE | `/api/v1/products/{id}` | Delete a product | 204 |

Example POST body:

```json
{
  "name": "Book"
}
```

Example PUT body for product `1`:

```json
{
  "name": "Notebook",
  "id": 1
}
```

## Screenshots and use cases

These screenshots were taken from the applications running locally in Chrome.

### Greeting page

The name `Vistula` is read from the URL and displayed with the university logo.

![Greeting page with the Vistula logo](docs/screenshots/greeting.png)

### Swagger UI

Swagger displays all five product operations and the request and response schemas.

![Product operations in Swagger UI](docs/screenshots/swagger-overview.png)

### Create and read a product

A POST request creates `Book` and returns status `201` with the generated ID. A GET request then returns the saved product with status `200`.

![Creating Book with a 201 response](docs/screenshots/create-product.png)

![Reading the saved product with a 200 response](docs/screenshots/read-product.png)

The H2 console shows the same product after running `SELECT * FROM PRODUCTS;`.

![Book stored in the H2 PRODUCTS table](docs/screenshots/h2-created.png)

### Update a product

A PUT request changes the name to `Notebook` and returns status `200`. The product keeps the same ID. The SQL result confirms that the change was saved.

![Updating the product to Notebook](docs/screenshots/update-product.png)

![Updated product in the H2 console](docs/screenshots/h2-updated.png)

### Delete a product

A DELETE request returns status `204` with no response body. The H2 query `SELECT COUNT(*) AS PRODUCT_COUNT FROM PRODUCTS;` then returns `0`.

![Deleting the product with a 204 response](docs/screenshots/delete-product.png)

![H2 product count is zero after deletion](docs/screenshots/h2-deleted.png)

### Product not found

Trying to read the deleted product returns status `404` and a JSON message explaining that the product was not found.

![404 response for a product that does not exist](docs/screenshots/product-not-found.png)

## Additional files

- [Postman collection](FirstRestAPI/FirstRestAPI.postman_collection.json)
- [SQL query](FirstRestAPI/database-check.sql)
- [Answers to the exercise questions](answers.txt)
