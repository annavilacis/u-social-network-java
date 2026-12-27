package epaw.lab4.model;

import java.sql.Timestamp;

public class Tweet implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	private int id;
	private int uid;
	private String uname;
	private Timestamp postDateTime;
	private String content;

	public Tweet() {
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getUid() {
		return this.uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getUname() {
		return this.uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public Timestamp getPostDateTime() {
		return this.postDateTime;
	}

	public void setPostDateTime(Timestamp postDateTime) {
		this.postDateTime = postDateTime;
	}

	public String getContent() {
		return this.content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	private String upicture;

	public String getUpicture() {
		return this.upicture;
	}

	public void setUpicture(String upicture) {
		this.upicture = upicture;
	}

	private int likesCount;
	private boolean likedByCurrentUser;

	public int getLikesCount() {
		return likesCount;
	}

	public void setLikesCount(int likesCount) {
		this.likesCount = likesCount;
	}

	public boolean isLikedByCurrentUser() {
		return likedByCurrentUser;
	}

	public void setLikedByCurrentUser(boolean likedByCurrentUser) {
		this.likedByCurrentUser = likedByCurrentUser;
	}

	private Integer pid;

	public Integer getPid() {
		return pid;
	}

	public void setPid(Integer pid) {
		this.pid = pid;
	}

}
