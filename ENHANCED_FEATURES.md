# Waste Pickup Project - Enhanced Features Documentation

## 📊 New Features Added

### 1. **Vehicle Management Service**
Complete CRUD operations for vehicle inventory management.

**File**: `VehicleService.java`

**Methods**:
- `createVehicle()` - Register new waste collection vehicle
- `getVehicleById()` - Retrieve specific vehicle details
- `getAllVehicles()` - Get list of all vehicles
- `getVehiclesByArea()` - Filter vehicles by operational area
- `updateVehicle()` - Modify vehicle information
- `activateVehicle()` - Mark vehicle as operational
- `deactivateVehicle()` - Mark vehicle as inactive
- `deleteVehicle()` - Remove vehicle from system

---

### 2. **User Management Service**
Profile management and authentication features for users.

**File**: `UserService.java`

**Methods**:
- `getUserById()` - Get user by ID
- `getUserByEmail()` - Find user by email address
- `getAllUsers()` - List all registered users
- `updateUserProfile()` - Update user information (name, area)
- `changePassword()` - Change user password with validation
- `deleteUser()` - Remove user account
- `countTotalUsers()` - Get total user count

---

### 3. **Enhanced Pickup Request Service**
Advanced pickup management with status filtering and cancellation.

**File**: `PickupRequestService.java`

**Methods**:
- `createPickup()` - Create new pickup request
- `getUserPickups()` - Get all user pickups
- `getPickupById()` - Retrieve specific pickup details
- `getUserCompletedPickups()` - Filter completed pickups
- `getUserPendingPickups()` - Filter pending pickups
- `getUserAssignedPickups()` - Filter assigned pickups
- `cancelPickup()` - Cancel pending request
- `getPickupsByStatus()` - Filter by any status
- `countPickupsByStatus()` - Get count by status
- `countUserPickups()` - Count user's total pickups

---

### 4. **Global Exception Handler**
Centralized error handling with consistent response format.

**File**: `GlobalExceptionHandler.java`

**Features**:
- Handles `ResourceNotFoundException` (404)
- Handles `IllegalArgumentException` (400)
- Handles generic `RuntimeException` (500)
- Handles global exceptions (500)
- Returns standardized error response with timestamp, status, message, and path

**Response Format**:
```json
{
  "timestamp": "2026-01-29T10:30:45.123456",
  "status": 404,
  "error": "Not Found",
  "message": "Resource not found",
  "path": "/admin/vehicles/999"
}
```

---

### 5. **Admin Pickup Controller** (Enhanced)
18 comprehensive endpoints for admin operations.

**Endpoint**: `GET /admin/pickups/pending`
- View all pending pickup requests

**Endpoint**: `GET /admin/pickups/assigned`
- View all assigned pickups

**Endpoint**: `GET /admin/pickups/completed`
- View all completed pickups

**Endpoint**: `GET /admin/pickups/all`
- View all pickups in system

**Endpoint**: `GET /admin/pickups/{pickupId}`
- Get specific pickup details

**Endpoint**: `POST /admin/pickups/{pickupId}/assign/{vehicleId}`
- Assign vehicle to pickup request

**Endpoint**: `POST /admin/pickups/{pickupId}/complete`
- Mark pickup as completed

**Endpoint**: `POST /admin/pickups/{pickupId}/reassign/{vehicleId}`
- Reassign different vehicle to pickup

**Endpoint**: `GET /admin/vehicles`
- List all vehicles

**Endpoint**: `GET /admin/vehicles/area/{area}`
- Get vehicles by operational area

**Endpoint**: `GET /admin/vehicles/{vehicleId}`
- Get vehicle details

**Endpoint**: `POST /admin/vehicles`
- Create new vehicle
- **Request Body**:
```json
{
  "vehicleNumber": "WP-004",
  "area": "Midtown",
  "admin": {"id": 1},
  "active": true
}
```

**Endpoint**: `PUT /admin/vehicles/{vehicleId}`
- Update vehicle information

**Endpoint**: `PATCH /admin/vehicles/{vehicleId}/deactivate`
- Deactivate vehicle

**Endpoint**: `PATCH /admin/vehicles/{vehicleId}/activate`
- Activate vehicle

**Endpoint**: `DELETE /admin/vehicles/{vehicleId}`
- Delete vehicle from system

**Endpoint**: `GET /admin/statistics`
- Dashboard statistics showing:
  - Total pickups
  - Pending pickups count
  - Assigned pickups count
  - Completed pickups count
  - Cancelled pickups count
  - Total vehicles
  - Active vehicles count

**Endpoint**: `GET /admin/pickups/status/{status}`
- Get count of pickups by specific status
- Valid statuses: REQUESTED, ASSIGNED, COMPLETED, CANCELLED

---

### 6. **User Controller** (New)
8 endpoints for user profile and account management.

**Endpoint**: `GET /users/profile`
- Get current logged-in user profile

**Endpoint**: `PUT /users/profile`
- Update current user's profile information
- **Request Body**:
```json
{
  "name": "Updated Name",
  "area": "New Area"
}
```

**Endpoint**: `POST /users/change-password`
- Change current user's password
- **Request Body**:
```json
{
  "oldPassword": "current123",
  "newPassword": "newpass456",
  "confirmPassword": "newpass456"
}
```

**Endpoint**: `GET /users/{userId}`
- Get user details by ID (Admin only)

**Endpoint**: `GET /users`
- List all registered users (Admin only)

**Endpoint**: `GET /users/email/{email}`
- Get user by email (Admin only)

**Endpoint**: `DELETE /users/{userId}`
- Delete user account (Admin only)

**Endpoint**: `GET /users/stats/total`
- Get total user count statistics

---

### 7. **User Pickup Controller** (Enhanced)
8 comprehensive endpoints for user pickup management.

**Endpoint**: `POST /user/pickups`
- Create new pickup request
- **Request Body**:
```json
{
  "email": "user@example.com",
  "wasteType": "PLASTIC",
  "pickupDate": "2026-02-05",
  "timeSlot": "09:00-11:00"
}
```

**Endpoint**: `GET /user/pickups/my`
- Get all user's pickups

**Endpoint**: `GET /user/pickups/pending`
- Get pending pickups only

**Endpoint**: `GET /user/pickups/assigned`
- Get assigned pickups only

**Endpoint**: `GET /user/pickups/completed`
- Get completed pickups only

**Endpoint**: `GET /user/pickups/{pickupId}`
- Get specific pickup details

**Endpoint**: `POST /user/pickups/{pickupId}/cancel`
- Cancel pending pickup request
- **Note**: Only REQUESTED status pickups can be cancelled

**Endpoint**: `GET /user/pickups/stats`
- Get user's pickup statistics showing:
  - Total pickups
  - Pending count
  - Assigned count
  - Completed count

---

## 📋 New DTOs

### `ChangePasswordRequest.java`
```java
{
  "oldPassword": String,
  "newPassword": String,
  "confirmPassword": String
}
```
- Includes validation method `isPasswordsMatching()`

---

## 🔐 Security Configuration Updates

**Protected Routes**:
- `/user/**` - Requires ROLE_USER
- `/users/profile` - Requires ROLE_USER
- `/users/change-password` - Requires ROLE_USER
- `/admin/**` - Requires ROLE_ADMIN

**Public Routes**:
- `/auth/register` - POST
- `/auth/login` - POST
- `/` - Static files

---

## 📊 Statistics & Reporting

### Admin Dashboard Statistics
```json
{
  "totalPickups": 150,
  "pendingPickups": 25,
  "assignedPickups": 45,
  "completedPickups": 78,
  "cancelledPickups": 2,
  "totalVehicles": 10,
  "activeVehicles": 9
}
```

### User Pickup Statistics
```json
{
  "totalPickups": 5,
  "pendingPickups": 1,
  "assignedPickups": 2,
  "completedPickups": 2
}
```

### User Statistics
```json
{
  "totalUsers": 42
}
```

---

## 🚀 Example API Calls

### Create New Vehicle
```bash
curl -X POST http://localhost:8080/admin/vehicles \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic admin@wastepickup.com:admin123" \
  -d '{
    "vehicleNumber": "WP-005",
    "area": "Suburban",
    "active": true
  }'
```

### Request Pickup
```bash
curl -X POST http://localhost:8080/user/pickups \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic john@example.com:user123" \
  -d '{
    "wasteType": "ELECTRONIC",
    "pickupDate": "2026-02-10",
    "timeSlot": "14:00-16:00"
  }'
```

### Get Admin Statistics
```bash
curl -X GET http://localhost:8080/admin/statistics \
  -H "Authorization: Basic admin@wastepickup.com:admin123"
```

### Change Password
```bash
curl -X POST http://localhost:8080/users/change-password \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic john@example.com:user123" \
  -d '{
    "oldPassword": "user123",
    "newPassword": "newpass789",
    "confirmPassword": "newpass789"
  }'
```

---

## 📈 Project Statistics

**Total Endpoints**: 42
- Admin Endpoints: 18
- User Endpoints: 8
- Pickup Endpoints: 8
- Auth Endpoints: 2
- User Profile Endpoints: 8

**Services**: 7
- AuthService
- AdminPickupService
- PickupRequestService
- VehicleService (NEW)
- UserService (NEW)
- CurrentUserService
- CustomUserDetailsService

**Controllers**: 4
- AuthController
- AdminPickupController (Enhanced)
- UserPickupController (Enhanced)
- UserController (NEW)

**Models**: 6
- User
- PickupRequest
- Vehicle
- WasteType (Enum)
- PickupStatus (Enum)
- Role (Enum)

**Exception Handling**: 2
- GlobalExceptionHandler (NEW)
- ResourceNotFoundException (NEW)

---

## ✅ Build Status
✅ **All Changes Compiled Successfully**
✅ **Ready for Deployment**

---

**Date**: January 29, 2026
**Version**: 2.0.0 (Enhanced)
