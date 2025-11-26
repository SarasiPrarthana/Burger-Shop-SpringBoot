🍔 Burger Shop Backend
A lightweight and modular Spring Boot backend for a burger shop, featuring Item, Order, and Order Detail management. Built using Spring Boot, MySQL, Hibernate JPA, and Layered Architecture for clean and maintainable code. 🚀

📌 Features
🧾 Item Management – Add, update, delete, and view burger items
🛒 Order Management – Create and manage customer orders
🍟 Order Detail Handling – Track item quantities, prices & order breakdown
💾 MySQL Integration – Secure and persistent DB connection
🔄 Spring Boot + Hibernate – Smooth and efficient ORM
📂 Layered Architecture – Controller, Service, Repository separation

🛠️ Tech Stack
Technology	Purpose
☕ Java 17+	Language
🌱 Spring Boot	Backend framework
🗄️ MySQL	Database
🧵 Hibernate JPA	ORM
🔧 Maven	Dependency management
🧱 Project Structure
src/main/java
 └── com.example.burgershop
      ├── controller    # API endpoints
      ├── service       # Business logic
      ├── repository    # Database access (JPA)
      ├── entity        # Hibernate entities
      └── dto           # Data transfer objects

📮 API Endpoints (Sample)
🧾 Item APIs
Method	Endpoint	Description
GET	/api/items	Get all items
POST	/api/items	Add new item
PUT	/api/items/{id}	Update item
DELETE	/api/items/{id}	Delete item
🛒 Order APIs
Method	Endpoint	Description
POST	/api/orders	Create order
GET	/api/orders/{id}	Get order by ID
