# The Clinic Wait Time Project, Part 2

## Step 1: Write the product requirement

One paragraph. Take the user need from your problem brief and scope it into something measurable. Every adjective should be a decision you can defend. If you write “fast,” write how fast. If you write “simple,” describe what simple means for a patient checking from a phone in a parking lot.


Patient should be able to open a web page, introduce their registration number and be redirected to a page displaying a timer. 
The page should load in less than 10 seconds.

## Step 2: Write the technical spec

Half a page. Describe what gets built and how it’s structured. Name the pieces. Name how they talk to each other. Use AI in augmentation mode here: share your product requirement, ask it to propose a technical approach, then push back on anything that doesn’t fit your constraints.

- A Spring Boot Web application connecting to a PostgreSQL database with a single table, with columns: Identifier, RegistrationNumber, Type, Name, Available
  * identifier = table primary key, integer
  * RegistrationNumber = a String max 60 characters representing either a patient or a doctor registration number with the clinic
  * Type = String populated from an enum with values: DOCTOR and PATIENT
  * Name = Doctor or Patient Name
  * Available = only for doctors, set to true when available, false when with a patient
- Authentication should require the patient/doctor registration number
- Doctors should be redirected to a page with an "Available" button, that becomes "Not-Available" when clicked and submits a request to the web application to update the "Available" column for that doctor to 'false'.
- a service checks the table constantly and decides the timer value

## Step 3: Tighten your tests

Revisit your acceptance tests from the previous lesson. Rewrite them so each one is something code could pass or fail. Add at least two edge cases: what happens when the clinic is closed, when there’s no data, when the wait time is zero.

1. Log in must work for both doctors and patients.
2. Patient should see the timer.
3. Doctor should see the page with the "Available" button.
4. A patient with a basic smartphone can find the current wait time in under 10 seconds after sending the registration number.
5. When the clinic is closed, log in for doctors and patients is suspended
6. When the timer is 00:00, but no doctor is available the timer resets to 30:00

## Step 4: Write your AI prompts and build

Write the instructions that turn your spec into working code. Include your constraints, your stack choices, and your tests. Build the first version.

Create a Spring Boot Java app with a PostgreSQL driver, using thymeleaf. Configure Spring Security with a custom login module, that uses a single string to authenticate the user, and based on it, should give it access to the specifc page. 

* Spring Boot
* PostgreSQL driver
* JDBC Authentication management
* Embedded Tomcat
* Thymeleaf for the UI
* Tests
  * doctors log in -> doctor.html view should be shown
  * patients logs in -> wait_time.html view should be shown

## Step 5: Demo it

Find a partner. They play a clinic patient — they’ve got a sick kid and ten minutes. Hand them your build and watch them use it. Don’t explain anything. Don’t help.

Did the tests pass? Is the patient satisfied? If those answers don’t match, which link in the chain would you go back to?


## User testing the Clinic project

Put your build in front of a partner playing a patient or clinic admin — don’t explain, don’t help. Watch where they get confused, what they ignore, and what they wanted that you never built. Write down three things you’d change and which lens each falls under.

## Lesson reflection

Which of the five lenses do you naturally apply, and which do you have to remind yourself to check?

When AI produces something that isn’t good enough, what’s your instinct: fix it yourself, or describe it better?
