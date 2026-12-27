<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<script type="text/javascript">
$(document).ready(function(){
    // Actualizamos la columna izquierda con el perfil al entrar
    $('#lcolumn').load('Profile');
    // Actualizamos la columna derecha con las sugerencias
    $('#rcolumn').load('NotFollowed');
});
</script>

<div class="w3-container w3-padding-32">
    <div class="w3-panel w3-pale-green w3-border-green w3-display-container w3-card">
        <span onclick="this.parentElement.style.display='none'" class="w3-button w3-display-topright">&times;</span>
        <p>Sessió iniciada correctament. Benvingut de nou, <strong>${user.name}</strong>!</p>
    </div>

    <div class="w3-container w3-card w3-white w3-round w3-margin-bottom">
        <br>
        <c:choose>
            <c:when test="${not empty user.picture}">
                <img src="ExternalResources/${user.picture}" alt="Avatar" class="w3-left w3-circle w3-margin-right" style="height:60px; width:60px; object-fit: cover;">
            </c:when>
            <c:otherwise>
                <img src="assets/default_avatar.png" alt="Avatar" class="w3-left w3-circle w3-margin-right" style="height:60px; width:60px; object-fit: cover;">
            </c:otherwise>
        </c:choose>
        <span class="w3-right w3-opacity">Ara mateix</span>
        <h4>${user.name}</h4><br>
        <hr class="w3-clear">
        <p>Què estàs pensant avui? Comparteix alguna cosa amb els teus seguidors...</p>
        <div class="w3-row-padding" style="margin:0 -16px">
            <div class="w3-full">
                <p id="tweetContent" contenteditable="true" class="w3-border w3-padding" style="outline: none; min-height: 50px; background-color: white;"></p>
            </div>
        </div>
        <button id="addTweet" type="button" class="w3-button w3-theme-d1 w3-margin-top w3-margin-bottom"><i class="fa fa-pencil"></i> &nbsp;Post</button> 
    </div>
    
    <div class="w3-container w3-card w3-white w3-round w3-padding-16">
        <p class="w3-center w3-opacity">Encara no hi ha publicacions per mostrar.</p>
    </div>
</div>