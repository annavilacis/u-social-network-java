<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>

        <c:forEach var="t" items="${tweets}">
            <div id="${t.id}" class="w3-container w3-card w3-section w3-white w3-round w3-animate-opacity"><br>
                <!-- Muestra la foto de perfil del autor del tweet, o una imagen por defecto si no tiene -->
                <img src="${not empty t.upicture ? t.upicture : 'assets/default_avatar.png'}" alt="Avatar"
                    class="w3-left w3-circle w3-margin-right" style="height:60px; width:60px; object-fit: cover;">
                <span class="w3-right w3-opacity"> ${t.postDateTime} </span>
                <!-- Hacemos clicable el nombre para abrir su perfil público -->
                <h4 class="userInfo" style="cursor:pointer;" data-userid="${t.uid}"> ${t.uname} </h4><br>
                <hr class="w3-clear">
                <p> ${t.content} </p>

                <!-- Botón de Like -->
                <c:if test="${not empty user}">
                    <button type="button"
                        class="likeTweet w3-button ${t.likedByCurrentUser ? 'w3-blue' : 'w3-theme'} w3-margin-bottom w3-round"><i
                            class="fa fa-thumbs-up"></i> &nbsp;Like <span
                            class="likes-count">(${t.likesCount})</span></button>
                </c:if>
                <c:if test="${empty user}">
                    <span class="w3-tag w3-theme-l4 w3-margin-bottom w3-padding"
                        style="display: inline-block; border-radius: 4px;"><i class="fa fa-thumbs-up"></i> &nbsp;Likes
                        <span class="likes-count">(${t.likesCount})</span></span>
                </c:if>

                <!-- Botón de comentarios -->
                <button type="button" class="viewCommentsBtn w3-button w3-theme-l3 w3-margin-bottom w3-round"><i
                        class="fa fa-comments"></i> &nbsp;Comments</button>

                <!-- Botón borrar: solo visible para el autor del tweet o el Administrador -->
                <c:if test="${not empty user && (user.id == t.uid || user.role == 'administrator')}">
                    <button type="button" class="delTweet w3-button w3-red w3-margin-bottom w3-round"><i
                            class="fa fa-trash"></i> &nbsp;Delete</button>
                </c:if>

                <!-- Contenedor dinámico de comentarios -->
                <div id="comments-container-${t.id}" class="comments-section" style="display:none; margin-bottom:15px;">
                </div>
            </div>
        </c:forEach>