<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Score</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
        }

        .wrapper {
            width: 420px;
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

        input[type="number"], select {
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
    <h2>Add Score</h2>
    <form method="post" action="${pageContext.request.contextPath}/students">
        <input type="hidden" name="action" value="createScore"/>
        <div class="form-group">
            <label for="studentId">Student</label>
            <select id="studentId" name="studentId" required>
                <option value="">-- Select Student --</option>
                <c:forEach var="s" items="${students}">
                    <option value="${s.studentId}">${s.studentCode} - ${s.fullName}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label for="subjectId">Subject</label>
            <select id="subjectId" name="subjectId" required>
                <option value="">-- Select Subject --</option>
                <c:forEach var="sub" items="${subjects}">
                    <option value="${sub.subjectId}">${sub.subjectCode} - ${sub.subjectName}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label for="score1">Score 1</label>
            <input type="number" step="0.1" min="0" max="10" id="score1" name="score1" required/>
        </div>
        <div class="form-group">
            <label for="score2">Score 2</label>
            <input type="number" step="0.1" min="0" max="10" id="score2" name="score2" required/>
        </div>
        <div class="actions">
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/students">Cancel</a>
            <button type="submit" class="btn btn-primary">Save</button>
        </div>
    </form>
</div>
</body>
</html>

