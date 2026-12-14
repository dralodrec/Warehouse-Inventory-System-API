# Screenshot documentation register

These 17 images were recovered from screenshots actually shared during the project, including final Git, JUnit and Postman evidence. They are stored in `final-evidence/` so the existing repository screenshot folders can be preserved. The filenames below are newly assigned for this package; the originals may already exist under other names on the development laptops.

| ID | Task(s) | Screenshot | What it demonstrates |
|---|---|---|---|
| 01 | 1 | [Initial build](final-evidence/01-initial-build.png) | Maven BUILD SUCCESS for the original Spring Boot project; Java and Spring Boot settings visible |
| 02 | 1, 6, 8 | [Database/application startup](final-evidence/02-mysql-application-startup.png) | Hibernate database connection details, initialized persistence unit and successful Tomcat startup on 8081 |
| 03 | 2, 5 | [Product/customer collection runner](final-evidence/03-product-customer-runner-and-file-index.png) | Earlier runner shows 25 tests and zero reported errors; explorer lists individual Postman screenshots |
| 04 | 2, 5 | [Merged product/customer PR](final-evidence/04-product-customer-pr-merged.png) | GitHub PR #2 merged; describes API and sorting work |
| 05 | 2, 8 | [Before BST endpoint integration](final-evidence/05-bst-before-integration.png) | Historical 404 results for the three BST endpoints; not final test evidence |
| 06 | 2 | [Order creation results](final-evidence/06-order-creation-results.png) | Five order POSTs pass, including duplicate priority; prior runner reports 34 passed and 9 failed. Request-header pane cropped to avoid retaining a transient Postman token. |
| 07 | 2, 3, 8 | [After BST endpoint integration](final-evidence/07-bst-after-integration.png) | HTTP 200 and all nine assertions passed for inorder, highest and lowest endpoints |

## Final verification screenshots

| Task(s) | Screenshot | What it demonstrates |
|---|---|---|
| 10 | [task10-01-github-branch-status.webp](final-evidence/task10-01-github-branch-status.webp) | Development commit history; clean working branch synchronized with its remote. |
| 10 | [task10-02-github-merge-verification.webp](final-evidence/task10-02-github-merge-verification.webp) | No development commits outstanding in remote main; PRs #2–#4 merged. |
| 10 | [task10-06-local-main-synchronized.webp](final-evidence/task10-06-local-main-synchronized.webp) | Local main and remote main at 32dd0a3; final documentation branch exists. |
| 4, 10 | [task10-04-final-junit-results.png](final-evidence/task10-04-final-junit-results.png) | Three JUnit tests passed; zero failures, errors or skips; BUILD SUCCESS. |
| 2, 10 | [task10-07-product-api-results.webp](final-evidence/task10-07-product-api-results.webp) | Existing product setup and retrieval pass; seed POST requests show no response. |
| 2, 5, 10 | [task10-08-sorting-results.webp](final-evidence/task10-08-sorting-results.webp) | Price and stock sorting pass; customer setup passes; seed POSTs show no response. |
| 2, 6, 7, 10 | [task10-09-input-validation.webp](final-evidence/task10-09-input-validation.webp) | Customer retrieval and three expected HTTP 400 validation responses pass. |
| 2, 5, 7, 10 | [task10-10-final-product-endpoints.webp](final-evidence/task10-10-final-product-endpoints.webp) | Product creation, retrieval and both sorts: 16/16 assertions pass. |
| 2, 3, 7, 10 | [task10-11-final-order-creation.webp](final-evidence/task10-11-final-order-creation.webp) | Five order creation requests including duplicate priority: 15/15 assertions pass. |
| 2, 3, 7, 10 | [task10-12-final-order-and-bst-results.webp](final-evidence/task10-12-final-order-and-bst-results.webp) | Order retrieval: 3/3; BST inorder, highest and lowest: 9/9 assertions pass. |

The three final Task 2 images show 43 passing assertions in total (16 product, 18 order, 9 BST). They do not show the overall runner summary. The earlier product/customer run shows 25 passing assertions; eight seed requests show no response, so those requests are not counted as successful HTTP creation tests in that run.

## Evidence to locate on the laptops or capture

| Task | Suggested screenshot/evidence | Status |
|---|---|---|
| 1 | Database tables, relationship diagram and merged database PR | Previously reported; original images not recovered in this package |
| 2 | `07-post-product.png`, `08-get-products.png`, `11-post-customer.png`, `12-get-customers.png`, `13-input-validation.png` | Filenames visible in prior explorer screenshot; individual image files not recovered |
| 2 | Final full collection runner result (target 43/43 if collection is unchanged) | All 43 assertions shown across three final screenshots; overall summary not captured |
| 4 | `task04-unit-tests-passed.png` | Final JUnit screenshot recovered; historical original not recovered |
| 5 | `09-sort-by-price.png`, `10-sort-by-stock.png` | Prior test evidence and filenames documented; individual response screenshots not recovered |
| 6–8 | Source code | Actual text reviewed in conversation; optional screenshots not required |
| 10 | Final documentation PR merge and recorded demo | Pending; development main synchronization verified |

The package excludes duplicate/status-only chat screenshots, troubleshooting logs unrelated to final evidence, and redundant intermediate Git status screens. No screenshots have been fabricated. Before committing, review all images for local paths, account names, email addresses, tokens, passwords or other information you do not want in the repository. The selected files still show some local paths and repository account information. Use synthetic customer data for the demo.
