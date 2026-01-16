<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
    <h2>Kết quả đăng ký</h2>
    <p>Tên: ${empData.name}</p>
    <p>Giới tính: ${empData.gender}</p>
    <p>Phòng: ${empData.department}</p>
    <p>Kỹ năng:
        <c:forEach var="s" items="${empData.skills}">
            ${s}
        </c:forEach>
    </p>
    <a href="/baitap5/add">Tiếp tục thêm</a>
</body>
</html>