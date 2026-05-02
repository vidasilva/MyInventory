package senac.myinventory.service;

import senac.myinventory.persistence.User;

public class AuthenticationService {

    public String login(String username, String password) {
        // Authenticate user
        User authenticatedUser = authenticate(username, password);

        if (authenticatedUser != null) {
            // Create session for the authenticated user
            String sessionId = SessionManager.createSession(authenticatedUser);
            return sessionId;
        } else {
            return null; // Authentication failed
        }
    }

    private User authenticate(String username, String password) {
        // Perform authentication logic (e.g., verify credentials against database)
        // Return authenticated user or null if authentication fails
        User user = null;
        return user;
    }
}
