# Warehouse Inventory & Order Priority System

## Task 9 — Application Theory Questions

### Binary Search Tree (BST)

#### 1. Why inorder traversal produces sorted results

In my BST, lower priorities are stored in the left subtree, while higher or equal priorities are stored in the right subtree. Inorder traversal visits the left subtree, the current node, and then the right subtree. Applying this rule recursively returns all orders in ascending priority order. For example, inserting `5, 2, 9, 1, 5` produces `1, 2, 5, 5, 9`.

#### 2. Effect of inserting priorities in ascending order

Inserting `1, 2, 3, 4, 5` creates a right-skewed tree because each new priority is greater than the previous one. The tree behaves like a linked list rather than a balanced tree. In the worst case, insertion and searching can require visiting every node, making these operations O(n).

#### 3. Average-case and worst-case BST complexity

Insertion and searching take O(log n) on average under suitable assumptions, such as randomly ordered distinct keys, and O(n) in the worst case when the tree is skewed. Finding the highest or lowest priority takes O(h), where h is the height of the tree (measured in nodes). Inorder traversal takes O(n) because it visits every node. My BST does not automatically balance itself, so logarithmic performance is not guaranteed, especially when many orders have duplicate priorities.

#### 4. Handling duplicate priority values

My implementation inserts duplicate priorities into the right subtree using the same branch as higher priorities. This retains every order, even when several orders have the same priority. For example, two orders with priority 5 both appear in the inorder results. This rule is simple and consistent, although many duplicates can make the tree unbalanced.

### Sorting Algorithm

#### 5. How Insertion Sort works

My implementation starts with a copy of the product list and treats the first element as already sorted. It takes the next element, shifts larger preceding elements one position to the right, and inserts the current element into the correct position. This repeats until the list is sorted.

Example using product prices:

| Step | Action | List |
|---|---|---|
| Initial | Original prices | `[150, 10, 60]` |
| 1 | Insert 10 before 150 | `[10, 150, 60]` |
| 2 | Insert 60 between 10 and 150 | `[10, 60, 150]` |

The same algorithm sorts by stock when the service supplies the stock comparator instead of the price comparator.

#### 6. Insertion Sort complexity

The best-case time complexity is O(n) when the list is already sorted. The average and worst-case time complexity is O(n²) because elements may need to be repeatedly compared and shifted. My implementation uses O(n) auxiliary space because it creates a new ArrayList, preserving the original list. The sorting loops themselves require only O(1) extra working space.

#### 7. When Insertion Sort performs well

Insertion Sort performs well with small or nearly sorted datasets because relatively few elements need to be shifted. It is also stable in my implementation because elements with equal comparison values are not shifted past each other.

#### 8. Suitability for very large datasets

Insertion Sort is generally not ideal for large, randomly ordered or reverse-sorted datasets because its O(n²) average and worst-case complexity can require many comparisons and shifts. My implementation also loads all products into application memory and makes a copy of the list. More scalable alternatives include an efficient O(n log n) comparison sort or database-side sorting, depending on the application requirements. I used Insertion Sort here to satisfy the manual sorting requirement.

### System Design

#### 9. Application-side sorting versus database-side sorting

Application-side sorting allows me to implement custom comparison logic and demonstrate the manual sorting algorithm required by this project. My ProductService retrieves products from the repository and delegates sorting to InsertionSort using either the price or stock comparator. For a large production database, database-side sorting with ORDER BY, suitable indexes and pagination is often more efficient because it can avoid transferring and storing every record in the application.

#### 10. Advantage of a BST in the warehouse system

A BST organizes orders by priority, allowing the system to retrieve the highest and lowest priority orders by following the rightmost or leftmost branch instead of scanning every order in a reasonably balanced tree. It also provides ascending priority results through inorder traversal.

#### 11. Limitation of the current design

One limitation is that my BST is not self-balancing. Because priority values are limited to 1–10, many orders can share the same priority. Inserting duplicate priorities into the right subtree can produce long chains, reducing insertion and priority retrieval performance to O(n) in the worst case. A self-balancing tree or a design that groups orders with equal priorities could improve scalability in a future version.

## AI usage disclosure — Task 10

I used ChatGPT as an AI-assisted development and learning tool during the project. Its assistance included generating code and test drafts, not just explaining concepts. I worked with the resulting files in my local development environment, ran the application and tests, and shared terminal output or screenshots to check progress.

| When | Where and how AI assisted |
|---|---|
| Task 1 — Project setup and database | Guided Spring Boot setup, JPA entity and repository code, database configuration and troubleshooting. |
| Tasks 2–3 — API and BST | Helped draft controllers, request DTOs, services, recursive BST code, automatic insertion, and startup reconstruction; assisted with resolving missing endpoint mappings. |
| Task 4 — Unit testing | Drafted three JUnit test methods and Maven execution instructions. |
| Task 5 — Sorting | Helped develop a generic manual Insertion Sort implementation and price/stock comparators. |
| Tasks 6–8 — Review and correction | Reviewed the actual source code I provided, explained dependencies, validation, transactions and JPA relationships, and compared the implementation with the instructor's broken code. |
| Tasks 9–10 — Documentation | Drafted the theory answers, README, code-correction summary, screenshot index, demonstration plan and submission checklist. |
| Throughout development | Assisted with Git commands, pull-request descriptions, Postman collections and test assertions, and troubleshooting. |

The theory answers and documentation are AI-assisted drafts based on the project's actual implementation. I am responsible for reviewing the code and explanations, confirming the test results, and submitting work consistent with the course requirements.
