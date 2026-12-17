# Reflection

## 1. The repository answers "is this email taken?" Why does the decision to refuse a duplicate belong in the service, and not in the repository or the controller?
The repository checks if an email already exists, but the service decides what to do with that information. The controller is responsible for handling the request and sending the right response.

## 2. Your rule runs on POST. What about PUT? Predict first. Then try it: PUT your test candidate (never someone else's) with the email jan@example.com. What happens, and how would you fix it?
I predicted that PUT would allow the duplicate email because I only added the check to POST. When I tried updating my test candidate with Jan's email, it went through and gave the same email to the test candidate. To fix this, I would add a duplicate-email check to the update method while making sure candidates can still keep their own email address.

## 3. Why 409 Conflict, and not 400 Bad Request or 500 Internal Server Error?
I used 409 because the email already belongs to another candidate. A 400 would mean something is wrong with the request, and a 500 would mean something went wrong on the server.

## 4. You now have three GET endpoints in your controller: get all, get by ID, and search by name (and maybe search by email). How does Spring know which method to call when a request comes in? (Hint: look at the URL patterns, are any of them ambiguous?)
Spring looks at the HTTP method and URL pattern to decide which controller method to call. Each endpoint has a different URL so Spring can tell them apart.

## 5. In the search by name endpoint, what would happen if a candidate's name is null in the database? How could you prevent a crash?
If a candidate's name is null, the search could cause problems depending on how the database handles it. To prevent issues, I could make sure candidate names cannot be null by using validation or a NOT NULL database constraint.

## 6. Can you think of a situation where you'd want to add an endpoint to the controller but wouldn't need to add a new method to the service?
Something I could do is if I wanted to return all candidates in a different format, I could add another controller endpoint that calls the existing getAllCandidates() service method. I wouldn't need a new service method because the existing one already gets the candidates.