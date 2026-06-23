<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="org.car.dao.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>${title} - Dashboard</title>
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
        .navbar .user-info { font-size: 14px; }
        .navbar .user-info a {
            color: #e74c3c;
            text-decoration: none;
            margin-left: 16px;
            font-weight: bold;
        }
        .navbar .user-info a:hover { text-decoration: underline; }
        .content {
            max-width: 900px;
            margin: 40px auto;
            padding: 0 20px;
        }
        .welcome-card {
            background: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
            margin-bottom: 24px;
            text-align: center;
        }
        .welcome-card h2 { color: #2c3e50; margin-bottom: 8px; }
        .welcome-card p { color: #777; font-size: 14px; }
        .role-badge {
            display: inline-block;
            padding: 4px 14px;
            border-radius: 20px;
            font-size: 13px;
            font-weight: bold;
            margin-top: 10px;
        }
        .role-BUYER  { background: #d5f5e3; color: #1e8449; }
        .role-SELLER { background: #d6eaf8; color: #1a5276; }
        .cards { display: flex; flex-wrap: wrap; gap: 16px; justify-content: center; }
        .card {
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            padding: 24px 20px;
            width: 200px;
            text-align: center;
            text-decoration: none;
            color: #333;
            transition: transform 0.2s, box-shadow 0.2s;
        }
        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 6px 16px rgba(0,0,0,0.12);
        }
        .card .icon { font-size: 36px; margin-bottom: 12px; }
        .card h3 { font-size: 15px; color: #2c3e50; }
        .card p { font-size: 12px; color: #999; margin-top: 6px; }
        .section-title {
            font-size: 16px;
            color: #555;
            margin-bottom: 16px;
            font-weight: bold;
            text-align: center;
        }
    </style>
</head>
<body>

<%
    User user = (User) session.getAttribute("loginUser");
    String role = (user != null) ? user.getRole() : "";
%>

<!-- Navbar -->
<div class="navbar">
    <h1>&#128664; Used Car Marketplace</h1>
    <div class="user-info">
        Logged in as: <strong>${loginUser}</strong>
        <a href="/usercarmarketplace/logout">Logout</a>
    </div>
</div>

<!-- Main Content -->
<div class="content">
    <div class="welcome-card">
        <h2>Welcome back, ${loginUser}!</h2>
        <p>What would you like to do today?</p>
        <span class="role-badge role-<%= role %>"><%= role %></span>
    </div>

    <!-- Buyer Actions -->
    <% if("BUYER".equalsIgnoreCase(role)) { %>
    <p class="section-title">Buyer Actions</p>
    <div class="cards">
        <a href="/usercarmarketplace/buyer/cars" class="card">
            <div class="icon">&#128269;</div>
            <h3>Browse Cars</h3>
            <p>View all available cars for sale</p>
        </a>
        <a href="/usercarmarketplace/buyer/purchases" class="card">
            <div class="icon">&#128203;</div>
            <h3>My Purchases</h3>
            <p>View your purchase history</p>
        </a>
    </div>
    <% } %>

    <!-- Seller Actions -->
    <% if("SELLER".equalsIgnoreCase(role)) { %>
    <p class="section-title">Seller Actions</p>
    <div class="cards">
        <a href="/usercarmarketplace/seller/cars" class="card">
            <div class="icon">&#128269;</div>
            <h3>Browse Market</h3>
            <p>See all available listings</p>
        </a>
        <a href="/usercarmarketplace/seller/cars/sold" class="card">
            <div class="icon">&#9989;</div>
            <h3>My Sold Cars</h3>
            <p>View cars you have sold</p>
        </a>
        <a href="/usercarmarketplace/dashboard?action=addCar" class="card">
            <div class="icon">&#10133;</div>
            <h3>Add a Car</h3>
            <p>List a new car for sale</p>
        </a>
        <a href="/usercarmarketplace/dashboard?action=updateCar" class="card">
            <div class="icon">&#9999;</div>
            <h3>Update Car</h3>
            <p>Edit an existing listing</p>
        </a>
        <a href="/usercarmarketplace/dashboard?action=markSold" class="card">
            <div class="icon">&#128176;</div>
            <h3>Mark as Sold</h3>
            <p>Close a listing as sold</p>
        </a>
    </div>
    <% } %>
</div>

</body>
</html>