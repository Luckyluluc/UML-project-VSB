# Consistency

## Deep slice A (create post)
None

## Deep slice B (Send private message)
None

## Deep slice C (Register user)
- added RegistrationService
- added AccountRepository
- added AuthenticationSystem
- modified User

RegistrationService: added register(email, username, password) method

AccountRepository:
- attrbutes: a list of all accounts and the number of them.
- methods: findByEmail(String email) and findByUsername(String username)

AuthenticationSystem: added createSession(account) method

User: added save(account) method 
