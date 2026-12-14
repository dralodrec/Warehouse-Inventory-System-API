# Warehouse Inventory & Order Priority System

A Spring Boot REST API for warehouse products, customers and orders, demonstrating a manually implemented Binary Search Tree (BST), manual Insertion Sort and SQL persistence. This is the final project for Spring Boot and Data Structures.

## 1. Technology and configuration

- Java 27 and Spring Boot 4.2.0 (as shown in the project's original Maven configuration).
- Maven Wrapper, Spring Web, Spring Data JPA, Jakarta Validation, MySQL and JUnit.
- Windows: VS Code / PowerShell. Ubuntu: IntelliJ IDEA / Bash.
- API base address: `http://localhost:8081`.
- Repository: https://github.com/dralodrec/Warehouse-Inventory-System-API

## 2. Architecture

```text
HTTP client (Postman)
    -> REST controllers
    -> services (business logic, validation, transactions)
       -> InsertionSort / OrderBST
       -> JPA repositories -> MySQL
```

Source package: `com.warehouse.api`.

| Package | Responsibility |
|---|---|
| `entity` | Product, Customer, Order, OrderItem |
| `repository` | Four Spring Data JPA repositories |
| `dto` | Validated request records |
| `service` | Business logic, persistence coordination and algorithms |
| `controller` | REST endpoint mappings and HTTP responses |
| `algorithm` | Generic manual Insertion Sort |
| `datastructure` | OrderNode and OrderBST |

## 3. Database

Create the local schema `warehouse_db` and configure a MySQL application account named `warehouse_app` with privileges for the schema. Use an existing local installation or configure MySQL separately on each development laptop. The JDBC URL is `jdbc:mysql://127.0.0.1:3306/warehouse_db`.

Expected application configuration (keep actual credentials out of Git):

```properties
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/warehouse_db
spring.datasource.username=warehouse_app
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
server.port=8081
```

The entities use identity-generated Long primary keys. The order priority must be between 1 and 10 at the API/service boundary.

```text
customers (1) ---- (N) orders (1) ---- (N) order_items (N) ---- (1) products
```

| Entity | Fields and associations |
|---|---|
| Product | id, name, price, stock; inverse orderItems |
| Customer | id, name, email; inverse orders |
| Order | id, orderDate, priorityLevel, customer; inverse orderItems |
| OrderItem | id, quantity, product, order |

Order creation persists the order and its items inside a transaction. The tree receives the order only after the transaction succeeds. Existing orders are loaded into the tree on startup. The inverse relationship collections are not exposed by public getters, so the order response does not directly include its items.

## 4. Run locally

Clone the repository if it is not already on the laptop:

```bash
git clone https://github.com/dralodrec/Warehouse-Inventory-System-API.git
cd Warehouse-Inventory-System-API
```

If the repository is already cloned, open its existing project root rather than cloning again. Verify `java -version` matches the JDK configured in `pom.xml`. Start MySQL first.

### Windows (PowerShell)

```powershell
.\mvnw.cmd compile
.\start-app.ps1
```

Enter the local application database password when prompted. If the startup script is not present on the checked-out branch, verify that the relevant changes have been merged before proceeding. Do not commit a password.

### Ubuntu (Bash)

```bash
chmod +x mvnw
./mvnw compile
read -rsp 'MySQL application password: ' DB_PASSWORD; echo
export DB_PASSWORD
./mvnw spring-boot:run
# After stopping the application:
unset DB_PASSWORD
```

The Ubuntu database and data are separate from the Windows database unless explicitly configured otherwise. Git synchronizes source, not local SQL records.

## 5. REST API

| Method | Path | Expected success |
|---|---|---|
| GET | `/products` | 200 |
| POST | `/products` | 201 |
| GET | `/products/sorted?by=price` | 200 |
| GET | `/products/sorted?by=stock` | 200 |
| GET | `/customers` | 200 |
| POST | `/customers` | 201 |
| GET | `/orders` | 200 |
| POST | `/orders` | 201 |
| GET | `/orders/priority/inorder` | 200 |
| GET | `/orders/priority/highest` | 200 when orders exist |
| GET | `/orders/priority/lowest` | 200 when orders exist |

The nine required API operations are supplemented by two customer operations. The suggested `/orders/add-to-priority-tree` POST endpoint is not separately exposed: order creation automatically inserts into the tree, as allowed by the assignment.

Example JSON request bodies (`Content-Type: application/json`):

**POST /products**

```json
{"name":"Industrial Drill","price":150.0,"stock":15}
```

**POST /customers**

```json
{"name":"Demo Customer","email":"demo@example.com"}
```

**POST /orders**

```json
{"orderDate":"2026-12-07","priorityLevel":5,"customerId":1,"items":[{"productId":1,"quantity":2}]}
```

Replace example IDs with actual existing customer and product IDs. Priority outside 1–10, invalid DTO inputs or unsupported sort criteria are rejected with HTTP 400. Missing customer/product or empty-tree highest/lowest lookups return HTTP 404. These error paths were reviewed in code; not all have independent captured test evidence.

## 6. Data structures and algorithms

### Order priority BST

`OrderBST` uses linked `OrderNode` instances, not a built-in tree. Lower priorities go left; higher or equal priorities go right, retaining duplicates. Inorder traversal visits left, node, right. `findHighest()` follows right children and `findLowest()` follows left children. Both return null on an empty tree; the service converts this to a 404 response.

Sample insertion `5, 2, 9, 1, 5` gives inorder `1, 2, 5, 5, 9`, highest `9` and lowest `1` for that sample alone. Actual results include all saved orders.

Insertion and extreme lookup are O(h), with h the tree height; worst case O(n). Inorder takes O(n). The tree is not self-balancing; repeated priorities can cause skew.

### Product Insertion Sort

`InsertionSort.sort()` copies the input list, starts at index 1, shifts larger predecessors and inserts the current element at `j + 1`. `ProductService` selects a price or stock comparator. No built-in sorting is used by this implementation. Time is O(n) best case and O(n²) average/worst; auxiliary space is O(n) because of the copy. Equal keys retain their relative order.

## 7. Testing

Run the three required pure unit tests (no running server or database required):

Windows:

```powershell
.\mvnw.cmd "-Dtest=WarehouseAlgorithmsTest" test
```

Ubuntu:

```bash
./mvnw -Dtest=WarehouseAlgorithmsTest test
```

| Test | Verifies |
|---|---|
| `testBSTInorderTraversal` | Sorted traversal and duplicate retention |
| `testBSTHighestAndLowest` | Highest and lowest priorities |
| `testInsertionSort` | Both sorting criteria and unchanged original list |

Final verification on December 14, 2026: the Maven run of `WarehouseAlgorithmsTest` reports 3 tests, 0 failures, 0 errors, 0 skipped and BUILD SUCCESS. See the [JUnit screenshot](documentation/final-evidence/task10-04-final-junit-results.png).

Import the included [Task 2 Postman collection](documentation/postman/Warehouse_Task02_API_Requirements.postman_collection.json). Set `baseUrl` to `http://localhost:8081` and ensure at least one customer exists. Inspect the collection's setup logic and request data before running. Each run can create additional records. Final Task 2 verification: three screenshots cover all 43 assertions (16 product, 18 order, 9 BST), with every displayed assertion passing. All 13 requests shown returned their expected 200 or 201 status. The overall runner summary is not visible, so totals are counted from the individual results. The earlier product/customer collection also shows 25 passing assertions, including expected HTTP 400 responses. See the [screenshot index](documentation/SCREENSHOT_INDEX.md).

## 8. Assignment documentation

- [Application theory answers and AI usage disclosure](APPLICATION_THEORY.md)
- [Instructor code corrections](documentation/CODE_CORRECTIONS.md)
- [Screenshot index and evidence gaps](documentation/SCREENSHOT_INDEX.md)
- [Demo recording guide and submission checklist](documentation/FINAL_SUBMISSION.md)

The screenshots are historical evidence, not a substitute for the required demo video or final repository verification.
