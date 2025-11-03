<%-- 
    Document   : user-navigation
    Created on : Feb 17, 2019, 8:04:48 PM
    Author     : Kevin
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<nav id="userNav">
    <ul id="horizontalTab">
       
        <c:choose>
            <c:when test="${profile != null}">
                <li><a href="login?action=signout">Sign out</a></li>
            </c:when>
            <c:otherwise>
                <li><a href="login?action=signin">Sign in</a></li>
            </c:otherwise>
        </c:choose>
        
        <li><a id="myItems" href="myItems.jsp">My Items</a></li>
        <li>Cart</li>
    </ul>	
</nav> 
