package epaw.lab4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import epaw.lab4.model.User;
import epaw.lab4.model.Tweet;
import epaw.lab4.service.TweetService;

import java.io.IOException;
import java.util.List;

@WebServlet("/Comments")
public class Comments extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tweetIdParam = request.getParameter("tweetId");
		if (tweetIdParam == null || tweetIdParam.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing tweet ID");
			return;
		}

		try {
			Integer tweetId = Integer.parseInt(tweetIdParam);
			TweetService tweetService = TweetService.getInstance();

			HttpSession session = request.getSession(false);
			User currentUser = null;
			if (session != null) {
				currentUser = (User) session.getAttribute("user");
			}

			List<Tweet> comments = tweetService.getComments(tweetId, currentUser != null ? currentUser.getId() : null);

			request.setAttribute("comments", comments);
			request.setAttribute("parentTweetId", tweetId);
			request.setAttribute("user", currentUser);

			request.getRequestDispatcher("CommentsList.jsp").forward(request, response);

		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid tweet ID");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
