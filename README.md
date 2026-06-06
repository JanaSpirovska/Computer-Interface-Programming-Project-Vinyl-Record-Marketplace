# Computer-Interface-Programming-Project-Vinyl-Record-Marketplace
# Vinyl Record Marketplace API project
# Made by ID 6075 - Jana Spirovska

# Description
My project, Vinyl Record Marketplace API is a Spring Boot Rest application. It allows sellers to list vinyl records for sale and buyers to purchase them. Each listing represents a partciular physical copy of a record with its own condition grade, price, as well as seller information. Buyers can browse listings, place orders, and sellers can manage their own available listings. This application also contains a sales by genre report.

# Running the Project
./mvnw spring-boot:run

# API Key
Use the following API key for all requests:
demo-key-2026

# Example header:
X-API-Key:  demo-key-2026

# Example cURL Commands
# Create a Listing
curl -X POST http://localhost:8080/listings \
-H "Content-Type: application/json" \
-H "X-API-Key: demo-key-2026" \
-d '{
  "artist":"Toto",
  "albumTitle":"IV",
  "year":1982,
  "genre":"ROCK",
  "condition":"VG_PLUS",
  "priceEur":45,
  "sellerId":12
}'

# Get a Listing
curl -X GET http://localhost:8080/listings/1 \
-H "X-API-Key: demo-key-2026"
Update a Listing
curl -X PUT http://localhost:8080/listings/1 \
-H "Content-Type: application/json" \
-H "X-API-Key: demo-key-2026" \
-d '{
  "artist":"Toto",
  "albumTitle":"IV",
  "year":1982,
  "genre":"ROCK",
  "condition":"NEAR_MINT",
  "priceEur":50,
  "sellerId":12
}'

# Delete a Listing (Soft Delete)
curl -X DELETE http://localhost:8080/listings/1 \
-H "X-API-Key: demo-key-2026"
Sales by Genre Report
curl -X GET http://localhost:8080/reports/sales-by-genre \
-H "X-API-Key: demo-key-2026"

# Business Invariant
Once a listing is marked as sold (status SOLD), it cannot be edited, deleted, relisted, or purchased again; any attempt to purchase an already sold listing returns HTTP 409 Conflict.

# Invariant Enforcement
In order to enforce the invariant, the application service layer uses a transactional order-placement operation. The endpoint which is responsible for creating an order is annotated with @Transactional, therefore it retrieves the latest version of the listing from the database, verifies that its status is AVAILABLE, and then swiftly changes the status to SOLD Before saving the order. Any further attempt to create another order for the same listing detects the SOLD status and therefore throws a ConflictException and the request returns HTTP 409 Conflict. 
