# Viết tài liệu API & chuẩn bị Postman

## I. Viết tài liệu API

### 1. Đăng nhập

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Đăng nhập</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>POST</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/auth/login</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Xác thực người dùng bằng email và mật khẩu, trả về JWT token.</th>
        </tr>
        <tr>
            <th>Request body</th>
            <th>Json {"email": "user@example.com","password": "password123"}</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {"success": true,"message": "Login successful","data": {"accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...","expire": "2025-07-31T23:59:59Z"}}</th>
        </tr>
        <tr>
            <th>Response - 401</th>
            <th>Json {"success": false,"message": "Invalid email or password"}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {"success": false,"message": "Validation failed","errors": [{ "field": "email", "message": "Invalid email format" },{ "field": "password", "message": "Password is required" }]}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Email is required and valid format <br>- Password is required</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

### 2. Đăng ký

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Đăng ký</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>POST</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/auth/register</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Tạo tài khoản mới.</th>
        </tr>
        <tr>
            <th>Request body</th>
            <th>Json {"fullName": "Jane Doe","email": "jane@example.com","password": "password123"}</th>
        </tr>
        <tr>
            <th>Response - 201</th>
            <th>Json {"success": true,"message": "Registration successful","data": {"userId": 1,"fullName": "Jane Doe","email": "jane@example.com"}}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {"success": false,"message": "Validation failed","errors": [{ "field": "fullName", "message": "Full name is required" },{ "field": "email", "message": "Invalid email format" },{ "field": "password", "message": "Password must be at least 8 characters and containletters and numbers" }]}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Full Name ís required <br>- Email is required, valid format and must be unique <br>- Password is required, Password must be at least 8 characters and contain letters and numbers</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>201 Created, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

### 3. Quản lý sự kiện

#### a. Thêm sự kiện

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Thêm sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>POST</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/events</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Tạo một sự kiện mới</th>
        </tr>
        <tr>
            <th>Request body</th>
            <th>Json {"title": "Art Exhibition","dateTime": "2025-05-12T10:00:00","location": "Modern Art Gallery, New York","price": 25.00,"description": "Lorem ipsum dolor sit amet...","imageUrl": "https://cdn.example.com/events/art_exhibition.jpg"}</th>
        </tr>
        <tr>
            <th>Response - 201</th>
            <th>Json {"success": true,"message": "Event created successfully","data": {"id": 123,"title": "Art Exhibition","dateTime": "2025-05-12T10:00:00","location": "Modern Art Gallery, New York","price": 25.00,"description": "Lorem ipsum dolor sit amet...","imageUrl": "https://cdn.example.com/events/art_exhibition.jpg"}}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 403</th>
            <th>Json {
"success": false,
"message": "Forbidden – You do not have permission to perform this action"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "title", "message": "Title is required" },
{ "field": "price", "message": "Price must be >= 0" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Title ís required <br>- Date&Time is required and must be in the future <br>- Location is required <br>- Price is required and muste be >= 0 <br>- Description must be less than 1000 characters <br>- Image URL is valid</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>201 Created, 401 Unauthorized, 403 Forbidden, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

#### b. Cập nhật sự kiện

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Cập nhật sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>PUT</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/events/{id}</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Cập nhật thông tin sự kiện theo id</th>
        </tr>
        <tr>
            <th>Request body</th>
            <th>Json {
"title": "Art Exhibition (Updated)",
"dateTime": "2025-05-12T11:00:00",
"location": "Modern Art Gallery, New York",
"price": 30.00,
"description": "Updated description",
"imageUrl": "https://cdn.example.com/events/art_exhibition_updated.jpg"
}</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Event updated successfully",
"data": {
"id": 123,
"title": "Art Exhibition (Updated)",
"dateTime": "2025-05-12T11:00:00",
"location": "Modern Art Gallery, New York",
"price": 30.00,
"description": "Updated description",
"imageUrl": "https://cdn.example.com/events/art_exhibition_updated.jpg"
}
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 403</th>
            <th>Json {
"success": false,
"message": "Forbidden – You do not have permission to perform this action"
}</th>
        </tr>
        <tr>
            <th>Response - 404</th>
            <th>Json {
"success": false,
"message": "Event not found"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "dateTime", "message": "Date & Time must be in the future" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Id is required, integer > 0, exists</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 403 Forbidden, 404 Not Found, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

#### c. Xóa sự kiện

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Xóa sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>DELETE</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/events/{id}</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Xóa sự kiện theo id</th>
        </tr>
        <tr>
            <th>Response - 204</th>
            <th>(No body)</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 403</th>
            <th>Json {
"success": false,
"message": "Forbidden – You do not have permission to perform this action"
}</th>
        </tr>
        <tr>
            <th>Response - 404</th>
            <th>Json {
"success": false,
"message": "Event not found"
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Id is required, integer > 0, exists</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>204 No Content, 401 Unauthorized, 403 Forbidden, 404 Not Found</th>
        </tr>
    </tbody>
</table>

#### d. Lấy danh sách sự kiện

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Lấy danh sách sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>GET</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/events</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Lấy danh sách các sự kiện phổ biến, sắp diễn ra, hoặc theo địa điểm.</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Events fetched successfully",
"data": [
{
"id": 101,
"title": "Art Exhibition",
"dateTime": "2025-05-12T10:00:00",
"location": "Modern Art Gallery, New York",
"price": 25.00,
"description": "Lorem ipsum dolor sit amet...",
"imageUrl": "https://cdn.example.com/events/art_exhibition.jpg"
}
]
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "type", "message": "Invalid type value" },
{ "field": "page", "message": "Page must be a positive integer" }, { "field": "size", "message": "Size must be a positive integer" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Type optional in [popular, upcoming, nearby] <br>- Page optional, integer >= 1 <br>- Size optional, integer >= 1</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

#### e. Chi tiết sự kiện

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Chi tiết sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>GET</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/events/{id}</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Xem chi tiết sự kiện theo id.</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Event detail fetched successfully",
"data": {
"id": 101,
"title": "Art Exhibition",
"dateTime": "2025-05-12T10:00:00",
"location": "Modern Art Gallery, New York",
"price": 25.00,
"description": "Lorem ipsum dolor sit amet...",
"imageUrl": "https://cdn.example.com/events/art_exhibition.jpg"
}
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 404</th>
            <th>Json {
"success": false,
"message": "Event not found"
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Id is required, integer > 0, exists</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 404 Not Found</th>
        </tr>
    </tbody>
</table>

### 4. Đặt vé

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Đặt vé</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>POST</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/bookings</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Đặt vé cho sự kiện.</th>
        </tr>
        <tr>
            <th>Request Body</th>
            <th>Json {
"eventId": 101,
"quantity": 2
}</th>
        </tr>
        <tr>
            <th>Response - 201</th>
            <th>Json {
"success": true,
"message": "Booking successful",
"data": {
"bookingId": 501,
"event": {
"id": 101,
"title": "Art Exhibition",
"dateTime": "2025-05-12T10:00:00",
"location": "Modern Art Gallery, New York"
},
"quantity": 2,
"totalPrice": 50.00
}
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [ { "field": "eventId", "message": "Event not found" },
{ "field": "quantity", "message": "Quantity must be at least 1" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Event Id is required, integer > 0, exists <br>- Quantity is required, integer >= 1</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

### 5. Xem vé của tôi

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Xem vé sự kiện</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>GET</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/tickets</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Lấy danh sách vé đã mua của người dùng.</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Tickets fetched successfully",
"data": [
{
"ticketId": 1001,
"event": {
"id": 101,
"title": "Art Exhibition",
"dateTime": "2025-05-12T10:00:00",
"location": "Modern Art Gallery, New York"
},
"quantity": 1,
"status": "PAID"
}
]
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login to access this resource"
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- JWT Token hợp lệ</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized</th>
        </tr>
    </tbody>
</table>

### 6. Thanh toán

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Thanh toán</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>POST</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/payments</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Thanh toán cho booking.</th>
        </tr>
        <tr>
            <th>Request Body</th>
            <th>Json {
"bookingId": 501,
"cardNumber": "1234 5678 9012 3456",
"expiry": "12/25",
"cvv": "123"
}</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Tickets fetched successfully",
"data": [
{
"ticketId": 1001,
"event": {
"id": 101,
"title": "Art Exhibition",
"dateTime": "2025-05-12T10:00:00",
"location": "Modern Art Gallery, New York"
},
"quantity": 1,
"status": "PAID"
}
]
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "bookingId", "message": "Booking not found or already paid" },
{ "field": "cardNumber", "message": "Invalid card number" },
{ "field": "expiry", "message": "Invalid expiry format" },
{ "field": "cvv", "message": "Invalid CVV" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Booking Id is required, integer > 0, exists, unpaid <br>- Car Number is required, valid format(16 digits) <br>- Expiry is required, valid MM/YY <br>- CVV is required, 3-4 digits</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

### 7. Cài đặt nhắc nhỏ

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Cài đặt nhắc nhở</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>PUT</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/users/reminders</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Cập nhật tuỳ chọn nhắc nhở sự kiện.</th>
        </tr>
        <tr>
            <th>Request Body</th>
            <th>Json {
"eventReminder": true
}</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Reminder settings updated successfully",
"data": {
"eventReminder": true
}
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "eventReminder", "message": "Must be true or false" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Event Reminder is required and must be true or false</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

### 8. Hồ sơ cá nhân

<table>
    <thead>
        <tr>
            <th>Mục</th>
            <th>Nội dung ví dụ</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th>Tên API</th>
            <th>Hồ sơ cá nhân</th>
        </tr>
        <tr>
            <th>Method</th>
            <th>PUT</th>
        </tr>
        <tr>
            <th>Endpoint</th>
            <th>/api/users/profile</th>
        </tr>
        <tr>
            <th>Mô tả</th>
            <th>Cập nhật thông tin cá nhân.</th>
        </tr>
        <tr>
            <th>Request Body</th>
            <th>Json {
"fullName": "Jane Doe",
"avatar": "https://cdn.example.com/avatars/user123.jpg"
}</th>
        </tr>
        <tr>
            <th>Response - 200</th>
            <th>Json {
"success": true,
"message": "Profile updated successfully",
"data": {
"userId": 1,
"fullName": "Jane Doe",
"email": "jane@example.com",
"avatar": "https://cdn.example.com/avatars/user123.jpg"
}
}</th>
        </tr>
        <tr>
            <th>Response: Token hết hạn - 401</th>
            <th>Json {
"success": false,
"message": "Token has expired"
}</th>
        </tr>
        <tr>
            <th>Response: Token sai/giả mạo - 401</th>
            <th>Json {
"success": false,
"message": "Invalid token"
}</th>
        </tr>
        <tr>
            <th>Response: Không gửi Token - 401</th>
            <th>Json {
"success": false,
"message": "Unauthorized – Please login"
}</th>
        </tr>
        <tr>
            <th>Response - 422</th>
            <th>Json {
"success": false,
"message": "Validation failed",
"errors": [
{ "field": "fullName", "message": "Full name is required" },
{ "field": "avatar", "message": "Invalid avatar URL" }
]
}</th>
        </tr>
        <tr>
            <th>Validation</th>
            <th>- Full Name is required <br>- Avatar URL is optional and valid URL</th>
        </tr>
        <tr>
            <th>Status Codes</th>
            <th>200 OK, 401 Unauthorized, 422 Unprocessable Entity</th>
        </tr>
    </tbody>
</table>

