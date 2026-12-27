package epaw.lab4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import epaw.lab4.model.User;
import epaw.lab4.service.UserService;

import java.io.IOException;

@MultipartConfig
@WebServlet("/EditProfile")
public class EditProfile extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Authentication required");
			return;
		}

		User currentUser = (User) session.getAttribute("user");
		if (currentUser == null) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Authentication required");
			return;
		}

		String idParam = request.getParameter("id");
		User targetUser = null;

		try {
			if (idParam != null && !idParam.trim().isEmpty()) {
				Integer targetId = Integer.parseInt(idParam);
				if (!currentUser.getId().equals(targetId) && !currentUser.isAdmin()) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied. Cannot edit another user's profile.");
					return;
				}
				UserService userService = UserService.getInstance();
				targetUser = userService.getUserById(targetId);
			} else {
				UserService userService = UserService.getInstance();
				targetUser = userService.getUserById(currentUser.getId());
			}

			if (targetUser == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
				return;
			}

			request.setAttribute("targetUser", targetUser);
			request.getRequestDispatcher("EditProfile.jsp").forward(request, response);

		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Authentication required");
			return;
		}

		User currentUser = (User) session.getAttribute("user");
		if (currentUser == null) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Authentication required");
			return;
		}

		String idParam = request.getParameter("id");
		if (idParam == null || idParam.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing user ID");
			return;
		}

		try {
			Integer targetId = Integer.parseInt(idParam);
			if (!currentUser.getId().equals(targetId) && !currentUser.isAdmin()) {
				response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
				return;
			}

			UserService userService = UserService.getInstance();
			User targetUser = userService.getUserById(targetId);
			if (targetUser == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
				return;
			}

			// Actualizar campos
			targetUser.setName(request.getParameter("name"));
			targetUser.setUsername(request.getParameter("username"));
			targetUser.setEmail(request.getParameter("email"));
			targetUser.setPhone(request.getParameter("phone"));
			targetUser.setGender(request.getParameter("gender"));

			if (currentUser.isAdmin()) {
				String role = request.getParameter("role");
				if (role != null && !role.trim().isEmpty()) {
					targetUser.setRole(role);
				}
			}

			// Foto de perfil
			Part picturePart = request.getPart("picture");
			if (picturePart != null && picturePart.getSize() > 0) {
				String picturePath = userService.saveProfilePicture(picturePart, targetUser.getUsername());
				targetUser.setPicture(picturePath);
			}

			userService.updateProfile(targetUser);

			// Si es el propio usuario, actualizar sesión
			if (currentUser.getId().equals(targetId)) {
				session.setAttribute("user", targetUser);
			}

			// Redireccionar
			if (currentUser.isAdmin() && !currentUser.getId().equals(targetId)) {
				// Si es admin editando a otro, volvemos al panel de admin
				request.getRequestDispatcher("Admin").forward(request, response);
			} else {
				// Si es el propio usuario, volvemos a la pantalla de bienvenida
				request.getRequestDispatcher("Welcome.jsp").forward(request, response);
			}

		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
		}
	}
}
