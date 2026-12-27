<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>

		<script type="text/javascript">
			$(document).ready(function () {
				$('#rcolumn').load('NotFollowed');
				$('#lcolumn').load('Profile');

				// Si el usuario está autenticado, cargamos por defecto su personalized timeline
				var defaultFilter = "${not empty user ? 'personalized' : 'global'}";
				$('#iterator').load('Tweets?filter=' + defaultFilter);

				// Usamos Event Delegation o bind simple de clics (como ya es SPA, controlamos que no se dupliquen)
				$(document).off("click", "#btnPersonalized").on("click", "#btnPersonalized", function () {
					$("#btnPersonalized").addClass("w3-theme").removeClass("w3-white");
					$("#btnGlobal").addClass("w3-white").removeClass("w3-theme");
					$('#iterator').load('Tweets?filter=personalized');
				});

				$(document).off("click", "#btnGlobal").on("click", "#btnGlobal", function () {
					$("#btnGlobal").addClass("w3-theme").removeClass("w3-white");
					$("#btnPersonalized").addClass("w3-white").removeClass("w3-theme");
					$('#iterator').load('Tweets?filter=global');
				});
			});
		</script>

		<c:if test="${not empty user}">
			<!-- Selección de Timeline -->
			<div class="w3-bar w3-white w3-card w3-round w3-section">
				<button id="btnPersonalized" class="w3-bar-item w3-button w3-theme w3-mobile" style="width:50%">Timeline
					Personalitzat</button>
				<button id="btnGlobal" class="w3-bar-item w3-button w3-white w3-mobile" style="width:50%">Timeline
					Global</button>
			</div>

			<!-- Escribir nuevo Tweet -->
			<div class="w3-container w3-card w3-round w3-white w3-section">
				<h6 class="w3-opacity"> ${user.name}, què estàs pensant? </h6>
				<p id="tweetContent" contenteditable="true" class="w3-border w3-padding"
					style="outline: none; min-height: 50px;"> </p>
				<button id="addTweet" type="button" class="w3-button w3-theme w3-section"><i class="fa fa-pencil"></i>
					&nbsp;Post</button>
			</div>
		</c:if>

		<c:if test="${empty user}">
			<div class="w3-container w3-card w3-round w3-white w3-section w3-padding-16">
				<h4 class="w3-text-theme">Benvingut a U!</h4>
				<p>Inicia sessió o registra't per començar a publicar i seguir a altres usuaris.</p>
			</div>
		</c:if>

		<div id="iterator">
			<!-- Tweets will be loaded here -->
		</div>