# The Clinic Wait Time Project, Part 1

**The scenario:** A community health clinic needs a way for patients to check wait times before coming in. That’s all you’ve been told.

## Deliverable 1:A Problem Brief (one page max)

* Who are the users? Be specific. 
  * Patients, yes — but which patients? -Patients registered with the clinic.
  * What about staff? - Who else touches this?
    * How many doctors are there ?
    * Is there a minimum duration time for an appointment?
    * What happens if an appointment is cancelled?
    * Is each patient assigned to a doctor?
    * Doctors - they signal when available
    * Doctors should log in with their registration number and just click a button
    * When does the clinic open
  * a PostgreSQL database with a single table with columns: Identifier, RegistrationNumber, Type, Name, Available
    * identifier = table primary key, integer
    * RegistrationNumber = a String max 60 characters representing either a patient or a doctor registration number with the clinic
    * Type = String populated from an enum with values: DOCTOR and PATIENT
    * Name = Doctor or Patient Name
    * Available = only for doctors, set to true when available, false when with a patient
* What do they actually need? Not “a wait time checker.” What outcome are they hoping for?
  * A simple page for doctors to click a button when available -> will set the field for their record on the database to true 
  * Patients should see a simple webpage displaying an estimated time until a doctor is available
  * When the clinic opens, the default timer is 0 minutes, 0 seconds
  * When the last doctor signals that he has taken a patient, the timer becomes 30:00 mins and starts decreasing second by second. 
  * If a doctor signals that he is available the  timer resets to 0
  * If all doctors are busy more than 30 minutes, and time reaches zero, the timer resets to 30:00
* What does a great solution feel like to use? Describe the experience, not the features.
  * Users should be able to log in, and be displayed with a timer showing estimated time until a doctor ia available. 
* What are the real constraints? Think budget, technical skill at the clinic, patient access to devices, privacy requirements.
  * should be available only to patients and doctors registered with the clinic
  * should a simple web application with a login form
  * there should be a simple database with one table
  * patients should log in using their patient recording number

## Deliverable 2: A Delegation Plan

Map the build to the six toolkit capabilities. For each one, decide which AI collaboration mode fits best: 

* **Automation** (AI does it, you check),
* **Augmentation** (you and AI work it together), 
* or **Agency** (AI operates with latitude inside boundaries you set). 

Make a simple table — six rows, one per capability.

| Capability     | Responsible |
|----------------|-------------|
| Empathy        | human       |
| Design         | human + AI  |
| Achitecture    | human + AI  |
| Implementation | human + AI  |
| Judgement      | human       |
| Shipping       | human + AI  |

## Deliverable 3: Acceptance Tests

Write five to seven statements that define “done.” Each must be concrete enough that a stranger could tell you whether the finished product passes or fails.

1. Log in must work for both doctors and patients.
2. Patient should see the timer.
3. Doctor should see the page with the "Available" button.
4. A patient with a basic smartphone can find the current wait time in under 30 seconds after sending the registration number.


E.g.
Good: “A patient with a basic smartphone can find the current wait time in under 30 seconds without creating an account.”
Bad: “The system is easy to use.”

## Lesson reflection

Where did you spend most of your time across the six capabilities on a past project? 
Where should you have spent more?
If implementation became effectively free tomorrow, where would your value as a builder come from?
