<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../layout/header.jsp" %>
<h2>Video List</h2>
<ul>
    <c:forEach items="${videos}" var="video">
        <li><a href="/videos/detail/${video.id}">${video.title}</a></li>
    </c:forEach>
</ul>
<%@ include file="../layout/footer.jsp" %>
