# Reflection

## 1. The repository answers "is this email taken?" Why does the decision to refuse a duplicate belong in the service, and not in the repository or the controller?
The repository checks if an email already exists, but the service decides what to do with that information. The controller is responsible for handling the request and sending the right response.

## 2. Your rule runs on POST. What about PUT? Predict first. Then try it: PUT your test candidate (never someone else's) with the email jan@example.com. What happens, and how would you fix it?
I predicted that PUT would allow the duplicate email because I only added the check to POST. When I tried updating my test candidate with Jan's email, it gave me a 409 conflict so there is nothing to fix, or I would prompt the user to change their email because it's taken.

## 3. Why 409 Conflict, and not 400 Bad Request or 500 Internal Server Error?
I used 409 because the email already belongs to another candidate. A 400 would mean something is wrong with the request, and a 500 would mean something went wrong on the server.