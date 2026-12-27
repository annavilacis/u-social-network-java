<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="w3-container w3-border-top w3-padding-16" style="background-color: #f9f9f9; border-bottom-left-radius: 4px; border-bottom-right-radius: 4px;">
    <!-- Lista de comentarios -->
    <c:choose>
        <c:when test="${empty comments}">
            <p class="w3-opacity w3-small w3-center">Encara no hi ha comentaris. Sigues el primer a respondre!</p>
        </c:when>
        <c:otherwise>
            <c:forEach var="c" items="${comments}">
                <div id="${c.id}" class="w3-row w3-padding-small w3-margin-bottom w3-white w3-card-1 w3-round" style="border-left: 3px solid #009688;">
                    <div class="w3-col" style="width:50px;">
                        <img src="${not empty c.upicture ? c.upicture : 'assets/default_avatar.png'}" 
                             class="w3-circle" 
                             style="height:35px; width:35px; object-fit: cover;" 
                             alt="Avatar">
                    </div>
                    <div class="w3-rest">
                        <span class="w3-right w3-opacity w3-tiny">${c.postDateTime}</span>
                        <span class="userInfo w3-small" style="cursor:pointer; font-weight: bold;" data-userid="${c.uid}">@${c.uname}</span>
                        <p class="w3-margin-top-0 w3-margin-bottom-0" style="font-size: 0.95em;">${c.content}</p>
                        
                        <!-- Acciones del comentario -->
                        <div class="w3-padding-top-4 w3-tiny">
                            <c:if test="${not empty user}">
                                <a href="javascript:void(0)" class="likeTweet w3-text-theme w3-margin-right" style="text-decoration:none;">
                                    <i class="fa fa-thumbs-up"></i> Like <span class="likes-count">(${c.likesCount})</span>
                                </a>
                            </c:if>
                            <c:if test="${empty user}">
                                <span class="w3-text-grey w3-margin-right">
                                    <i class="fa fa-thumbs-up"></i> Likes <span class="likes-count">(${c.likesCount})</span>
                                </span>
                            </c:if>
                            
                            <c:if test="${not empty user && (user.id == c.uid || user.role == 'administrator')}">
                                <a href="javascript:void(0)" class="delComment w3-text-red" style="text-decoration:none;">
                                    <i class="fa fa-trash"></i> Delete
                                </a>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </c:otherwise>
    </c:choose>

    <!-- Formulario para añadir comentario -->
    <c:if test="${not empty user}">
        <div class="w3-row w3-section w3-padding-small">
            <div class="w3-col" style="width:45px;">
                <img src="${not empty user.picture ? user.picture : 'assets/default_avatar.png'}" 
                     class="w3-circle" 
                     style="height:32px; width:32px; object-fit: cover;" 
                     alt="Avatar">
            </div>
            <div class="w3-rest">
                <div class="w3-row">
                    <div class="w3-col m10">
                        <input type="text" id="commentText-${parentTweetId}" class="w3-input w3-border w3-round w3-small" placeholder="Escriu un comentari..." style="outline: none;" />
                    </div>
                    <div class="w3-col m2 w3-right-align">
                        <button type="button" class="postCommentBtn w3-button w3-theme w3-round w3-small w3-mobile" data-parentid="${parentTweetId}" style="width:90%">
                            <i class="fa fa-comment"></i>
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </c:if>
</div>
