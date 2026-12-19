# CS 320 | Software Testing, Automation, and Quality Assurance

I built a Java contact service that stores contacts in memory. One question shaped how I tested it. If someone makes a mistake while editing a contact, what happens to the information they already saved?

## Portfolio files

- **Project One** includes [Contact.java](Contact.java) and [ContactService.java](ContactService.java), along with their JUnit tests in [ContactTest.java](ContactTest.java) and [ContactServiceTest.java](ContactServiceTest.java).
- **Project Two** is my [summary and reflections report](<CS 320 Project Two Summary and Reflections.docx>). It covers how I tested the contact, task, and appointment services.

## How can I ensure that my code, program, or software is functional and secure?

If I accidentally leave a digit off a phone number, I expect my old number to still be there when I go back to fix it. That’s why I checked the stored contact after a rejected update. A test that only checked for an exception could pass even if the program had already overwritten the original number.

I would rerun those tests whenever I changed the code. For a shared application, I’d also check who is allowed to view or edit each contact. A phone number can be perfectly valid and still come from someone who has no business changing that record. I’d add a test where one user tries to edit another user’s contact and verify that the request fails and the record stays intact.

## How do I interpret user needs and incorporate them into a program?

I take a requirement and come up with an example that a user could check. The customer wanted a phone number with exactly ten digits. One example I used was `0123456789`. Storing it as a number would lose the first zero, so I kept it as a string and checked that all ten characters were digits. That example gave me a simple way to verify that the user would get back exactly what they entered.

## How do I approach designing software?

I start by thinking about what can change and what needs to stay the same. Someone might change their last name, phone number, and address, but I still need a reliable way to find that person. I made the contact ID permanent for the life of the contact and used it as the key in a map.

I put the rules for individual fields in `Contact` and gave `ContactService` responsibility for managing the collection. That split helped me decide how to test each class. I could check a name’s length with one contact, but I needed two contacts to show that deleting one left the other alone.
