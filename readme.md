# Java Exercise 16

Davud Sahibzada - Student ID: 77831

## About the project

There are two Spring Boot applications in this project.

**FirstProjectJavaSpring** has a home page with a short message and a greeting page with the Vistula logo. The greeting uses the name given in the URL. For example, `?name=Vistula` shows `Hello, Vistula!`. Without a name, it shows `Hello, World!`.

**FirstRestAPI** is for adding, finding, updating and deleting products. Each product has an ID and a name. The data is saved in H2 and can be checked in the H2 console. Swagger is used to send requests and see the results. A request for a product that does not exist returns `404`.

## Technologies used

- Java 21
- Maven
- Spring Boot 4.2.0
- Spring Web MVC and Thymeleaf
- Spring Data JPA, Hibernate and H2
- Swagger UI with springdoc-openapi 3.2.1

Lombok and Spring Boot DevTools are included in the exercise setup. The constructors, getters and setters are written out in the code.

## How to run

Use Java 21. Open the main `pom.xml` in IntelliJ IDEA and reload Maven. With Maven installed, both applications can also be built from the project folder:

```bash
mvn clean package
```

The screenshots use port `8082` for the first app and `8081` for the API, so both can run at the same time. The commands below use the same ports. The default port for both apps is `8080`.

### FirstProjectJavaSpring

```bash
java -jar FirstProjectJavaSpring/target/first-project-java-spring-0.0.1-SNAPSHOT.jar --server.port=8082
```

Open the [home page](http://localhost:8082/) or the [greeting page](http://localhost:8082/greeting?name=Vistula).

### FirstRestAPI

Open another terminal and run:

```bash
java -jar FirstRestAPI/target/first-rest-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

- [Swagger UI](http://localhost:8081/swagger-ui/index.html)
- [OpenAPI JSON](http://localhost:8081/v3/api-docs)
- [H2 console](http://localhost:8081/console/)

For the H2 console, enter:

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: leave it empty

Hibernate creates the `PRODUCTS` table. H2 stores the data in memory, so stopping the application clears the products.

## API endpoints

| Method | Endpoint | Operation | Success status |
| --- | --- | --- | --- |
| POST | `/api/v1/products` | Create a product | 201 |
| GET | `/api/v1/products/{id}` | Find one product | 200 |
| GET | `/api/v1/products` | List all products | 200 |
| PUT | `/api/v1/products/{id}` | Update a product | 200 |
| DELETE | `/api/v1/products/{id}` | Delete a product | 204 |

To add a product, send this POST body:

```json
{
  "name": "Book"
}
```

To change the name of product `1`, send this PUT body:

```json
{
  "name": "Notebook",
  "id": 1
}
```

## Screenshots

The screenshots below show the apps running on the computer in Chrome.

### Greeting page

Opening `/greeting?name=Vistula` shows this page.

![Greeting page with the Vistula logo](docs/screenshots/greeting.png)

### Swagger UI

These are the five requests available in Swagger.

![Product operations in Swagger UI](docs/screenshots/swagger-overview.png)

### Create and read a product

POST adds a product called `Book`. The response is `201`, and the product gets ID `1`. GET then returns the same product with status `200`.

![Creating Book with a 201 response](docs/screenshots/create-product.png)

![Reading the saved product with a 200 response](docs/screenshots/read-product.png)

Running `SELECT * FROM PRODUCTS;` in H2 shows the saved product.

![Book stored in the H2 PRODUCTS table](docs/screenshots/h2-created.png)

### Update a product

PUT changes `Book` to `Notebook`. The response is `200`, and the ID stays the same. The new name also appears in H2.

![Updating the product to Notebook](docs/screenshots/update-product.png)

![Updated product in the H2 console](docs/screenshots/h2-updated.png)

### Delete a product

DELETE removes the product and returns `204` with no body. After that, `SELECT COUNT(*) AS PRODUCT_COUNT FROM PRODUCTS;` returns `0`.

![Deleting the product with a 204 response](docs/screenshots/delete-product.png)

![H2 product count is zero after deletion](docs/screenshots/h2-deleted.png)

### Product not found

Trying to get the deleted product returns `404` with the message `Product with 1 not found`.

![404 response for a product that does not exist](docs/screenshots/product-not-found.png)

## Additional files

- [Postman collection](FirstRestAPI/FirstRestAPI.postman_collection.json)
- [SQL query](FirstRestAPI/database-check.sql)
- [Answers to the exercise questions](answers.txt)
