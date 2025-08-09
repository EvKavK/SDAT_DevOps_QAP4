# Golf Club Tournament Management System

A REST API for managing golf club members and tournaments with advanced search capabilities.

## Requirements

- Spring Boot 2.7.4
- Maven
- MySQL
- Docker & Docker Compose
- JDK 17

## Quick Start with Docker

### Prerequisites
- Docker
- Docker Compose

### Running the Application

1. **Build and run with Docker Compose**
   ```
   docker-compose up --build
   ```

3. **Access the API**
   - The API will be available in: `http://localhost:8080`

## API Endpoints

### Member Endpoints
- `GET /api/members` - Get all members
- `GET /api/members/{id}` - Get member by ID
- `POST /api/members` - Create new member
- `PUT /api/members/{id}` - Update member
- `DELETE /api/members/{id}` - Delete member
- `GET /api/members/search/name?name={name}` - Search by name (case-insensitive)
- `GET /api/members/search/membership-type?membershipType={type}` - Search by membership type (BASIC, PREMIUM, VIP)
- `GET /api/members/search/phone?phoneNumber={phone}` - Search by phone number
- `GET /api/members/search/email?email={email}` - Search by email
- `GET /api/members/search/tournament-date?startDate={date}` - Find members by tournament start date
- `GET /api/members/search/tournament-date-range?startDate={date}&endDate={date}` - Find members by tournament date range

### Tournament Endpoints
- `GET /api/tournaments` - Get all tournaments
- `GET /api/tournaments/{id}` - Get tournament by ID
- `POST /api/tournaments` - Create new tournament
- `PUT /api/tournaments/{id}` - Update tournament
- `DELETE /api/tournaments/{id}` - Delete tournament
- `POST /api/tournaments/{tournamentId}/members/{memberId}` - Add member to tournament
- `DELETE /api/tournaments/{tournamentId}/members/{memberId}` - Remove member from tournament
- `GET /api/tournaments/{id}/members` - Get all members in a tournament
- `GET /api/tournaments/search/start-date?startDate={date}` - Search by start date
- `GET /api/tournaments/search/start-date-range?startDate={date}&endDate={date}` - Search by start date range
- `GET /api/tournaments/search/location?location={location}` - Search by location (case-insensitive)
- `GET /api/tournaments/search/entry-fee-range?minFee={min}&maxFee={max}` - Search by entry fee range
- `GET /api/tournaments/search/prize-range?minPrize={min}&maxPrize={max}` - Search by prize amount range
- `GET /api/tournaments/search/by-member-id?memberId={id}` - Find tournaments by member ID
- `GET /api/tournaments/search/by-member-name?memberName={name}` - Find tournaments by member name

## Screenshots
- Screenshots are located in `./screenshots/`