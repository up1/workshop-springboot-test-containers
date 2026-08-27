# API :: Get product by id


## API Specification
* GET /api/products/{id}
  * Path Parameters:
    * id (string) - The ID of the product to retrieve.
* Response:
  * 200 OK - The product was successfully retrieved.
    * Body (application/json):
      * id (string) - The ID of the product.
      * name (string) - The name of the product.
      * price (number) - The price of the product.
  * 400 Bad Request - The request was invalid or cannot be otherwise served.
  * 404 Not Found - The product with the specified ID was not found.
  * 500 Internal Server Error - An unexpected error occurred on the server.

## Database
* Table: products
  * Columns:
    * id (string) - The ID of the product.
    * name (string) - The name of the product.
    * price (number) - The price of the product.
    * created_at (datetime) - The timestamp when the product was created.
    * updated_at (datetime) - The timestamp when the product was last updated.

## Test cases
* Get product by valid ID
  * Request: GET /api/products/{valid_id}
  * Expected Response: 200 OK
* Get product by invalid ID
  * Request: GET /api/products/{invalid_id}
  * Expected Response: 404 Not Found
* Get product with malformed ID
  * Request: GET /api/products/{malformed_id}
  * Expected Response: 400 Bad Request
* Database error
  * Request: GET /api/products/{valid_id}
  * Expected Response: 500 Internal Server Error

Data for testing
* valid_id: "12345"
* invalid_id: "99999"
* malformed_id: "abcde"