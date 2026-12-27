package epaw.lab4.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import epaw.lab4.model.Tweet;

public class TweetRepository extends BaseRepository {

	private static TweetRepository instance;

	private TweetRepository() {
		super();
	}

	public static synchronized TweetRepository getInstance() {
		if (instance == null) {
			instance = new TweetRepository();
		}
		return instance;
	}

	public void save(Tweet tweet) {
		String query = "INSERT INTO tweets (uid,postdatetime,content,pid) VALUES (?,?,?,?)";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, tweet.getUid());
			statement.setTimestamp(2, tweet.getPostDateTime());
			statement.setString(3, tweet.getContent());
			if (tweet.getPid() != null) {
				statement.setInt(4, tweet.getPid());
			} else {
				statement.setNull(4, java.sql.Types.INTEGER);
			}
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/* Delete existing tweet */
	public void delete(Integer id, Integer uid) {
		String query = "DELETE FROM tweets WHERE id = ? AND uid=?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.setInt(2, uid);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/* Get tweets from a user given start and end */
	public Optional<List<Tweet>> findByUser(Integer uid, Integer start, Integer end, Integer currentUid) {
		List<Tweet> tweets = new ArrayList<Tweet>();
		String query = "SELECT tweets.id,tweets.uid,tweets.postdatetime,tweets.content,users.name,users.picture, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id) AS likes_count, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id AND likes.uid = ?) AS liked_by_me " +
				"FROM tweets INNER JOIN users ON tweets.uid = users.id where tweets.uid = ? AND tweets.pid IS NULL ORDER BY tweets.postdatetime DESC LIMIT ?,? ;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, currentUid != null ? currentUid : -1);
			statement.setInt(2, uid);
			statement.setInt(3, start);
			statement.setInt(4, end);
			try (ResultSet rs = statement.executeQuery()) {
				while (rs.next()) {
					Tweet tweet = new Tweet();
					tweet.setId(rs.getInt("id"));
					tweet.setUid(rs.getInt("uid"));
					tweet.setPostDateTime(rs.getTimestamp("postdatetime"));
					tweet.setContent(rs.getString("content"));
					tweet.setUname(rs.getString("name"));
					tweet.setUpicture(rs.getString("picture"));
					tweet.setLikesCount(rs.getInt("likes_count"));
					tweet.setLikedByCurrentUser(rs.getInt("liked_by_me") > 0);
					tweets.add(tweet);
				}
				return Optional.of(tweets);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public Optional<List<Tweet>> findGlobal(Integer start, Integer end, Integer currentUid) {
		List<Tweet> tweets = new ArrayList<Tweet>();
		String query = "SELECT tweets.id,tweets.uid,tweets.postdatetime,tweets.content,users.name,users.picture, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id) AS likes_count, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id AND likes.uid = ?) AS liked_by_me " +
				"FROM tweets INNER JOIN users ON tweets.uid = users.id WHERE tweets.pid IS NULL ORDER BY tweets.postdatetime DESC LIMIT ?,? ;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, currentUid != null ? currentUid : -1);
			statement.setInt(2, start);
			statement.setInt(3, end);
			try (ResultSet rs = statement.executeQuery()) {
				while (rs.next()) {
					Tweet tweet = new Tweet();
					tweet.setId(rs.getInt("id"));
					tweet.setUid(rs.getInt("uid"));
					tweet.setPostDateTime(rs.getTimestamp("postdatetime"));
					tweet.setContent(rs.getString("content"));
					tweet.setUname(rs.getString("name"));
					tweet.setUpicture(rs.getString("picture"));
					tweet.setLikesCount(rs.getInt("likes_count"));
					tweet.setLikedByCurrentUser(rs.getInt("liked_by_me") > 0);
					tweets.add(tweet);
				}
				return Optional.of(tweets);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public Optional<List<Tweet>> findPersonalized(Integer uid, Integer start, Integer end) {
		List<Tweet> tweets = new ArrayList<Tweet>();
		String query = "SELECT tweets.id,tweets.uid,tweets.postdatetime,tweets.content,users.name,users.picture, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id) AS likes_count, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id AND likes.uid = ?) AS liked_by_me " +
				"FROM tweets INNER JOIN users ON tweets.uid = users.id WHERE (tweets.uid = ? OR tweets.uid IN (SELECT fid FROM follows WHERE uid = ?)) AND tweets.pid IS NULL ORDER BY tweets.postdatetime DESC LIMIT ?,? ;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, uid);
			statement.setInt(2, uid);
			statement.setInt(3, uid);
			statement.setInt(4, start);
			statement.setInt(5, end);
			try (ResultSet rs = statement.executeQuery()) {
				while (rs.next()) {
					Tweet tweet = new Tweet();
					tweet.setId(rs.getInt("id"));
					tweet.setUid(rs.getInt("uid"));
					tweet.setPostDateTime(rs.getTimestamp("postdatetime"));
					tweet.setContent(rs.getString("content"));
					tweet.setUname(rs.getString("name"));
					tweet.setUpicture(rs.getString("picture"));
					tweet.setLikesCount(rs.getInt("likes_count"));
					tweet.setLikedByCurrentUser(rs.getInt("liked_by_me") > 0);
					tweets.add(tweet);
				}
				return Optional.of(tweets);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public Optional<List<Tweet>> findComments(Integer parentTweetId, Integer currentUid) {
		List<Tweet> comments = new ArrayList<Tweet>();
		String query = "SELECT tweets.id,tweets.uid,tweets.postdatetime,tweets.content,users.name,users.picture, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id) AS likes_count, " +
				"(SELECT COUNT(*) FROM likes WHERE likes.tid = tweets.id AND likes.uid = ?) AS liked_by_me " +
				"FROM tweets INNER JOIN users ON tweets.uid = users.id WHERE tweets.pid = ? ORDER BY tweets.postdatetime ASC;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, currentUid != null ? currentUid : -1);
			statement.setInt(2, parentTweetId);
			try (ResultSet rs = statement.executeQuery()) {
				while (rs.next()) {
					Tweet comment = new Tweet();
					comment.setId(rs.getInt("id"));
					comment.setUid(rs.getInt("uid"));
					comment.setPostDateTime(rs.getTimestamp("postdatetime"));
					comment.setContent(rs.getString("content"));
					comment.setUname(rs.getString("name"));
					comment.setUpicture(rs.getString("picture"));
					comment.setLikesCount(rs.getInt("likes_count"));
					comment.setLikedByCurrentUser(rs.getInt("liked_by_me") > 0);
					comments.add(comment);
				}
				return Optional.of(comments);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public boolean toggleLike(Integer uid, Integer tid) {
		String checkQuery = "SELECT COUNT(*) FROM likes WHERE uid = ? AND tid = ?";
		try (PreparedStatement statement = db.prepareStatement(checkQuery)) {
			statement.setInt(1, uid);
			statement.setInt(2, tid);
			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next() && rs.getInt(1) > 0) {
					String deleteQuery = "DELETE FROM likes WHERE uid = ? AND tid = ?";
					try (PreparedStatement delStmt = db.prepareStatement(deleteQuery)) {
						delStmt.setInt(1, uid);
						delStmt.setInt(2, tid);
						delStmt.executeUpdate();
					}
					return false;
				} else {
					String insertQuery = "INSERT INTO likes (uid, tid) VALUES (?, ?)";
					try (PreparedStatement insStmt = db.prepareStatement(insertQuery)) {
						insStmt.setInt(1, uid);
						insStmt.setInt(2, tid);
						insStmt.executeUpdate();
					}
					return true;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public int getLikesCount(Integer tid) {
		String query = "SELECT COUNT(*) FROM likes WHERE tid = ?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, tid);
			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	public void deleteByAdmin(Integer id) {
		String query = "DELETE FROM tweets WHERE id = ?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
