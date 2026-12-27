<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="w3-container w3-padding-24">
    <div class="w3-card-4 w3-white" style="max-width:500px; margin:auto">
        <header class="w3-container w3-teal">
            <h2>Identifica't</h2>
        </header>

        <form id="loginForm" action="Login" method="POST" class="w3-container w3-padding-16">
            <p>
                <label class="w3-text-grey" for="username">Username</label> 
                <input type="text" class="w3-input w3-border" 
                    id="name" name="username" required minlength="5" maxlength="20" 
                    value="${user.username}"
                    title="L'usuari ha de tenir entre 5 i 20 caràcters." />
            </p>
            <p>
                <label class="w3-text-grey" for="password">Contrasenya</label> 
                <input type="password" class="w3-input w3-border" 
                    id="password" name="password" required
                    pattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*]).{8,}$"
                    title="Mínim 8 caràcters, amb majúscula, número i símbol." />
            </p>

            <button type="submit" class="w3-button w3-block w3-teal w3-section">Entrar</button>
        </form>
    </div>
</div>

<script>
    // REQUERIMIENTO LAB 3: Captura de errores del servidor para validación AJAX
    App.Errors = {
      <c:forEach var="error" items="${errors}">
        "${error.key}": "${error.value}",
      </c:forEach>
    };
    // Inicializa la lógica visual de errores (bordes rojos, mensajes, etc.)
    App.initLoginValidation(App.Errors);    
</script>