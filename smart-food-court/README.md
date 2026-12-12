# Smart Food Court

## Run
Needs JDK 21, Maven and a running MySQL 8.

1. Set your MySQL password (and DB_USERNAME if it is not root).
   - Windows PowerShell: `$env:DB_PASSWORD="yourpassword"`
   - macOS/Linux: `export DB_PASSWORD=yourpassword`
2. In this folder, in the same terminal: `mvn spring-boot:run`
3. Open http://localhost:8080

## Test
- The page lists 5 items under 3 restaurants. Slice House shows "not available now".
- Search and "Vegetarian only" narrow the list.
- Postman: GET http://localhost:8080/api/menu returns JSON.

## Progress
- Done (not yet compiled or tested): project setup, restaurant and menu tables, sample data, read-only menu API and page.
- Next: login and roles; restaurant and menu editing; cart and orders; payments and invoices.
- Later: inventory, employees, reviews, loyalty, reports, smart features.
- Sample prices are in taka (৳).
