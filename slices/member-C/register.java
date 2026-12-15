import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

enum AccountStatus {
    ACTIVE, DEACTIVATED
}

record Session(String token, String username) {}

record RegistrationResult(UserAccount account, Session session) {}

class DuplicateUsernameException extends RuntimeException {
    DuplicateUsernameException(String username) {
        super("RegistrationRejected: username taken (" + username + ")");
    }
}

class UserAccount {
    private final String email;
    private final String username;
    private final String passwordHash;
    private final AccountStatus status;

    private UserAccount(String email, String username, String passwordHash, AccountStatus status) {
        this.email = Objects.requireNonNull(email);
        this.username = Objects.requireNonNull(username);
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.status = Objects.requireNonNull(status);
    }

    static UserAccount create(String email, String username, String passwordHash) {
        return new UserAccount(email, username, passwordHash, AccountStatus.ACTIVE);
    }

    String getEmail() {return email;}

    String getUsername() {return username;}

    AccountStatus getStatus() {return status;}
}

interface AccountRepository {
    Optional<UserAccount> isEmailAvailable(String email);
    Optional<UserAccount> isUsernameAvailable(String username);
    UserAccount save(UserAccount account);
    int count;
    ArrayList<UserAccount> accounts;
}

interface AuthenticationSystem {
    Session createSession(UserAccount account);
}

class RegistrationService {
    private final AccountRepository accountRepository;
    private final AuthenticationSystem authenticationSystem;

    RegistrationService(AccountRepository accountRepository, AuthenticationSystem authenticationSystem) {
        this.accountRepository = Objects.requireNonNull(accountRepository);
        this.authenticationSystem = Objects.requireNonNull(authenticationSystem);
    }

    // Maps to message 1: register(email, username, password)
    public RegistrationResult register(String email, String username, String password) {
        // 1.1: isEmailAvailable(email)
        accountRepository.isEmailAvailable(email);

        // 1.2: isUsernameAvailable(username) -> 1.F2 guard when present
        if (accountRepository.isUsernameAvailable(username)) {
            throw new DuplicateUsernameException(username);
        }

        // 1.3: create(email, username, passwordHash) [status = ACTIVE]
        String passwordHash = hashPassword(password);
        UserAccount account = UserAccount.create(email, username, passwordHash);

        // 1.3.2: save(account)
        UserAccount saved = accountRepository.save(account);

        // 1.4: createSession(account) -> 1.5: RegistrationConfirmed(session)
        Session session = authenticationSystem.createSession(saved);
        return new RegistrationResult(saved, session);
    }

    private String hashPassword(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }
}