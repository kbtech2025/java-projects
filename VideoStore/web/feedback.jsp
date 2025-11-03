<%-- 
    Document   : feedback
    Created on : Feb 20, 2019, 12:16:11 PM
    Author     : Kevin
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<jsp:include page="head.jsp"/>


<jsp:include page="header.jsp"/>


<jsp:include page="user-navigation.jsp"/>


<jsp:include page="site-navigation.jsp"/>	

<div id="body">
    <h3>Give your feedback for </h3>

    <p>${item.itemName}</p>

    <img id="RideAlong2_pic" src="${item.imageURL}" alt="Item image">


    <p>${item.description}</p>

    <br>
    <p>Rating</p>
    <form action="profile" method="POST">
        <select name="rating">
            <option value="0" ${profile.getRatingByItemCode(item.itemCode) == 0 ? 'selected' : ''}>None</option>
            <option value="1" ${profile.getRatingByItemCode(item.itemCode) == 1 ? 'selected' : ''}>1 star</option>
            <option value="2" ${profile.getRatingByItemCode(item.itemCode) == 2 ? 'selected' : ''}>2 stars</option>
            <option value="3" ${profile.getRatingByItemCode(item.itemCode) == 3 ? 'selected' : ''}>3 stars</option>
            <option value="4" ${profile.getRatingByItemCode(item.itemCode) == 4 ? 'selected' : ''}>4 stars</option>
            <option value="5" ${profile.getRatingByItemCode(item.itemCode) == 5 ? 'selected' : ''}>5 stars</option>
        </select><br><br>

        <p>viewed?</p>
        <label for="yes">Yes</label>
        <input type="radio" name="viewed" id="yes" value="true" ${profile.getViewedByItemCode(item.itemCode) == true ? 'checked="checked"' : ''}>
        &nbsp;&nbsp;
        <label for="no">No</label>
        <input type="radio" name="viewed" id="no" value="false" ${profile.getViewedByItemCode(item.itemCode) == false ? 'checked="checked"' : ''}><br>
        <!-- Add hidden fields for update Rating and corresponding itemCode   -->
        <input type="hidden" name="itemCode" value="${item.itemCode}"/>
        <input hidden name="action" value="confirm">
        <input type="submit" value="confirm">
    </form>
</div>

<jsp:include page="footer.jsp"/>
