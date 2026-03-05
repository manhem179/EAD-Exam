<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Student</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
        }

        .wrapper {
            width: 400px;
            margin: 60px auto;
            background: #fff;
            padding: 20px 25px 30px;
            border-radius: 4px;
            box-shadow: 0 2px 6px rgba(0, 0, 0, 0.15);
        }

        h2 {
            text-align: center;
            margin-top: 0;
            margin-bottom: 20px;
            color: #4a4a4a;
        }

        .form-group {
            margin-bottom: 15px;
        }

        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }

        input[type="text"] {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 3px;
        }

        .actions {
            text-align: right;
            margin-top: 20px;
        }

        .btn {
            padding: 8px 16px;
            border-radius: 3px;
            border: none;
            cursor: pointer;
            font-weight: bold;
        }

        .btn-primary {
            background-color: #6b8e23;
            color: #fff;
        }

        .btn-secondary {
            background-color: #ccc;
            color: #333;
            margin-right: 8px;
        }
    </style>
</head>
<body>
<div class="wrapper">
    <h2>Add Student</h2>
    <form method="post" action="${pageContext.request.contextPath}/students">
        <input type="hidden" name="action" value="createStudent"/>
        <div class="form-group">
            <label for="studentCode">Student Id</label>
            <input type="text" id="studentCode" name="studentCode" required/>
        </div>
        <div class="form-group">
            <label for="fullName">Student Name</label>
            <input type="text" id="fullName" name="fullName" required/>
        </div>
        <div class="form-group">
            <label for="address">Address</label>
            <input type="text" id="address" name="address"/>
        </div>
        <div class="actions">
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/students">Cancel</a>
            <button type="submit" class="btn btn-primary">Save</button>
        </div>
    </form>
</div>
</body>
</html>

