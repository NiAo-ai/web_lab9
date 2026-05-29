<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%--<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>--%>
<%--<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>--%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>分类列表</title>
</head>
<body>

<div class="row"><!--下方左右布局控制-->
    <div class="col-md-3">
        <ul class="nav nav-list" id="list">
            <li class="nav-header">书籍类别</li>
            <c:forEach items="${category}" var="category">
                <li>
                    <a href="#">${category.name}</a>
                </li>
            </c:forEach>
        </ul>
    </div>
</div>

</body>
</html>