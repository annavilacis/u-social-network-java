package epaw.lab4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import epaw.lab4.model.User;
import epaw.lab4.service.UserService;

import java.io.IOException;

@WebServlet("/DeleteUser")
public class DeleteUser extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied. Authentication required.");
			return;
		}

		User user = (User) session.getAttribute("user");
		if (user == null || !user.isAdmin()) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied. Administrator role required.");
			return;
		}

		String idParam = request.getParameter("id");
		if (idParam != null && !idParam.trim().isEmpty()) {
			try {
				Integer targetId = Integer.parseInt(idParam);
				UserService userService = UserService.getInstance();
				userService.deleteUser(targetId);
			} catch (NumberFormatException e) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
				return;
			}
		}

		// Recargamos el panel de administración
		request.getRequestDispatcher("Admin").forward(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method not allowed");
	}
}
