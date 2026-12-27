<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="w3-container">
    <!-- Ficha del Perfil -->
    <div id="${targetUser.id}" class="public-profile-card w3-container w3-card w3-round w3-white w3-section w3-padding-24">
        <h2 class="w3-center w3-text-theme">Perfil Públic</h2>
        
        <div class="w3-center">
            <p>
                <img src="${not empty targetUser.picture ? targetUser.picture : 'assets/default_avatar.png'}" 
                     class="w3-circle w3-border" 
                     style="height:150px; width:150px; object-fit: cover;" 
                     alt="Avatar de ${targetUser.username}">
            </p>
            <h3 class="w3-opacity">@${targetUser.username}</h3>
            <h4>${targetUser.name}</h4>
        </div>
        
        <hr>

        <div class="w3-left-align w3-padding">
            <c:if test="${not empty targetUser.gender}">
                <p><i class="fa fa-intersex fa-fw w3-margin-right w3-text-theme"></i> <b>Gènere:</b> 
                    <c:choose>
                        <c:when test="${targetUser.gender == 'male'}">Home</c:when>
                        <c:when test="${targetUser.gender == 'female'}">Dona</c:when>
                        <c:otherwise>${targetUser.gender}</c:otherwise>
                    </c:choose>
                </p>
            </c:if>
            
            <!-- Datos privados solo visibles si el usuario es administrador -->
            <c:if test="${not empty user && user.role == 'administrator'}">
                <div class="w3-panel w3-light-grey w3-padding w3-round">
                    <p class="w3-text-red"><b>[Dades Privades - Visibles per a Admin]</b></p>
                    <p><i class="fa fa-envelope fa-fw w3-margin-right w3-text-theme"></i> <b>Email:</b> ${targetUser.email}</p>
                    <p><i class="fa fa-phone fa-fw w3-margin-right w3-text-theme"></i> <b>Telèfon:</b> ${targetUser.phone}</p>
                    <p><i class="fa fa-shield fa-fw w3-margin-right w3-text-theme"></i> <b>Rol:</b> ${targetUser.role}</p>
                </div>
            </c:if>
        </div>

        <c:if test="${not empty user && user.id != targetUser.id}">
            <div class="w3-center w3-padding-16">
                <c:choose>
                    <c:when test="${isFollowing}">
                        <button type="button" class="unfollowUser w3-button w3-red w3-round"><i class="fa fa-user-times"></i> &nbsp;Unfollow</button>
                    </c:when>
                    <c:otherwise>
                        <button type="button" class="followUser w3-button w3-green w3-round"><i class="fa fa-user-plus"></i> &nbsp;Follow</button>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>
    </div>

    <!-- Lista de Publicaciones del Usuario -->
    <h3 class="w3-text-theme w3-margin-top">Publicacions</h3>
    <div id="iterator">
        <c:choose>
            <c:when test="${empty tweets}">
                <div class="w3-container w3-card w3-white w3-round w3-padding-16 w3-center">
                    <p class="w3-opacity">Aquest usuari encara no ha publicat res.</p>
                </div>
            </c:when>
            <c:otherwise>
                <jsp:include page="Tweets.jsp" />
            </c:otherwise>
        </c:choose>
    </div>
</div>
