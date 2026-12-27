<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="w3-bar">
	<a class="w3-bar-item w3-button" href="index.html"> <i class="fa fa-home" aria-hidden="true"></i> </a>
	<a class="menu w3-bar-item w3-button w3-hide-small" href="Timeline"> Timeline </a>
	<a class="menu w3-bar-item w3-button w3-hide-small" href="Followed"> Buddies </a>
	<c:if test="${user.role == 'administrator'}">
		<a class="menu w3-bar-item w3-button w3-hide-small w3-text-red" href="Admin"> <b>Admin Panel</b> </a>
	</c:if>
	<a class="menu w3-bar-item w3-button w3-hide-small w3-right" href="Logout"> <i class="fa fa-sign-out"></i> </a>
	<a href="javascript:void(0)" class="w3-bar-item w3-button w3-right w3-hide-large w3-hide-medium" onclick="App.stack()">&#9776;</a>
</div>

<div id="stack" class="w3-bar-block w3-hide w3-hide-large w3-hide-medium">
	<a class="menu w3-bar-item w3-button" href="Timeline"> Timeline </a>
	<a class="menu w3-bar-item w3-button" href="Followed"> Buddies </a>
	<a class="menu w3-bar-item w3-button" href="Profile"> Profile </a>
	<a class="menu w3-bar-item w3-button" href="NotFollowed"> Discover </a>
	<c:if test="${user.role == 'administrator'}">
		<a class="menu w3-bar-item w3-button w3-text-red" href="Admin"> <b>Admin Panel</b> </a>
	</c:if>
	<a class="menu w3-bar-item w3-button" href="Logout"> Logout </a>
</div>
