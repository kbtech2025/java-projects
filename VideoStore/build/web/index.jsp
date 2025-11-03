<%-- 
    Document   : index
    Created on : Feb 16, 2019, 9:33:13 PM
    Author     : Kevin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <jsp:include page="head.jsp"/>

    <jsp:include page="header.jsp"/>

    <jsp:include page="user-navigation.jsp"/>

    <jsp:include page="site-navigation.jsp"/>

    <section class="main_content">
        <h4>Welcome to the Video Express</h4>
        <p>The site dedicated to avid movie watchers and video gamers Who want to express their love <br>
            for games and movies. This site is created by them and for them.</p>
    </section>
    <p>Hello ${profile.user.firstName}</p>



    <jsp:include page="footer.jsp"/>

