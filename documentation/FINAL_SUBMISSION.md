# Task 10 — Final submission and demonstration

The instructor requires (1) all source code in a GitHub repository, (2) a demo video showing API working in Postman, BST traversal results and sorting results, and (3) a Markdown file answering all questions and outlining where and when AI was used. The README, correction log and screenshots are supplementary.

## Final local verification (Windows)

Before staging documentation, check the active branch and repository state:

```powershell
git fetch origin
git branch --show-current
git status -sb
git log -5 --oneline
```

Verify that the Task 2 and Task 4 branches have been merged or are included in the intended final branch. Do not overwrite uncommitted files. The screenshots confirm that all development PRs are merged and local main matches remote main at `32dd0a3`. The final documentation branch already exists. Switch to it rather than recreating it:

```powershell
git switch feature/task-10-final-submission
git status -sb
```

Final testing was completed on Windows on December 14, 2026: three JUnit tests passed with BUILD SUCCESS, and all 43 Task 2 API assertions are visible as passing across three screenshots. The overall runner summary is not visible. These commands are retained for reproducibility, not a request to repeat the tests:

```powershell
.\mvnw.cmd "-Dtest=WarehouseAlgorithmsTest" test
.\start-app.ps1
```

Use a second terminal if needed. The final Postman collection creates test records. Check that it has valid existing customer/product data and review the requests before a run. Do not delete existing records merely to obtain clean screenshots.

## Demo recording plan (suggested 5–7 minutes; no duration specified by instructor)

| Segment | Show on screen | Suggested explanation |
|---|---|---|
| 0:00–0:40 | Project structure and running server | This Spring Boot API manages products, customers and orders using MySQL. Controllers delegate to services and JPA repositories. |
| 0:40–1:40 | POST and GET products; customer setup | Show 201 Created and 200 OK. Use sample data with different prices and stock levels. |
| 1:40–2:40 | GET products sorted by price and stock | Show actual JSON values in ascending order. Explain that the same manually implemented Insertion Sort receives a different comparator. |
| 2:40–3:50 | POST orders and GET orders | Demonstrate orders with different priorities and at least one duplicate. Explain that order and items are saved in a transaction and the BST is updated after success. |
| 3:50–4:50 | GET inorder, highest and lowest | Point out ascending priorities, duplicate retention and actual extreme results. Explain left/lower and right/higher-or-equal. Existing records affect the results. |
| 4:50–5:40 | Source code for BST and InsertionSort; JUnit results | Explain the correction of insertion direction, recursive traversal and manual shifting. Show the three test results if available. |
| 5:40–6:10 | GitHub documentation | Point out the theory/AI disclosure file, README and screenshot evidence. |

You can use individual requests from the supplied Postman collection. For the video, open the Response body rather than only the test runner or headers, so the instructor can see the actual sorted values. Do not expose credentials, tokens or real customer data. Check that the recording plays and that text/audio are legible.

## GitHub final commit

Copy the documentation files into the project, reviewing the current README before replacing or merging it. Preserve any existing screenshots. Review staged changes before committing:

```powershell
git add -- README.md APPLICATION_THEORY.md documentation/CODE_CORRECTIONS.md documentation/SCREENSHOT_INDEX.md documentation/FINAL_SUBMISSION.md documentation/final-evidence documentation/postman/Warehouse_Task02_API_Requirements.postman_collection.json
git diff --cached --stat
git diff --cached -- README.md APPLICATION_THEORY.md
git commit -m "Complete Task 10 - Final project documentation"
git push -u origin feature/task-10-final-submission
```

The updated package already includes final testing and Git verification screenshots under `documentation/final-evidence/`. Add any further screenshots separately using their actual paths. Create a PR to main and verify it merges. Confirm the final source and Markdown files are visible on GitHub. If using Ubuntu, Git commands are identical; use `./mvnw` and local environment variables for the build/run steps.

## Final submission checklist

- [ ] All source code and required tests are present in the final GitHub branch.
- [ ] Review the theory answers and AI disclosure for accuracy and course compliance.
- [ ] Commit `APPLICATION_THEORY.md` to GitHub.
- [ ] Record and verify the demo video: Postman API, BST traversal and sorting.
- [ ] Submit the repository link and video according to instructor directions (submission platform and video format not specified in the provided document).
- [ ] Supplementary: merge README, code corrections and screenshot register.
- [x] Supplementary: final unit-test evidence and individual passing API assertions captured.
- [ ] Supplementary: add final PR merge screenshot and any missing historical images you wish to include.

The application was reviewed using source excerpts and historical results, not a fresh checkout of the final GitHub repository. This checklist remains open until documentation is merged and the recording and submission are completed.
