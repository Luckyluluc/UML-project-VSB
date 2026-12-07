## 1. Use Case: Create Post

| Attribute | Details |
| :--- | :--- |
| **Goal** | A registered user creates a post, optionally attaching media, so it becomes visible to their followers. |
| **Primary Actor** | Registered User (Author) |
| **Supporting Actors** | Authentication System |
| **System Boundary** | Social Media Platform |
| **Trigger** | The user clicks **"Create post"**. |
| **Preconditions** | The user is authenticated and has an active session. |

### Main Success Scenario
1. The user selects **"Create post"**.
2. The system checks that the session is valid.
3. The user enters the post content (text) and optionally attaches a media file.
4. The user submits the post.
5. The system creates the post, timestamps it, and links it to the author.
6. The system adds the post to the feed of the author's followers.
7. The system confirms the publication to the user.

### Alternative / Failure Scenarios
* **Empty submission (at step 4):** The content is empty and no media is attached.
  * *System response:* Rejects the submission with `"post cannot be empty"`; no post is created.
* **Invalid session (at step 2):** The session has expired or is invalid.
  * *System response:* Rejects the action and redirects to authentication; no post is created.

### Postconditions
* **Success:** A new `Post` exists, linked to the author, and is visible in followers' feeds.
* **Failure:** No change; no `Post` is created.

### Business Rules & Invariants
* A post must contain **at least** text or an attached media file (both cannot be empty).

### Explicit Assumptions & Open Questions
* **H1:** Maximum media file size is not specified in the case description — assumed **10 MB**.
* **H2:** Is there a character limit on text content? *(Not specified)*

---

## 2. Use Case: React to Post

| Attribute | Details |
| :--- | :--- |
| **Goal** | A registered user reacts to a post (e.g., like) to express engagement. |
| **Primary Actor** | Registered User |
| **Supporting Actors** | Authentication System |
| **System Boundary** | Social Media Platform |
| **Trigger** | The user clicks a reaction button under a post. |
| **Preconditions** | The user is authenticated, and the target post exists and is visible to them. |

### Main Success Scenario
1. The user views a post in their feed.
2. The user selects a reaction type.
3. The system checks that the session is valid.
4. The system checks whether the user already has this same reaction on this post.
5. The system records the reaction, linked to the post and the user.
6. The system updates the reaction counter on the post.
7. The system confirms the reaction visually.

### Alternative / Failure Scenarios
* **Duplicate reaction (at step 4):** The same reaction already exists on this post.
  * *System response:* The system toggles it off — removes the reaction, decrements the counter, and removes the visual highlight.
* **Invalid session (at step 3):** The session has expired or is invalid.
  * *System response:* Rejects the action and redirects to authentication; no reaction is recorded.

### Postconditions
* **Success:** A `Reaction` is created (`counter +1`) or removed via toggle (`counter -1`).
* **Failure:** No change; no `Reaction` is created or removed.

### Business Rules & Invariants
* A user may have **at most one** active reaction per post.

### Explicit Assumptions & Open Questions
* **H1:** Switching reaction type on the same post is assumed to replace the previous one.
* **H2:** Guest Users cannot react to posts.

### SEQUENCE DIAGRAM 


<img width="606" height="447" alt="image" src="https://github.com/user-attachments/assets/799c08ea-599c-4258-b7c2-18a05d6f6ff7" />


### COMMUNICATION DIAGRAM 


<img width="790" height="165" alt="image" src="https://github.com/user-attachments/assets/4c1cb892-0764-4161-a568-6ed4ab69c046" />


### Snapshot

<img width="286" height="290" alt="image" src="https://github.com/user-attachments/assets/57f33f8c-76d2-4306-be40-f6d0762cc144" />
















  
