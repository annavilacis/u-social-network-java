package epaw.lab4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import epaw.lab4.model.User;
import epaw.lab4.model.Tweet;
import epaw.lab4.service.UserService;
import epaw.lab4.service.TweetService;

import java.io.IOException;
import java.util.List;

@WebServlet("/UserProfile")
public class UserProfile extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idParam = request.getParameter("id");
		if (idParam == null || idParam.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing user ID");
			return;
		}

		try {
			Integer targetId = Integer.parseInt(idParam);
			UserService userService = UserService.getInstance();
			TweetService tweetService = TweetService.getInstance();

			User targetUser = userService.getUserById(targetId);
			if (targetUser == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
				return;
			}

			HttpSession session = request.getSession(false);
			User currentUser = null;
			boolean isFollowing = false;

			if (session != null) {
				currentUser = (User) session.getAttribute("user");
				if (currentUser != null && !currentUser.getId().equals(targetId)) {
					isFollowing = userService.isFollowing(currentUser.getId(), targetId);
				}
			}

			Integer currentUid = (currentUser != null) ? currentUser.getId() : null;
			List<Tweet> tweets = tweetService.getTweetsByUser(targetId, 0, 20, currentUid);

			request.setAttribute("targetUser", targetUser);
			request.setAttribute("tweets", tweets);
			request.setAttribute("isFollowing", isFollowing);
			request.setAttribute("user", currentUser); // Para chequear permisos en Tweets.jsp de borrado
			request.getRequestDispatcher("UserProfile.jsp").forward(request, response);

		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID format");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
