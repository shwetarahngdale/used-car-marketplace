# Used Car Marketplace REST API

A Java Spring MVC based REST API application for buying and selling used cars.

## Technologies Used
- Java
- Spring MVC
- Hibernate
- MySQL
- JSP
- Apache Tomcat

## Features

### Seller
- Register/Login
- Add Car
- Update Car Details
- Delete Car
- View Listed Cars

### Buyer
- Register/Login
- View Available Cars
- Search Cars
- Purchase Car

## Project Structure
- Controllers
- Services
- Models/Entities
- Hibernate Configuration
- JSP Views

## Database
Database Name: UsedCarMarketplace

## How to Run
1. Import project into Eclipse.
2. Configure MySQL database.
3. Update database credentials in `hibernate.cfg.xml`.
4. Add required libraries.
5. Deploy on Apache Tomcat.
6. Run the application.

 ## Postman API Collection

Base URL:
http://localhost:8080/usercarmarketplace

| Method | Endpoint | Description |
|----------|----------|----------|
| POST | /register | Register Buyer |
| POST | /register | Register Seller |
| POST | /login | Login as Buyer |
| POST | /login | Login as Seller |
| POST | /seller/cars/add | Add Car |
| GET | /cars | View All Cars |
| GET | /cars/details?carId={id} | View One Car |
| POST | /seller/cars/update | Update Car |
| POST | /seller/cars/markSold | Mark Car as Sold |
| GET | /seller/cars/sold | View Sold Cars |

## Sample Request

### Register Buyer

POST /register

Parameters:
- username
- password
- role = BUYER

### Register Seller

POST /register

Parameters:
- username
- password
- role = SELLER

### Add Car

POST /seller/cars/add

Parameters:
- brand
- model
- year
- color
- price
- description
- ownershipHistory

## Testing

All APIs have been tested successfully using Postman.
Status Code: 200 OK

## Project Workflow

1. Register Buyer/Seller
2. Login into System
3. Seller Adds Car
4. Buyer Views Available Cars
5. Seller Updates Car Details
6. Seller Marks Car as Sold
7. Seller Views Sold Cars

## Author
Shweta Rahangdale
