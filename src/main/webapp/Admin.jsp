<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="w3-container w3-padding-24">
    <div class="w3-card-4 w3-white w3-round">
        <header class="w3-container w3-teal">
            <h2>Panel d'Administració</h2>
        </header>

        <div class="w3-container w3-padding-16 w3-responsive">
            <table class="w3-table-all w3-hoverable">
                <thead>
                    <tr class="w3-teal">
                        <th>Foto</th>
                        <th>Username</th>
                        <th>Nom</th>
                        <th>Rol</th>
                        <th>Accions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="u" items="${users}">
                        <tr id="${u.id}">
                            <td>
                                <img src="${not empty u.picture ? u.picture : 'assets/default_avatar.png'}" 
                                     class="w3-circle" 
                                     style="height:40px; width:40px; object-fit: cover;" 
                                     alt="Avatar">
                            </td>
                            <td>
                                <a class="userInfo w3-text-theme" style="cursor:pointer;" data-userid="${u.id}"><b>@${u.username}</b></a>
                            </td>
                            <td>${u.name}</td>
                            <td>
                                <span class="w3-tag ${u.role == 'administrator' ? 'w3-red' : 'w3-blue'} w3-round">
                                    ${u.role}
                                </span>
                            </td>
                            <td>
                                <!-- Botón editar cuenta -->
                                <button type="button" class="editUserBtn w3-button w3-small w3-theme w3-round" data-userid="${u.id}">
                                    <i class="fa fa-pencil"></i> Editar
                                </button>
                                
                                <!-- Botón borrar: No permitimos que el admin se borre a sí mismo -->
                                <c:if var="isSelf" test="${user.id == u.id}" />
                                <c:choose>
                                    <c:when test="${isSelf}">
                                        <button type="button" class="w3-button w3-small w3-grey w3-round" disabled>
                                            <i class="fa fa-ban"></i> Borrar
                                        </button>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="button" class="deleteUserBtn w3-button w3-small w3-red w3-round">
                                            <i class="fa fa-trash"></i> Borrar
                                        </button>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
