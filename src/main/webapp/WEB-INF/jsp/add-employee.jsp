<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Thêm Nhân Viên</title>
</head>
<body>
    <h2>Đăng ký nhân viên</h2>
    <form:form action="/baitap5/save" method="post" modelAttribute="employee">
        Họ tên: <form:input path="name" /><br><br>

        Giới tính:
        <form:radiobutton path="gender" value="Nam" label="Nam" />
        <form:radiobutton path="gender" value="Nữ" label="Nữ" /><br><br>

        Phòng ban:
        <form:select path="department">
            <form:option value="" label="-- Chọn phòng ban --" />
            <form:options items="${deptMap}" />
        </form:select><br><br>

        Kỹ năng:
        <form:checkbox path="skills" value="Java" label="Java" />
        <form:checkbox path="skills" value="C#" label="C#" />
        <form:checkbox path="skills" value="Python" label="Python" /><br><br>

        <button type="submit">Lưu</button>
    </form:form>
</body>
</html>