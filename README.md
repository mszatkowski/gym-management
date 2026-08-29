# Gym Membership Management System

REST API for gym, membership plan and member management. 

## Running the application
To build and run the application using Maven, open a terminal in the project's root directory and run the following command:

```bash
./mvnw spring-boot:run
```

## Endpoint list

* `POST /api/gyms` - Creating a new gym
* `GET /api/gyms` - Getting the list of gyms
* `POST /api/gyms/{gymId}/plans` - Creating a new membership plan
* `GET /api/gyms/{gymId}/plans` - Getting the list of membership plans for a specific gym
* `POST /api/members` - Registering a new member to a plan
* `GET /api/members` - Getting the list of all members
* `DELETE /api/members/{memberId}` - Cancelling the subscription of a member
* `GET /api/reports/revenue` - Getting the revenue report

## Example queries (cURL)

**1. Creating a new gym**

```bash
curl -X POST http://localhost:8080/api/gyms \
-H "Content-Type: application/json" \
-d '{
  "name": "Example Gym",
  "address": "Example Street",
  "phoneNumber": "123456789"
}'
```

**2. Getting the list of gyms**

```bash
curl -X GET http://localhost:8080/api/gyms
```

**3. Creating a new membership plan**

```bash
curl -X POST http://localhost:8080/api/gyms/1/plans \
-H "Content-Type: application/json" \
-d '
{
  "name": "Example Plan",
  "planType": "BASIC",
  "durationMonths": 1,
  "price": 100.00,
  "currency": "PLN",
  "maxMembers": 10
}'
```

**4. Registering a new member**

```bash
curl -X POST http://localhost:8080/api/members \
-H "Content-Type: application/json" \
-d '{
  "fullName": "Jan Kowalski",
  "email": "jan.kowalski@gmail.com",
  "membershipPlanId": 1
}'
```

**5. Getting the revenue report**

```bash
curl -X GET http://localhost:8080/api/reports/revenue
```