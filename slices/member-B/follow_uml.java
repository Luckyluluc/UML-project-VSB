import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

enum FollowStatus {
    PENDING,
    ACCEPTED,
    BLOCKED
}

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

    public User(String id, String username, boolean isPrivate, boolean active) {
        this.id = id;
        this.username = username;
        this.isPrivate = isPrivate;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public boolean isActive() {
        return active;
    }

    public void blockUser(User other) {
        blockedUserIds.add(other.getId());
    }

    public boolean isBlockedBy(User follower) {
        return blockedUserIds.contains(follower.getId());
    }

    public void addFollowing(FollowRelation rel) {
        following.add(rel);
    }

    public void addFollower(FollowRelation rel) {
        followers.add(rel);
    }

    public List<FollowRelation> getFollowing() {
        return following;
    }

    public List<FollowRelation> getFollowers() {
        return followers;
    }
}

class FollowRelation {
    private final int id;
    private final User follower;
    private final User target;
    private FollowStatus status;

    public FollowRelation(int id, User follower, User target, FollowStatus status) {
        this.id = id;
        this.follower = follower;
        this.target = target;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public User getFollower() {
        return follower;
    }

    public User getTarget() {
        return target;
    }

    public FollowStatus getStatus() {
        return status;
    }
}

class FollowController {
    private int nextId = 10;

    public FollowRelation follow(User follower, User target) {
        if (follower.getId().equals(target.getId())) {
            throw new IllegalArgumentException("Cannot follow yourself");
        }
        if (target.isBlockedBy(follower)) {
            throw new IllegalStateException("Blocked by target user");
        }
        FollowStatus status = target.isPrivate() ? FollowStatus.PENDING : FollowStatus.ACCEPTED;
        FollowRelation rel = new FollowRelation(nextId++, follower, target, status);
        follower.addFollowing(rel);
        target.addFollower(rel);
        return rel;
    }
}

public class FollowUserEvidence {
    public static void main(String[] args) {
        User follower = new User("u-1", "Lucien", false, true);
        User target = new User("u-2", "Gebril", true, true);
        FollowController controller = new FollowController();

        // 1. Positive check: following a private user creates a PENDING relation
        FollowRelation rel = controller.follow(follower, target);
        assertTrue(rel.getId() == 10, "Expected relation id 10");
        assertTrue(rel.getStatus() == FollowStatus.PENDING, "Expected PENDING status for private target");
        assertTrue(follower.getFollowing().contains(rel), "Follower should have rel in following");
        assertTrue(target.getFollowers().contains(rel), "Target should have rel in followers");
        System.out.println("POSITIVE CHECK OK: rel#" + rel.getId() + " status=" + rel.getStatus());

        // 2. Negative/boundary check: self-follow is rejected and creates no relation
        boolean rejected = false;
        try {
            controller.follow(follower, follower);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        assertTrue(rejected, "Self-follow should throw IllegalArgumentException");
        assertTrue(follower.getFollowing().size() == 1, "No new relation should be added on self-follow");
        System.out.println("NEGATIVE CHECK OK: self-follow rejected");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }
    }
}
