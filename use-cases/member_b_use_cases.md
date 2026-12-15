# Member B — Textual Use Cases

## UC-B1: Follow User *(Chosen Deep Slice)*

* **Goal:** A registered user follows another user (or sends a follow request if the target account is private).
* **Primary Actor:** Registered User (`follower`)
* **Supporting Actors:** Registered User (`target`)
* **System Boundary:** Social Media Platform
* **Trigger:** The user clicks on the "Follow" button on the profile of another user.
* **Preconditions:** The future follower is authenticated and active, and the target user exists.
* **Main Success Scenario:**
  1. The follower asks to follow the target.
  2. The system checks that the follower and the target are two distinct users (and not blocked).
  3. The system checks whether the target has a public or private account.
  4. Since the target is public, the system creates a following relation with the state `Accepted`.
  5. The system confirms to the follower that they now follow the target.
* **Alternative / Failure Scenarios:**
  * **The account is private (branches at step 3):**
    * The system creates a relation with the state `Pending` and informs the follower that the request has been sent; drop.
  * **The user tries to follow themselves (branches at step 2):**
    * The system refuses the follow and does not create a relation; drop.
  * **The user is blocked (branches at step 2):**
    * The target has blocked the follower, so the system refuses the follow and does not create a relation; drop.
* **Success Postconditions:** A following relation exists between the follower and the target with the state `Accepted` (public account) or `Pending` (private account).
* **Failure Postconditions:** No following relation is created; there is no change to the system state.
* **Relevant Business / Design Invariant or Rule:** A user cannot follow themselves; if there is a blocked relation, no follow relation can be created.
* **Explicit Assumptions / Open Questions:**
  * **H1:** What happens if a `Pending` relation already exists?
  * **H2:** How does the target accept or refuse a `Pending` request?

---

## UC-B2: Send Private Message

* **Goal:** A registered user sends a private message to another user.
* **Primary Actor:** Registered User (`sender`)
* **Supporting Actors:** Registered User (`recipient`)
* **System Boundary:** Social Media Platform
* **Trigger:** The user writes and sends a private message to someone on the platform.
* **Preconditions:** The sender of the message is registered and active; the recipient exists and is active.
* **Main Success Scenario:**
  1. The sender writes a text message to the recipient.
  2. The system checks that the message is not empty, does not exceed the character limit, and that the sender is not blocked by the recipient.
  3. The system creates the message associated with the sender and the recipient and saves it as sent.
  4. The system confirms that the message has been sent.
* **Alternative / Failure Scenarios:**
  * **The message is empty or too long (branches at step 2):**
    * The content is empty or exceeds the character limit, so the system rejects the sending, return to step 1 (or drop).
  * **The recipient blocked the sender (branches at step 2):**
    * The recipient has blocked the sender, so the system rejects the sending of the message, drop.
* **Success Postconditions:** A valid message is attached to the sender and to the recipient.
* **Failure Postconditions:** No message is created.
* **Relevant Business / Design Invariant or Rule:** A private message cannot be empty; a blocked user cannot send a private message to the person who blocked them.
* **Explicit Assumptions / Open Questions:**
  * **H1:** Does a user need to follow the recipient to send them a private message?
