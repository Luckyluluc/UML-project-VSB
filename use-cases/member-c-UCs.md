# Member C

## Use cases

### I. Review reports (moderation)

* **goal:** Judge whether reports have a basis or not, extension of Taking action  
* **primary actor:** Moderator  
* **supporting actors:** Registered users  
* **system boundary:** Moderation  
* **trigger:** registered users reports content  
* **precondition:** a moderator is connected, at least one report have been filled  
* **main success scenario:**   
   1. moderator opens the report  
   2. system displays the report  
   3. moderator determines the report is based and marks it for action  
   4. system hands the report to the action team  
* **alternative scenario:**  
   1. branches off at 2: moderator determines the report is NOT based and marks it as resolved  
   2. system archives the report  
* **success postconditions:** report marked for action  
* **failure postconditions:** report marked as resolved   
* **assumptions/open questions:** Moderation team split in two: review and action.

### II. Register (developed in deep slice)

* **goal:** create an account for a guest user  
* **primary actor:** guest user  
* **supporting actors:** Authentication System  
* **system boundary:** Authentication & Account  
* **trigger:** guest user has clicked register button  
* **main success scenario:**   
   1. guest user clicks register button  
   2. system displays the registration form  
   3. guest user enters an email address, password and username  
   4. system validates whether the password is strong and if email is not already registered  
   5. guest user submits the form  
   6. system creates the account  
* **alternative scenario:**   
  * branch 1 at step 4: system rejects the password as too weak, return to step 3  
  * branch 2 at step 4: system rejects the email as it is already in use, return to step 3  
  * branch 3 at step 4: system rejects the username at it is already taken, return to step 3  
* **success postconditions:** registered user is connected directly to his account  
* **failure postconditions:** nothing  
* **assumptions/open questions:**   
  * no email verification  
  * a username is asked 