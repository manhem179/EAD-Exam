<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Information System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            background-color: #f5f5f5;
        }

        .header {
            background-color: #5b6b4b;
            color: #fff;
            padding: 20px;
            text-align: center;
            font-size: 24px;
            font-weight: bold;
        }

        .sub-header {
            text-align: center;
            padding: 15px;
            font-size: 20px;
            font-weight: bold;
            color: #4a4a4a;
        }

        .container {
            width: 90%;
            margin: 0 auto 40px;
        }

        .actions {
            margin-bottom: 15px;
        }

        .btn {
            display: inline-block;
            padding: 8px 16px;
            margin-right: 8px;
            border-radius: 3px;
            border: none;
            background-color: #6b8e23;
            color: #fff;
            text-decoration: none;
            font-weight: bold;
            cursor: pointer;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #fff;
        }

        th, td {
            padding: 8px 10px;
            border-bottom: 1px solid #e0e0e0;
            text-align: left;
        }

        th {
            background-color: #e2e6d9;
            font-weight: bold;
        }

        tr:nth-child(even) td {
            background-color: #fafafa;
        }
    </style>
</head>
<body>
<div class="header">
    Student Information System
</div>
<div class="sub-header">
    Student Information
</div>
<div class="container">
    <div class="actions">
        <a class="btn" href="${pageContext.request.contextPath}/students?action=showStudentForm">+ Student</a>
        <a class="btn" href="${pageContext.request.contextPath}/students?action=showScoreForm">+ Score</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>Id</th>
            <th>Student Id</th>
            <th>Student Name</th>
            <th>Subject Name</th>
            <th>Score 1</th>
            <th>Score 2</th>
            <th>Credit</th>
            <th>Grade</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${scores}" varStatus="status">
            <tr>
                <td>${status.index + 1}</td>
                <td>${item.studentCode}</td>
                <td>${item.fullName}</td>
                <td>${item.subjectName}</td>
                <td>${item.score1}</td>
                <td>${item.score2}</td>
                <td>${item.credit}</td>
                <td>${item.grade}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>

