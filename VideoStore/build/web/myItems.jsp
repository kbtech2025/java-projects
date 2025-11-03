<%-- 
    Document   : myItems
    Created on : Feb 17, 2019, 12:31:02 AM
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

        <table>
            <tr>
                <th>Item</th>
                <th>Category</th>
                <th>My Rating</th>
                <th>Saved</th>
            </tr>
            <c:forEach var="i" items="${profile.userItems}">
            <tr>
                
                <td>${i.item.itemName}</td>
                <td>${i.item.category}</td>
                <td>${i.rating}</td>
               <!-- <td>
                    <span class="fa fa-star checked"></span>
                    <span class="fa fa-star checked"></span>
                    <span class="fa fa-star checked"></span>
                    <span class="fa fa-star checked"></span>
                    <span class="fa fa-star"></span>
                </td> -->
               <td>${i.madeIt}</td>  
               
               
                <td>
                    <form action="profile">
                        <input type="hidden" name="itemCode" value="${i.item.itemCode}"/>
                        <input hidden name="action" value="update" />
                    <button type="submit" class="update" >Update</button>
                    </form>
                </td>
                
                <td>
                    <form action="profile">
                        <input type="hidden" name="itemCode" value="${i.item.itemCode}"/>
                        <input hidden name="action" value="delete" />
                    <button type="submit" class="delete" >Delete</button>
                    </form>
                </td>
                
            </tr>
            </c:forEach>
            
        </table>

    <jsp:include page="footer.jsp"/>
	