# MaintainToronto

A web app that connects people in Toronto with lawn mowing and snow removal companies. I started it after seeing my elderly neighbour struggle to find good, affordable help.

This is a work in progress.

## What it does

- **Homeowners** sign up, filter companies by service, cost and rating, and send service requests.
- **Companies** sign up with their services and price per square foot, and see the requests sent to them.
- **Admins** see company ratings, requests open for more than 30 days, and snow removal demand.

## Tech stack

- Java 17, Spring Boot, Spring Data JPA
- MySQL
- Thymeleaf and CSS
- REST APIs for users, companies and service requests

## Run it

1. Create an empty MySQL database named `maintaintoapp`.
2. Set your database login and let Spring create the tables:

   ~~~bash
   export DB_USERNAME=your_username
   export DB_PASSWORD=your_password
   export SPRING_JPA_HIBERNATE_DDL_AUTO=update
   ~~~

3. Start the app:

   ~~~bash
   sh mvnw spring-boot:run
   ~~~

4. Open http://localhost:8082

Passwords are stored as BCrypt hashes, so the password columns need at least 60 characters. Accounts created before this change need to register again.

## Next steps

- Use AI to match homeowners with the right company
