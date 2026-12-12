#🔐 Digital Time Capsule

A Spring Boot REST API application that allows users to create digital time capsules containing personal messages and memories that can be unlocked at a specified future date.

🚀 Features
- Create a new time capsule
- Retrieve all capsules
- Retrieve a capsule by ID
- Filter capsules by category
- Unlock capsules based on unlock date
- Update existing capsules
- Delete capsules

🛠️ Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

📌 API Endpoints

| Method | Endpoint                             | Description            |
|--------|--------------------------------------|------------------------|
| POST   | `/capsule/create`                    | Create a capsule       |
| GET    | `/capsule/getCapsules`               | Retrieve all capsules  |
| GET    | `/capsule/getCapsule/{id}`           | Retrieve capsule by ID |
| GET    | `/capsule/getCapsule/cat/{category}` | Filter by category     |
| PUT    | `/capsule/unlock/{id}`               | Unlock a capsule       |
| PUT    | `/capsule/update/{id}`               | Update a capsule       |
| DELETE | `/capsule/delete/{id}`               | Delete a capsule       |


 ⚙️ How to Run
1. Clone this repository.
2. Open the project in Spring Tool Suite or Eclipse.
3. Configure your MySQL database in "application.properties".
4. Run the main Spring Boot application.
5. Test the REST APIs using Postman.

👩‍💻 Developer
Developed as a learning project to practice Java, Spring Boot, REST APIs, and database integration.
