# Consistency

## Deep slice A (create post)
None

## Deep slice B (follow a user)
None

## Deep slice C (Register user)
- added RegistrationService
- added AccountRepository
- added AuthenticationSystem
- added Session
- modified User
- links between Report and User, as the reporter and as the moderator
- link between ReportAction and User, as the moderator

### Detail
RegistrationService:
method: register(email, username, password)

AccountRepository:
- attrbutes: a list of all accounts and their number.
- methods: findByEmail(String email) and findByUsername(String username)

AuthenticationSystem:
method: createSession(account)

Session:
attribute: token, startDate

User: 
- method: save()
- attribute: role
