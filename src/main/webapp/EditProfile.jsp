<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="w3-container w3-padding-24">
    <div class="w3-card-4 w3-white w3-round" style="max-width:600px; margin:auto">
        <div class="w3-container w3-teal">
            <h2>Editar Perfil</h2>
        </div>

        <form id="editProfileForm" action="EditProfile" method="POST" enctype="multipart/form-data" class="w3-container w3-padding-24" novalidate>
            <!-- ID oculto del usuario a editar -->
            <input type="hidden" name="id" value="${targetUser.id}" />

            <p>
                <label class="w3-text-grey" for="name">Nom</label>
                <input class="w3-input w3-border" type="text" id="name" name="name" required minlength="2" maxlength="50"
                    pattern="^[A-Za-zÀ-ÿ .'-]{2,50}$" value="${targetUser.name}"
                    title="El nom ha de tenir entre 2 i 50 caràcters." />
            </p>

            <p>
                <label class="w3-text-grey" for="username">Username</label>
                <input class="w3-input w3-border" type="text" id="username" name="username" required minlength="5" maxlength="20"
                    pattern="^[A-Za-z0-9_]{5,20}$" value="${targetUser.username}"
                    title="Entre 5 i 20 caràcters. Només lletres, números i guió baix." />
            </p>

            <p>
                <label class="w3-text-grey" for="email">Correu electrònic <span class="optional">(opcional)</span></label>
                <input class="w3-input w3-border" type="email" id="email" name="email" maxlength="100"
                    value="${targetUser.email}" title="Introdueix un correu electrònic vàlid." />
            </p>

            <p>
                <label class="w3-text-grey" for="phone">Telèfon <span class="optional">(opcional)</span></label>
                <input class="w3-input w3-border" type="text" id="phone" name="phone" maxlength="20"
                    pattern="^\+?[0-9]{9,15}$" value="${targetUser.phone}"
                    title="Entre 9 i 15 dígits. Pot començar per +." />
            </p>

            <p>
                <label class="w3-text-grey" for="gender">Gènere <span class="optional">(opcional)</span></label>
                <select class="w3-select w3-border" id="gender" name="gender">
                    <option value="" ${empty targetUser.gender ? 'selected' : ''}>Prefereixo no indicar-ho</option>
                    <option value="female" ${targetUser.gender == 'female' ? 'selected' : ''}>Dona</option>
                    <option value="male" ${targetUser.gender == 'male' ? 'selected' : ''}>Home</option>
                    <option value="non_binary" ${targetUser.gender == 'non_binary' ? 'selected' : ''}>No binari</option>
                    <option value="other" ${targetUser.gender == 'other' ? 'selected' : ''}>Altres</option>
                </select>
            </p>

            <!-- Solo el administrador puede cambiar los roles de los usuarios -->
            <c:if test="${user.role == 'administrator'}">
                <p>
                    <label class="w3-text-grey" for="role">Rol</label>
                    <select class="w3-select w3-border" id="role" name="role">
                        <option value="registered" ${targetUser.role == 'registered' ? 'selected' : ''}>Usuari Registrat (registered)</option>
                        <option value="administrator" ${targetUser.role == 'administrator' ? 'selected' : ''}>Administrador (administrator)</option>
                    </select>
                </p>
            </c:if>

            <p>
                <label class="w3-text-grey" for="picture">Foto de Perfil <span class="optional">(deixa-ho buit per mantenir l'actual)</span></label>
                <input class="w3-input w3-border" type="file" id="picture" name="picture" accept="image/*" />
            </p>

            <div class="w3-section">
                <button type="submit" class="w3-button w3-teal w3-round w3-margin-right">Guardar Canvis</button>
                
                <c:choose>
                    <c:when test="${user.role == 'administrator' && user.id != targetUser.id}">
                        <a href="Admin" class="menu w3-button w3-red w3-round">Cancelar</a>
                    </c:when>
                    <c:otherwise>
                        <a href="Timeline" class="menu w3-button w3-red w3-round">Cancelar</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </form>
    </div>
</div>
