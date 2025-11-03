<%-- 
    Document   : categories
    Created on : Feb 17, 2019, 12:12:14 AM
    Author     : Kevin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <jsp:include page="head.jsp"/>


    <jsp:include page="header.jsp"/>


    <jsp:include page="user-navigation.jsp"/>


    <jsp:include page="site-navigation.jsp"/>	

    <div class="main_content">
        <p>Movies</p>
        <ul>
            <c:forEach items="${itemList}" var="i" >
                <c:if test="${i.category eq 'movie'}">
                    <li><a href="categories?itemCode=${i.itemCode}">${i.itemName}</a></li>
                </c:if>
            </c:forEach>

        </ul>


        <p>Video Games</p>
        <ul>
            <c:forEach items="${itemList}" var="i">
                <c:if test="${i.category eq 'video game'}">
                    <li><a href="categories?itemCode=${i.itemCode}">${i.itemName}</a></li>
                </c:if>
            </c:forEach>
        </ul>
    </div>

    <jsp:include page="footer.jsp"/>

