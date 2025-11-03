<%-- 
    Document   : items
    Created on : Feb 17, 2019, 12:44:05 AM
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
    <div id="body">
        <div>
            <p class="movieTitle">${item.itemName}</p>
            <p class="category">${item.category}</p>
            <!-- The portrait of the Ride Along 2 Movie -->
            <img id="RideAlong2_pic" src="${item.imageURL}" alt="Item ">
            <br> <p class="description">${item.description}</p>
            <span class="fa fa-star checked"></span>
            <span class="fa fa-star checked"></span>
            <span class="fa fa-star checked"></span>
            <span class="fa fa-star checked"></span>
            <span class="fa fa-star"></span>
            <br>
            <!--<img id="stars" src="stars.jpg" alt="ratings"> -->


            <form action="profile">
                <input type="hidden" name="itemCode" value="${item.itemCode}"/>  
                <input hidden name="action" value="save"/>
                <input type="submit" class="save_it" value="Save it">
            </form>
            <form action="profile">
                <input type="hidden" name="itemCode" value="${item.itemCode}"/>  
                <input hidden name="action" value="update"/>
                <input type="submit" class="save_it" value="Rate it">
            </form>

        </div>
        <br>


    </div>
    <h3><a href="categories">Back to Catalog Page</a></h3>

    <jsp:include page="footer.jsp"/>


