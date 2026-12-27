package epaw.lab4.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import epaw.lab4.model.User;
import epaw.lab4.repository.UserRepository;
import jakarta.servlet.http.Part;
import java.util.regex.Pattern;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class UserService {

    private static UserService instance;
    private UserRepository userRepository;

    private static final Pattern NAME_PATTERN = Pattern.compile("^[\\p{L} .'-]{2,50}$");
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z0-9_]{5,20}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{9,15}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,20}$");
    private static final Set<String> ALLOWED_GENDERS = Set.of("", "female", "male", "non_binary", "prefer_not_to_say", "other");


    private UserService() {
        this.userRepository = UserRepository.getInstance();
    }

    public static synchronized UserService getInstance() {
        if (instance == null) {
            instance = new UserService();
        }
        return instance;
    }

    //private static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,}$";

    public Map<String, String> validate(User user) {
        Map<String, String> errors = new HashMap<>();

        String name = user.getName();
        if (name.isEmpty()) {
            errors.put("name", "El nom és obligatori.");
        } else if (!NAME_PATTERN.matcher(name).matches()) {
            errors.put("name", "El nom ha de tenir entre 2 i 50 caràcters i només pot contenir lletres, espais, apòstrofs, punts o guions.");
        }

        String username = user.getUsername();
        if (username.isEmpty()) {
            errors.put("username", "El nom d'usuari és obligatori.");
        } else if (!USERNAME_PATTERN.matcher(username).matches()) {
            errors.put("username", "El username ha de tenir entre 5 i 20 caràcters i només pot contenir lletres, números o guió baix.");
        } else if (userRepository.existsByUsername(username)) {
            errors.put("username", "Aquest username ja existeix.");
        }

        String email = user.getEmail();
        if (!email.isEmpty()) {
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                errors.put("email", "El correu electrònic no té un format vàlid.");
            } else if (userRepository.existsByEmail(email)) {
                errors.put("email", "Aquest correu electrònic ja existeix.");
            }
        }

        String phone = user.getPhone();
        if (!phone.isEmpty()) {
            if (!PHONE_PATTERN.matcher(phone).matches()) {
                errors.put("phone", "El telèfon ha de tenir entre 9 i 15 dígits i pot començar per +.");
            } else if (userRepository.existsByPhone(phone)) {
                errors.put("phone", "Aquest telèfon ja existeix.");
            }
        }

        String password = user.getPassword() == null ? "" : user.getPassword();
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            errors.put("password", "La contrasenya ha de tenir entre 8 i 20 caràcters, una majúscula, una minúscula, un número i un símbol (!@#$%^&*).");
        }

        String confirmPassword = user.getConfirmPassword() == null ? "" : user.getConfirmPassword();
        if (!password.equals(confirmPassword)) {
            errors.put("confirmPassword", "Les contrasenyes no coincideixen.");
        }

        String gender = user.getGender();
        if (!ALLOWED_GENDERS.contains(gender)) {
            errors.put("gender", "Selecciona una opció de gènere vàlida.");
        }

        return errors;
    }

    public Map<String, String> register(User user) {
        Map<String, String> errors = validate(user);
        if (errors.isEmpty()) {
            userRepository.save(user);
        }
        return errors;
    }

    public Map<String, String> login(User user) {
        Map<String, String> errors = new HashMap<>();
        if (!userRepository.checkLogin(user)) {
            errors.put("password", "The combination of name and password does not match in our dataabase");
        }
        return errors;
    }

    // Get all users
    public List<User> getAllUsers() {
    	Optional<List<User>> users = userRepository.findAll();
    	if (users.isPresent())
    	    return users.get();
        return null;
    }

    // Get user by ID
    public User getUserById(Integer id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }

    // Update user profile
    public void updateProfile(User user) {
        userRepository.update(user);
    }

    // Delete user
    public void deleteUser(Integer id) {
        userRepository.delete(id);
    }
    
    // Get followed users
    public List<User> getFollowedUsers(Integer id, Integer start, Integer end) {
    	Optional<List<User>> users = userRepository.findFollowed(id,start,end);
    	if (users.isPresent())
    	    return users.get();
        return null;
    }
    
    // Get unfollowed users
    public List<User> getNotFollowedUsers(Integer id, Integer start, Integer end) {
    	Optional<List<User>> users = userRepository.findNotFollowed(id,start,end);
    	if (users.isPresent())
    	    return users.get();
        return null;
    }
    
    // Follow User
    public void follow(Integer uid,Integer fid) {
    	userRepository.followUser(uid, fid);
    }
    
    // Unfollow User
    public void unfollow(Integer uid,Integer fid) {
    	userRepository.unfollowUser(uid, fid);
    }

    public String saveProfilePicture(Part filePart, String username) {
        if (filePart == null || filePart.getSize() <= 0) {
            return null;
        }

        try {
            String fileName = filePart.getSubmittedFileName();
            String extension = fileName.substring(fileName.lastIndexOf("."));
            String newFileName = username + extension;

            String resourcesDir = "EXTERNAL_RESOURCES";
            Files.createDirectories(Paths.get(resourcesDir));

            try (InputStream input = filePart.getInputStream()) {
                Files.copy(input, Paths.get(resourcesDir, newFileName), StandardCopyOption.REPLACE_EXISTING);
            }
            return newFileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isFollowing(Integer uid, Integer fid) {
        return userRepository.isFollowing(uid, fid);
    }
}