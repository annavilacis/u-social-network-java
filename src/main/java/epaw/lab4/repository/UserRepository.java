package epaw.lab4.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import epaw.lab4.model.User;

public class UserRepository extends BaseRepository {

    private static UserRepository instance;

    private UserRepository() {
        super();
    }

    public static synchronized UserRepository getInstance() {
        if (instance == null) {
            instance = new UserRepository();
        }
        return instance;
    }

    public boolean existsByUsername(String username) {
    // CAMBIO: Antes buscaba en 'name', ahora en 'username'
    String query = "SELECT COUNT(*) FROM users WHERE username = ?"; 
    try (PreparedStatement statement = db.prepareStatement(query)) {
        statement.setString(1, username);
        ResultSet rs = statement.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

    public boolean checkLogin(User user) {
    String query = "SELECT id, name, picture, role from users where username=? AND password=?";
    try (PreparedStatement statement = db.prepareStatement(query)) {
        statement.setString(1, user.getUsername()); 
        statement.setString(2, user.getPassword());
        try (ResultSet rs = statement.executeQuery()) {
            if (rs.next()) {
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPicture(rs.getString("picture"));
                user.setRole(rs.getString("role"));
                return true;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

        public boolean existsByEmail(String email) {
        return existsByField("email", email);
    }

    public boolean existsByPhone(String phone) {
        return existsByField("phone", phone);
    }

    private boolean existsByField(String field, String value) {
        if (value == null || value.trim().isEmpty()) return false;
        String query = "SELECT COUNT(*) FROM users WHERE " + field + " = ?";
        try (PreparedStatement statement = db.prepareStatement(query)) {
            statement.setString(1, value.trim());
            ResultSet rs = statement.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // --- MÉTODO SAVE: Añadimos la columna 'picture' ---
    public void save(User user) {
        String query = "INSERT INTO users (name, username, email, phone, password, gender, picture, role) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        System.out.println("DEBUG: Intentando guardar usuario: " + user.getUsername());
        try (PreparedStatement statement = db.prepareStatement(query)) {
            statement.setString(1, user.getName());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPhone());
            statement.setString(5, user.getPassword());
            statement.setString(6, user.getGender());
            statement.setString(7, user.getPicture()); 
            statement.setString(8, user.getRole() != null ? user.getRole() : "registered");
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Optional<User> findByName(String name) {
        String query = "SELECT id, name, password, picture FROM users WHERE name = ?";
        try (PreparedStatement statement = db.prepareStatement(query)) {
            statement.setString(1, name);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
                user.setPicture(rs.getString("picture"));
                return Optional.of(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    // Find a user by their name
    public Optional<User> findById(Integer id) {
        String query = "SELECT id, name, username, email, phone, gender, picture, role FROM users WHERE id = ?";
        try (PreparedStatement statement = db.prepareStatement(query)) {
        	statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
	            if (rs.next()) {
	                User user = new User();
	                user.setId(rs.getInt("id"));
	                user.setName(rs.getString("name"));
	                user.setUsername(rs.getString("username"));
	                user.setEmail(rs.getString("email"));
	                user.setPhone(rs.getString("phone"));
	                user.setGender(rs.getString("gender"));
	                user.setPicture(rs.getString("picture"));
	                user.setRole(rs.getString("role"));
	                return Optional.of(user);
	            }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
    
    // Retrieve all users from the database
    public Optional<List<User>> findAll() {
        List<User> users = new ArrayList<>();
        String query = "SELECT id, name, picture, role FROM users";
        try (PreparedStatement statement = db.prepareStatement(query)) {
            try (ResultSet rs = statement.executeQuery()) {
	            while (rs.next()) {
	                User user = new User();
	                user.setId(rs.getInt("id"));
	                user.setName(rs.getString("name"));
	                user.setPicture(rs.getString("picture"));
	                user.setRole(rs.getString("role"));
	                users.add(user);
	            }
	            return Optional.of(users);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return Optional.empty();
    }
    
	// Follow a user
	public void followUser(Integer uid, Integer fid) {
		String query = "INSERT INTO follows (uid,fid) VALUES (?,?)";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, uid);
			statement.setInt(2, fid);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Unfollow a user
	public void unfollowUser(Integer uid, Integer fid) {
		String query = "DELETE FROM follows WHERE uid = ? AND fid = ?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, uid);
			statement.setInt(2, fid);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}    
    
	public Optional<List<User>> findNotFollowed(Integer id, Integer start, Integer end) {
		String query = "SELECT id,name,picture FROM users WHERE id NOT IN (SELECT id FROM users,follows WHERE id = fid AND uid = ?) AND id <> ? ORDER BY name LIMIT ?,?;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.setInt(2, id);
			statement.setInt(3, start);
			statement.setInt(4, end);
			try (ResultSet rs = statement.executeQuery()) {
				List<User> users = new ArrayList<User>();
				while (rs.next()) {
					User user = new User();
					user.setId(rs.getInt("id"));
					user.setName(rs.getString("name"));
					user.setPicture(rs.getString("picture"));
					users.add(user);
				}
				return Optional.of(users);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public Optional<List<User>> findFollowed(Integer id, Integer start, Integer end) {
		String query = "SELECT id,name,picture FROM users,follows WHERE id = fid AND uid = ? ORDER BY name LIMIT ?,?;";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.setInt(2, start);
			statement.setInt(3, end);
			try (ResultSet rs = statement.executeQuery()) {
				List<User> users = new ArrayList<User>();
				while (rs.next()) {
					User user = new User();
					user.setId(rs.getInt("id"));
					user.setName(rs.getString("name"));
					user.setPicture(rs.getString("picture"));
					users.add(user);
				}
				return Optional.of(users);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.empty();
	}

	public void update(User user) {
		String query = "UPDATE users SET name=?, username=?, email=?, phone=?, gender=?, picture=?, role=? WHERE id=?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setString(1, user.getName());
			statement.setString(2, user.getUsername());
			statement.setString(3, user.getEmail());
			statement.setString(4, user.getPhone());
			statement.setString(5, user.getGender());
			statement.setString(6, user.getPicture());
			statement.setString(7, user.getRole() != null ? user.getRole() : "registered");
			statement.setInt(8, user.getId());
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void delete(Integer id) {
		String query = "DELETE FROM users WHERE id = ?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public boolean isFollowing(Integer uid, Integer fid) {
		String query = "SELECT COUNT(*) FROM follows WHERE uid = ? AND fid = ?";
		try (PreparedStatement statement = db.prepareStatement(query)) {
			statement.setInt(1, uid);
			statement.setInt(2, fid);
			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1) > 0;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
