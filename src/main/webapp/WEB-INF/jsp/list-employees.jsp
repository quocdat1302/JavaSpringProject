<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Danh sách nhân viên JSTL</title>
    <style>
        .high-salary { color: red; font-weight: bold; }
        table { border-collapse: collapse; width: 80%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
    <h2>Danh sách nhân viên dùng JSTL</h2>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Họ Tên</th>
                <th>Lương</th>
                <th>Xếp loại</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="emp" items="${employees}">
                <tr class="${emp.salary > 1000 ? 'high-salary' : ''}">
                    <td>${emp.id}</td>
                    <td>${emp.name}</td>
                    <td>${emp.salary}$</td>
                    <td>
                        <c:choose>
                            <c:when test="${emp.salary >= 1500}">
                                <strong>Giỏi</strong>
                            </c:when>
                            <c:otherwise>
                                Khá
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>