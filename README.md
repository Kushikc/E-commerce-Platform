E-commerce API
This is a robust and scalable E-commerce API built with Spring Boot, providing a complete backend solution for a modern online store. It uses JSON Web Tokens (JWT) for secure authentication and authorization, ensuring all sensitive operations are protected.

Key Features
Product Management: The API offers a full suite of CRUD (Create, Read, Update, Delete) operations, allowing administrators to easily manage product inventory, details, and categories.

Cart and Order Processing: Users can add products to a shopping cart, which is seamlessly managed by the system. The API then handles the complete order processing workflow, from checkout to order confirmation.

User Reviews and Ratings: The platform includes a dedicated system for user reviews and ratings, enabling customers to share feedback on products, which enhances the shopping experience for others.

Payment Processing: It includes a robust framework for handling secure payment transactions, integrating with a third-party payment gateway to ensure smooth and safe checkouts.

Logging and Error Handling: The system is designed for high reliability with extensive logging for all user transactions and admin actions. It features comprehensive error handling to manage system errors gracefully, providing clear and useful feedback.

Testing: The project maintains a high standard of code quality through a full suite of JUnit unit and integration tests, ensuring all features function as intended and the system remains stable with future updates.

Getting Started : 
Prerequisites :-
Java 17 or higher

Maven

A relational database (MySQL)



API Endpoints and Postman Workflow
After running the application, the API will be accessible at http://localhost:8087/. All protected endpoints require a JWT token in the Authorization header in the format Bearer <your_generated_token_here>.

Authentication
Register: POST /api/auth/register - Creates a new user account.

Login: POST /api/auth/login - Authenticates a user and returns a JWT token.

Postman Workflow
Get Your Token: Use a POST request to /api/auth/login with your user credentials to receive your JWT token.

Set Up Authorization: In Postman, go to the "Authorization" tab for your requests. Select "Bearer Token" from the type dropdown and paste the token you received in the previous step into the token field.

Test Protected Endpoints: With the token set, you can now access all protected endpoints.

Products
GET /api/products: Retrieve a list of all products.

POST /api/products: Create a new product (requires authentication).

GET /api/products/{id}: Retrieve a single product by its ID.

PUT /api/products/{id}: Update an existing product (requires authentication).

DELETE /api/products/{id}: Delete a product (requires authentication).

Cart and Orders
POST /api/cart/add: Add a product to the authenticated user's cart.

POST /api/orders/checkout: Finalize the cart and create a new order.

GET /api/orders: Retrieve a list of all orders for the authenticated user.

User Reviews and Ratings
POST /api/reviews/{productId}: Submit a review and rating for a specific product (requires authentication).

GET /api/reviews/{productId}: Retrieve all reviews for a specific product.

Payment Processing
POST /api/payments/process: Initiate a payment for a specific order.
