<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="org.car.dao.Car" %>
<%@ page import="org.car.dao.Purchase" %>
<%@ page import="org.car.dao.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>${title}</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: Arial, sans-serif; background: #f0f2f5; }
        .navbar {
            background: #2c3e50;
            color: #fff;
            padding: 14px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 { font-size: 20px; }
        .navbar .nav-links a {
            color: #ccc;
            text-decoration: none;
            margin-left: 20px;
            font-size: 14px;
        }
        .navbar .nav-links a:hover { color: #fff; }
        .navbar .nav-links a.logout { color: #e74c3c; font-weight: bold; }
        .content { max-width: 1000px; margin: 30px auto; padding: 0 20px; }
        .alert {
            padding: 12px 16px;
            border-radius: 5px;
            margin-bottom: 20px;
            font-size: 14px;
            font-weight: bold;
        }
        .alert-success { background: #e0f7e9; color: #27ae60; border-left: 4px solid #27ae60; }
        .alert-error   { background: #ffe0e0; color: #c0392b; border-left: 4px solid #c0392b; }
        .form-card {
            background: #fff;
            padding: 28px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            margin-bottom: 28px;
        }
        .form-card h3 {
            margin-bottom: 20px;
            color: #2c3e50;
            font-size: 17px;
            border-bottom: 2px solid #f0f2f5;
            padding-bottom: 10px;
        }
        .form-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 14px;
        }
        .form-group { display: flex; flex-direction: column; }
        .form-group.full { grid-column: 1 / -1; }
        label { font-size: 13px; color: #555; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="number"], textarea {
            padding: 9px 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 14px;
            font-family: Arial, sans-serif;
        }
        input:focus, textarea:focus { outline: none; border-color: #4a90e2; }
        textarea { resize: vertical; min-height: 70px; }
        .btn {
            padding: 10px 24px;
            border: none;
            border-radius: 5px;
            font-size: 14px;
            cursor: pointer;
            margin-top: 16px;
        }
        .btn-primary { background: #4a90e2; color: #fff; }
        .btn-primary:hover { background: #357abd; }
        .btn-danger  { background: #e74c3c; color: #fff; }
        .btn-danger:hover { background: #c0392b; }
        .btn-warning { background: #f39c12; color: #fff; }
        .btn-warning:hover { background: #d68910; }
        .table-card {
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            overflow: hidden;
            margin-bottom: 28px;
        }
        .table-card h3 {
            padding: 18px 20px;
            color: #2c3e50;
            font-size: 16px;
            border-bottom: 1px solid #eee;
        }
        table { width: 100%; border-collapse: collapse; }
        th {
            background: #2c3e50;
            color: #fff;
            padding: 11px 14px;
            text-align: left;
            font-size: 13px;
        }
        td {
            padding: 10px 14px;
            font-size: 13px;
            border-bottom: 1px solid #f0f2f5;
            color: #444;
        }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #fafbfc; }
        .badge {
            display: inline-block;
            padding: 3px 10px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: bold;
        }
        .badge-available { background: #d5f5e3; color: #1e8449; }
        .badge-sold      { background: #fde8e8; color: #c0392b; }
        .empty-msg {
            padding: 30px;
            text-align: center;
            color: #aaa;
            font-size: 14px;
        }
        .detail-card {
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            padding: 28px;
            margin-bottom: 28px;
        }
        .detail-card h3 {
            color: #2c3e50;
            margin-bottom: 18px;
            font-size: 18px;
            border-bottom: 2px solid #f0f2f5;
            padding-bottom: 10px;
        }
        .detail-row {
            display: flex;
            padding: 10px 0;
            border-bottom: 1px solid #f7f7f7;
            font-size: 14px;
        }
        .detail-label {
            width: 180px;
            font-weight: bold;
            color: #555;
            flex-shrink: 0;
        }
        .detail-value { color: #333; }
    </style>
</head>
<body>

<%
    User user = (User) session.getAttribute("loginUser");
    String role = (user != null) ? user.getRole() : "";
    String action = request.getParameter("action");
    if (action == null) action = "";
%>

<!-- Navbar -->
<div class="navbar">
    <h1>&#128664; Used Car Marketplace</h1>
    <div class="nav-links">
        <a href="/usercarmarketplace/back">&#127968; Home</a>
        <% if("BUYER".equalsIgnoreCase(role)) { %>
            <a href="/usercarmarketplace/buyer/cars">Browse Cars</a>
            <a href="/usercarmarketplace/buyer/purchases">My Purchases</a>
        <% } %>
        <% if("SELLER".equalsIgnoreCase(role)) { %>
            <a href="/usercarmarketplace/seller/cars">Browse Market</a>
            <a href="/usercarmarketplace/seller/cars/sold">Sold Cars</a>
            <a href="/usercarmarketplace/dashboard?action=addCar">Add Car</a>
        <% } %>
        <a href="/usercarmarketplace/logout" class="logout">Logout</a>
    </div>
</div>

<div class="content">

    <!-- Alerts -->
    <% if(request.getAttribute("successMessage") != null) { %>
        <div class="alert alert-success">&#10004; ${successMessage}</div>
    <% } %>
    <% if(request.getAttribute("errorMessage") != null) { %>
        <div class="alert alert-error">&#10006; ${errorMessage}</div>
    <% } %>

    <!-- ADD CAR FORM (Seller) -->
    <% if("addCar".equals(action) && "SELLER".equalsIgnoreCase(role)) { %>
    <div class="form-card">
        <h3>&#10133; Add New Car</h3>
        <form action="/usercarmarketplace/seller/cars/add" method="post">
            <div class="form-grid">
                <div class="form-group">
                    <label>Brand / Make *</label>
                    <input type="text" name="brand" placeholder="e.g. Toyota" required />
                </div>
                <div class="form-group">
                    <label>Model *</label>
                    <input type="text" name="model" placeholder="e.g. Innova" required />
                </div>
                <div class="form-group">
                    <label>Year *</label>
                    <input type="number" name="year" placeholder="e.g. 2019" min="1990" max="2026" required />
                </div>
                <div class="form-group">
                    <label>Color *</label>
                    <input type="text" name="color" placeholder="e.g. White" required />
                </div>
                <div class="form-group">
                    <label>Price (&#8377;) *</label>
                    <input type="number" name="price" placeholder="e.g. 750000" step="0.01" required />
                </div>
                <div class="form-group full">
                    <label>Description</label>
                    <textarea name="description" placeholder="e.g. Single owner, well maintained"></textarea>
                </div>
                <div class="form-group full">
                    <label>Ownership / Service History</label>
                    <textarea name="ownershipHistory" placeholder="e.g. 2 previous owners, last serviced Jan 2024"></textarea>
                </div>
            </div>
            <button type="submit" class="btn btn-primary">Add Car</button>
        </form>
    </div>
    <% } %>

    <!-- UPDATE CAR FORM (Seller) -->
    <% if("updateCar".equals(action) && "SELLER".equalsIgnoreCase(role)) { %>
    <div class="form-card">
        <h3>&#9999; Update Car Details</h3>
        <form action="/usercarmarketplace/seller/cars/update" method="post">
            <div class="form-grid">
                <div class="form-group full">
                    <label>Car ID *</label>
                    <input type="number" name="carId" placeholder="Enter the Car ID to update" required />
                </div>
                <div class="form-group">
                    <label>Brand / Make</label>
                    <input type="text" name="brand" placeholder="Leave blank to keep current" />
                </div>
                <div class="form-group">
                    <label>Model</label>
                    <input type="text" name="model" placeholder="Leave blank to keep current" />
                </div>
                <div class="form-group">
                    <label>Year</label>
                    <input type="number" name="year" placeholder="Leave blank to keep current" min="1990" max="2026" />
                </div>
                <div class="form-group">
                    <label>Color</label>
                    <input type="text" name="color" placeholder="Leave blank to keep current" />
                </div>
                <div class="form-group">
                    <label>Price (&#8377;)</label>
                    <input type="number" name="price" placeholder="Leave blank to keep current" step="0.01" />
                </div>
                <div class="form-group full">
                    <label>Description</label>
                    <textarea name="description" placeholder="Leave blank to keep current"></textarea>
                </div>
                <div class="form-group full">
                    <label>Ownership / Service History</label>
                    <textarea name="ownershipHistory" placeholder="Leave blank to keep current"></textarea>
                </div>
            </div>
            <button type="submit" class="btn btn-warning">Update Car</button>
        </form>
    </div>
    <% } %>

    <!-- MARK AS SOLD FORM (Seller) -->
    <% if("markSold".equals(action) && "SELLER".equalsIgnoreCase(role)) { %>
    <div class="form-card">
        <h3>&#128176; Mark Car as Sold</h3>
        <form action="/usercarmarketplace/seller/cars/markSold" method="post">
            <div class="form-group" style="max-width:300px;">
                <label>Car ID *</label>
                <input type="number" name="carId" placeholder="Enter Car ID to mark as sold" required />
            </div>
            <button type="submit" class="btn btn-danger">Mark as Sold</button>
        </form>
    </div>
    <% } %>

    <!-- PURCHASE FORM (Buyer) -->
    <% if("buy".equals(action) && "BUYER".equalsIgnoreCase(role)) { %>
    <div class="form-card">
        <h3>&#128176; Purchase a Car</h3>
        <form action="/usercarmarketplace/buyer/purchase" method="post">
            <div class="form-group" style="max-width:300px;">
                <label>Car ID *</label>
                <input type="number" name="carId" placeholder="Enter Car ID to purchase" required />
            </div>
            <button type="submit" class="btn btn-primary">Confirm Purchase</button>
        </form>
    </div>
    <% } %>

    <!-- SINGLE CAR DETAILS -->
    <%
        Car singleCar = (Car) request.getAttribute("car");
        if(singleCar != null) {
    %>
    <div class="detail-card">
        <h3>&#128664; Car Details — #<%= singleCar.getId() %></h3>
        <div class="detail-row">
            <span class="detail-label">Brand / Make</span>
            <span class="detail-value"><%= singleCar.getBrand() %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Model</span>
            <span class="detail-value"><%= singleCar.getModel() %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Year</span>
            <span class="detail-value"><%= singleCar.getYear() %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Color</span>
            <span class="detail-value"><%= singleCar.getColor() %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Price</span>
            <span class="detail-value">&#8377; <%= singleCar.getPrice() %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Description</span>
            <span class="detail-value"><%= singleCar.getDescription() != null ? singleCar.getDescription() : "-" %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Ownership History</span>
            <span class="detail-value"><%= singleCar.getOwnershipHistory() != null ? singleCar.getOwnershipHistory() : "-" %></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Status</span>
            <span class="detail-value">
                <% if(singleCar.getStatus() == 0) { %>
                    <span class="badge badge-available">Available</span>
                <% } else { %>
                    <span class="badge badge-sold">Sold</span>
                <% } %>
            </span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Listed On</span>
            <span class="detail-value"><%= singleCar.getCreated() %></span>
        </div>
        <% if("BUYER".equalsIgnoreCase(role) && singleCar.getStatus() == 0) { %>
            <form action="/usercarmarketplace/buyer/purchase" method="post" style="margin-top:16px;">
                <input type="hidden" name="carId" value="<%= singleCar.getId() %>" />
                <button type="submit" class="btn btn-primary">&#128176; Buy This Car</button>
            </form>
        <% } %>
    </div>
    <% } %>

    <!-- CAR LIST TABLE -->
    <%
        List<Car> carList = (List<Car>) request.getAttribute("carList");
        if(carList != null) {
    %>
    <div class="table-card">
        <h3>&#128664; Car Listings</h3>
        <% if(carList.isEmpty()) { %>
            <div class="empty-msg">No cars found.</div>
        <% } else { %>
        <table>
            <tr>
                <th>ID</th>
                <th>Brand</th>
                <th>Model</th>
                <th>Year</th>
                <th>Color</th>
                <th>Price (&#8377;)</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
            <% for(Car car : carList) { %>
            <tr>
                <td><%= car.getId() %></td>
                <td><%= car.getBrand() %></td>
                <td><%= car.getModel() %></td>
                <td><%= car.getYear() %></td>
                <td><%= car.getColor() %></td>
                <td><%= car.getPrice() %></td>
                <td>
                    <% if(car.getStatus() == 0) { %>
                        <span class="badge badge-available">Available</span>
                    <% } else { %>
                        <span class="badge badge-sold">Sold</span>
                    <% } %>
                </td>
                <td>
                    <% if("BUYER".equalsIgnoreCase(role)) { %>
                        <a href="/usercarmarketplace/buyer/cars/details?carId=<%= car.getId() %>">View</a>
                    <% } else if("SELLER".equalsIgnoreCase(role)) { %>
                        <a href="/usercarmarketplace/cars/details?carId=<%= car.getId() %>">View</a> |
                        <a href="/usercarmarketplace/dashboard?action=updateCar">Edit</a> |
                        <a href="/usercarmarketplace/dashboard?action=markSold">Mark Sold</a>
                    <% } %>
                </td>
            </tr>
            <% } %>
        </table>
        <% } %>
    </div>
    <% } %>

    <!-- PURCHASE HISTORY TABLE -->
    <%
        List<Purchase> purchaseList = (List<Purchase>) request.getAttribute("purchaseList");
        if(purchaseList != null) {
    %>
    <div class="table-card">
        <h3>&#128203; My Purchase History</h3>
        <% if(purchaseList.isEmpty()) { %>
            <div class="empty-msg">You have not made any purchases yet.</div>
        <% } else { %>
        <table>
            <tr>
                <th>Purchase ID</th>
                <th>Car ID</th>
                <th>Purchase Date</th>
            </tr>
            <% for(Purchase p : purchaseList) { %>
            <tr>
                <td><%= p.getId() %></td>
                <td><a href="/usercarmarketplace/buyer/cars/details?carId=<%= p.getCarId() %>"><%= p.getCarId() %></a></td>
                <td><%= p.getPurchaseDate() %></td>
            </tr>
            <% } %>
        </table>
        <% } %>
    </div>
    <% } %>

</div>
</body>
</html>