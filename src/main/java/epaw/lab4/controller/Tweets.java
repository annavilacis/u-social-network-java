package epaw.lab4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import epaw.lab4.model.Tweet;
import epaw.lab4.model.User;
import epaw.lab4.service.TweetService;

import java.io.IOException;
import java.util.List;

@WebServlet("/Tweets")
public class Tweets extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Tweets() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Tweet> tweets = null;
		User user = null;
		HttpSession session = request.getSession(false);
		
		String filter = request.getParameter("filter");
		TweetService tweetService = TweetService.getInstance();
		
		if (session != null) {
			user = (User) session.getAttribute("user");
		}
		
		Integer currentUid = (user != null) ? user.getId() : null;
		if (user != null) {
			if ("global".equalsIgnoreCase(filter)) {
				tweets = tweetService.getGlobalTweets(0, 20, currentUid);
			} else {
				tweets = tweetService.getPersonalizedTweets(user.getId(), 0, 20);
			}
		} else {
			tweets = tweetService.getGlobalTweets(0, 20, null);
		}

		request.setAttribute("tweets", tweets);
		request.setAttribute("user", user);
		request.getRequestDispatcher("Tweets.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
