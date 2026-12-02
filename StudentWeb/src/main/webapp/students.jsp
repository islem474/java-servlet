
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student List</title>
</head>
<body>

    <h1>Student list</h1>

    <!-- Expression Language and JSTL if -->
    <c:if test="${not empty param.name}">
        <p>Welcome <c:out value="${param.name}" /></p>
    </c:if>

    <c:if test="${empty param.name}">
        <p>Please enter your name in the URL.</p>
    </c:if>

    <hr>

    <!-- JSTL forEach -->
    <h2>JSTL forEach example</h2>

    <c:forEach var="i" begin="1" end="5">
        <p>Number: <c:out value="${i}" /></p>
    </c:forEach>

    <hr>

    <!-- JSTL set -->
    <h2>JSTL set example</h2>

    <c:set var="message" value="Welcome to StudentWeb!" />

    <p><c:out value="${message}" /></p>

</body>
</html>
