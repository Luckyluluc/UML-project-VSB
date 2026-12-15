
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



class User {
    private final String id;
    private final String email;
    private final String username;
    private final String passwordHash;
    private final boolean isPrivate;
    private final boolean active;
    private final Set<String> blockedUserIds = new HashSet<>();
    private final List<FollowRelation> following = new ArrayList<>();
    private final List<FollowRelation> followers = new ArrayList<>();


    public User(String id, String username) {
        this.id = id;
        this.username = username;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
}

class Media {
    private final String url;

    public Media(String url) {
        this.url = url;
    }

    public String getUrl() { return url; }
}

class Post {
    private final String id;
    private final String content;
    private final Media media; 
    private final LocalDateTime timestamp;
    private final User author; 

    public Post(String id, String content, Media media, User author) {
        this.id = id;
        this.content = content;
        this.media = media;
        this.author = author;
        this.timestamp = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getContent() { return content; }
    public Media getMedia() { return media; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public User getAuthor() { return author; }
}

class Feed {
    private final List<Post> posts = new ArrayList<>();

    public void addPost(Post post) {
        posts.add(post);
    }

    public List<Post> getPosts() {
        return posts;
    }
}

interface AuthenticationSystem {
    boolean isSessionValid(String userId);
}

class AlwaysValidAuth implements AuthenticationSystem {
    public boolean isSessionValid(String userId) {
        return true;
    }
}

class EmptyPostException extends RuntimeException {
    public EmptyPostException(String message) {
        super(message);
    }
}

class SessionInvalidException extends RuntimeException {
    public SessionInvalidException(String message) {
        super(message);
    }
}


class PostController {
    private final AuthenticationSystem auth;
    private final Feed feed;
    private int idCounter = 0;

    public PostController(AuthenticationSystem auth, Feed feed) {
        this.auth = auth;
        this.feed = feed;
    }

    public Post createPost(User author, String content, Media media) {
        if (!auth.isSessionValid(author.getId())) {
            throw new SessionInvalidException("Invalid session for the user " + author.getId());
        }
        // Business rule: le post doit contenir du texte OU un média
        boolean hasText = content != null && !content.isBlank();
        boolean hasMedia = media != null;
        if (!hasText && !hasMedia) {
            throw new EmptyPostException("The post cannot be empty");
        }

        idCounter++;
        Post post = new Post("p-" + idCounter, content, media, author);
        feed.addPost(post);
        return post;
    }
}


public class CreatePostEvidence {

    public static void main(String[] args) {
        User alice = new User("u-104", "alice92");
        Feed feed = new Feed();
        PostController controller = new PostController(new AlwaysValidAuth(), feed);

        // Positive check: normal behavior (success postcondition)
        Post created = controller.createPost(alice, "First post !", null);
        assertTrue(created != null, "The post must be created with valid content");
        assertTrue(feed.getPosts().contains(created), "The post must be added to the feed");
        assertTrue(created.getAuthor() == alice, "The “author” link must point to the author");
        System.out.println("Positive test OK: post created with ID=" + created.getId());

        // Negative/boundary check: failure postcondition (empty content, no media)
        boolean exceptionThrown = false;
        try {
            controller.createPost(alice, "", null);
        } catch (EmptyPostException e) {
            exceptionThrown = true;
        }
        assertTrue(exceptionThrown, "An empty post must be rejected");
        assertTrue(feed.getPosts().size() == 1, "No additional posts may be added after the failure.");
        System.out.println("Negative test OK: empty post correctly rejected, system status unchanged");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("ECHEC: " + message);
        }
    }
}
