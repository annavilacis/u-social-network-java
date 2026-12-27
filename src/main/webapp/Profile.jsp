<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<c:choose>
    <c:when test="${not empty user}">
        <div id="user-${user.id}" class="w3-container w3-card w3-round w3-white w3-section w3-padding-24">
            <h2 class="w3-center w3-text-theme">El meu Perfil</h2>
            
            <div class="w3-center">
                <p>
                    <c:choose>
                        <c:when test="${not empty user.picture}">
                            <img src="ExternalResources/${user.picture}" 
                                 class="w3-circle w3-border" 
                                 style="height:150px; width:150px; object-fit: cover;" 
                                 alt="Avatar de ${user.username}">
                        </c:when>
                        <c:otherwise>
                            <img src="assets/default_avatar.png" 
                                 class="w3-circle w3-border" 
                                 style="height:150px; width:150px; object-fit: cover;" 
                                 alt="Avatar de ${user.username}">
                        </c:otherwise>
                    </c:choose>
                </p>
                <h3 class="w3-opacity">@${user.username}</h3>
            </div>
            
            <hr>

            <div class="w3-left-align w3-padding">
                <p><i class="fa fa-user fa-fw w3-margin-right w3-text-theme"></i> <b>Nom:</b> ${user.name}</p>
                
                <c:if test="${not empty user.email}">
                    <p><i class="fa fa-envelope fa-fw w3-margin-right w3-text-theme"></i> <b>Email:</b> ${user.email}</p>
                </c:if>

                <c:if test="${not empty user.phone}">
                    <p><i class="fa fa-phone fa-fw w3-margin-right w3-text-theme"></i> <b>Telèfon:</b> ${user.phone}</p>
                </c:if>

                <c:if test="${not empty user.gender}">
                    <p><i class="fa fa-intersex fa-fw w3-margin-right w3-text-theme"></i> <b>Gènere:</b> 
                        <c:choose>
                            <c:when test="${user.gender == 'male'}">Home</c:when>
                            <c:when test="${user.gender == 'female'}">Dona</c:when>
                            <c:otherwise>${user.gender}</c:otherwise>
                        </c:choose>
                    </p>
                </c:if>
            </div>

            <div class="w3-center w3-padding-16">
                <button href="EditProfile" class="w3-button w3-theme w3-round menu w3-margin-bottom" style="width: 80%;">
                    <i class="fa fa-pencil"></i> Editar Perfil
                </button>
                <button href="Logout" class="w3-button w3-theme-d1 w3-round menu" style="width: 80%;">
                    <i class="fa fa-sign-out"></i> Tancar Sessió
                </button>
            </div>
        </div>
    </c:when>
    <c:otherwise>
    </c:otherwise>
</c:choose>