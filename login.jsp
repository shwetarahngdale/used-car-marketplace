<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Used Car Marketplace - Login</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: Arial, sans-serif;
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .container {
            background: #fff;
            padding: 40px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            width: 380px;
        }
        h2 {
            text-align: center;
            margin-bottom: 8px;
            color: #333;
        }
        .subtitle {
            text-align: center;
            color: #888;
            font-size: 13px;
            margin-bottom: 24px;
        }
        .form-group {
            margin-bottom: 16px;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-size: 14px;
            color: #555;
            font-weight: bold;
        }
        input[type="text"], input[type="password"], select {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 14px;
        }
        input:focus, select:focus {
            outline: none;
            border-color: #4a90e2;
        }
        .btn {
            width: 100%;
            padding: 11px;
            background: #4a90e2;
            color: #fff;
            border: none;
            border-radius: 5px;
            font-size: 15px;
            cursor: pointer;
            margin-top: 8px;
        }
        .btn:hover { background: #357abd; }
        .btn-register {
            background: #fff;
            color: #4a90e2;
            border: 1px solid #4a90e2;
            margin-top: 10px;
        }
        .btn-register:hover { background: #f0f6ff; }
        .error {
            background: #ffe0e0;
            color: #c0392b;
            padding: 10px 12px;
            border-radius: 5px;
            font-size: 13px;
            margin-bottom: 16px;
            border-left: 4px solid #c0392b;
        }
        .success {
            background: #e0f7e9;
            color: #27ae60;
            padding: 10px 12px;
            border-radius: 5px;
            font-size: 13px;
            margin-bottom: 16px;
            border-left: 4px solid #27ae60;
        }
        .divider {
            text-align: center;
            margin: 16px 0;
            color: #aaa;
            font-size: 13px;
        }
        .tab-switch {
            display: flex;
            margin-bottom: 24px;
            border-bottom: 2px solid #eee;
        }
        .tab {
            flex: 1;
            text-align: center;
            padding: 10px;
            cursor: pointer;
            font-size: 14px;
            color: #888;
            font-weight: bold;
        }
        .tab.active {
            color: #4a90e2;
            border-bottom: 2px solid #4a90e2;
            margin-bottom: -2px;
        }
        .tab-content { display: none; }
        .tab-content.active { display: block; }
    </style>
</head>
<body>
<div class="container">
    <h2>&#128664; Used Car Marketplace</h2>
    <p class="subtitle">Buy and sell used cars with ease</p>

    <% if(request.getAttribute("errorMessage") != null) { %>
        <div class="error">${errorMessage}</div>
    <% } %>
    <% if(request.getAttribute("successMessage") != null) { %>
        <div class="success">${successMessage}</div>
    <% } %>

    <!-- Tab Switcher -->
    <div class="tab-switch">
        <div class="tab active" onclick="switchTab('login')">Login</div>
        <div class="tab" onclick="switchTab('register')">Register</div>
    </div>

    <!-- Login Form -->
    <div id="loginTab" class="tab-content active">
<form action="/usercarmarketplace/login" method="post">
            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" placeholder="Enter username" required />
            </div>
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Enter password" required />
            </div>
            <button type="submit" class="btn">Login</button>
        </form>
    </div>

    <!-- Register Form -->
    <div id="registerTab" class="tab-content">
<form action="/usercarmarketplace/register" method="post">
            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" placeholder="Choose a username" required />
            </div>
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Choose a password" required />
            </div>
            <div class="form-group">
                <label>Register As</label>
                <select name="role" required>
                    <option value="">-- Select Role --</option>
                    <option value="BUYER">Buyer</option>
                    <option value="SELLER">Seller</option>
                </select>
            </div>
            <button type="submit" class="btn">Register</button>
        </form>
    </div>
</div>

<script>
    function switchTab(tab) {
        document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
        document.querySelectorAll('.tab-content').forEach(t => t.classList.remove('active'));
        if (tab === 'login') {
            document.querySelectorAll('.tab')[0].classList.add('active');
            document.getElementById('loginTab').classList.add('active');
        } else {
            document.querySelectorAll('.tab')[1].classList.add('active');
            document.getElementById('registerTab').classList.add('active');
        }
    }

    // Auto-switch to register tab if registration error/success
    <% if(request.getAttribute("successMessage") != null) { %>
        switchTab('login');
    <% } %>
</script>
</body>
</html>