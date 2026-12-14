# Task 8 — Fix and Complete Provided Code

This review compares the embedded examples in the instructor's assignment with the Java source provided during Tasks 3, 5, 6, 7 and 8. It documents the corrections without reproducing the full instructor code.

| Requirement | Original issue | Implemented correction |
|---|---|---|
| BST insertion | Lower priority assigned right; higher assigned left | Lower left; higher right |
| BST duplicates | Equal case had an empty TODO | Insert equal priorities into right subtree, retaining distinct orders |
| Inorder | Only printed current node | Recursively visit left, node, right; return list for REST response |
| Highest | Followed left pointers and assumed nonempty root | Follow right pointers; return null on empty tree |
| Lowest | Not provided | Follow left pointers; return null on empty tree |
| Insertion Sort | Started at index 0 with j = i; compared current element against itself before shifting; condition used less-than | Start at 1, compare predecessor via j = i - 1, shift larger elements right and insert at j + 1 |
| Sorting criteria | Price-specific implementation | One generic manual algorithm supplied a price or stock comparator |
| Product controller | Ignored `by` and always called price sorting | Forward `by` to ProductService; expose retrieval and creation endpoints as well |
| Product service | Returned an empty ArrayList and had unfinished sorting | Inject ProductRepository, call findAll, select comparator and call InsertionSort; reject unsupported sort criteria |
| Database integration | Incomplete example lacked persistence integration | Four JpaRepository interfaces; services use repositories; transactional order and item creation |
| Entity relationships | Required mappings to implement | Three bidirectional one-to-many/many-to-one pairs with non-null owning join columns |
| HTTP verbs | Incomplete endpoint set | GET for reads, POST for creation, appropriate 200/201 responses and 400/404 error paths |

## Design decisions

Constructor injection replaces field injection. It is a design choice rather than a correction of a Java syntax error. The controller delegates business logic to services. The sorting algorithm creates a list copy rather than changing the repository result directly. Order priority insertion occurs on successful creation and existing orders are reloaded at startup. The shared tree is accessed through synchronized service methods.

## Evidence and limitations

The reviewed source demonstrates the implementation. Postman evidence shows the missing BST endpoints initially returned 404, then all nine BST assertions passed following integration. Unit testing completion was reported by the developer. A fresh live schema inspection, final consolidated runner result, and final unit-test screenshot are not included in the available evidence.
