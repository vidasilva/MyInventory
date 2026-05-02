package senac.myinventory.service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import senac.myinventory.persistence.User;

public class SessionManager {

    private static final Map<String, User> activeSessions = new HashMap<>();

    public static String createSession(User user) {
        String sessionId = UUID.randomUUID().toString(); // Generate a unique session ID
        activeSessions.put(sessionId, user); // Associate session ID with user
        return sessionId;
    }

    public static User getUserBySessionId(String sessionId) {
        return activeSessions.get(sessionId); // Retrieve user by session ID
    }

    public static void invalidateSession(String sessionId) {
        activeSessions.remove(sessionId); // Invalidate session
    }
}
