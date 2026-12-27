<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="w3-container">
    <div class="w3-card-4 w3-white">
        <div class="w3-container w3-teal">
            <h2>Registra't</h2>
        </div>

        <form id="registerForm" action="Register" method="POST" enctype="multipart/form-data" class="w3-container w3-padding-24" novalidate>
            
            <p>
                <label class="w3-text-grey" for="name">Nom</label>
                <input class="w3-input w3-border" type="text" id="name" name="name" required minlength="2" maxlength="50"
                    pattern="^[A-Za-zÀ-ÿ .'-]{2,50}$" value="${user.name}"
                    title="El nom ha de tenir entre 2 i 50 caràcters." />
            </p>

            <p>
                <label class="w3-text-grey" for="username">Username</label>
                <input class="w3-input w3-border" type="text" id="username" name="username" required minlength="5" maxlength="20"
                    pattern="^[A-Za-z0-9_]{5,20}$" value="${user.username}"
                    title="Entre 5 i 20 caràcters. Només lletres, números i guió baix." />
            </p>

            <p>
                <label class="w3-text-grey" for="email">Correu electrònic <span class="optional">(opcional)</span></label>
                <input class="w3-input w3-border" type="email" id="email" name="email" maxlength="100"
                    value="${user.email}" title="Introdueix un correu electrònic vàlid." />
            </p>

            <p>
                <label class="w3-text-grey" for="phone">Telèfon <span class="optional">(opcional)</span></label>
                <input class="w3-input w3-border" type="text" id="phone" name="phone" maxlength="20"
                    pattern="^\+?[0-9]{9,15}$" value="${user.phone}"
                    title="Entre 9 i 15 dígits. Pot començar per +." />
            </p>

            <p>
                <label class="w3-text-grey" for="password">Contrasenya</label>
                <input class="w3-input w3-border" type="password" id="password" name="password" required minlength="8" maxlength="20"
                    pattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*]).{8,20}$" />
            </p>

            <p>
                <label class="w3-text-grey" for="confirmPassword">Repetir contrasenya</label>
                <input class="w3-input w3-border" type="password" id="confirmPassword" name="confirmPassword" required minlength="8" maxlength="20"
                    title="Les contrasenyes han de coincidir." />
            </p>

            <p>
                <label class="w3-text-grey" for="gender">Gènere <span class="optional">(opcional)</span></label>
                <select class="w3-select w3-border" id="gender" name="gender">
                    <option value="" ${empty user.gender ? 'selected' : ''}>Prefereixo no indicar-ho</option>
                    <option value="female" ${user.gender == 'female' ? 'selected' : ''}>Dona</option>
                    <option value="male" ${user.gender == 'male' ? 'selected' : ''}>Home</option>
                    <option value="non_binary" ${user.gender == 'non_binary' ? 'selected' : ''}>No binari</option>
                    <option value="other" ${user.gender == 'other' ? 'selected' : ''}>Altres</option>
                </select>
            </p>

            <p>
                <label class="w3-text-grey" for="picture">Foto de Perfil</label>
                <input class="w3-input w3-border" type="file" id="picture" name="picture" accept="image/*" />
            </p>

            <button type="submit" class="w3-button w3-teal w3-block w3-section w3-padding">Enviar registre</button>
        </form>
    </div>
</div>

<script>
    App.Errors = {
          <c:forEach var="error" items="${errors}">
            "${error.key}": "${error.value}",
          </c:forEach>
    };
    // Esta función debe existir en tu RegisterValidation.js o App.js
    App.initRegisterValidation(App.Errors); 
</script>