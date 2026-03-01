# CS-320-Software-Testing-and-QA
JUnit-based software testing and quality assurance project demonstrating contact service validation, unit testing, and automated test design 


Summary
	While completing project one, I tested and put into application three core features and characteristics of a mobile application: the Contact Service, Task Service and Appointment Service. My approach consisted on focusing on the validation and functioning of the requirements using unit testing with JUnit. Each Service file was tested independently to make sure everything was running smoothly and correctly while in adherence with the specific requirements. 
	For the Contact Service class, testing verified object creations, updates, object creations and deletion behavior. They verified that contacts ID’s remained unshakable and that fields such as name, address and phone numbers followed the length required and the specific other requirements. 
	For Task Service, testing focused on rule/update operation validations. I implemented some tests to confirm that task descriptions followed the maximum character limits and that invalid user inputs trigged exceptions. Boundary testing was implemented for both valid and invalid limits. 
	The Appointment Service, test validated scheduling logic by making sure appointments could not be created with invalid or past dates. This is to enforce identifiers. They were tested independently using isolated unit test to reduce dependencies and facilitate debugging. 
Alignment With Software Requirements
	My approach was strongly based on the software requirements. Each requirement was directly connected to one or more test cases. Noon-null were validated using test that kept tract of exceptions when null values were passed. I also tested to check maximum character limits were met through boundary testing and unique ID inputs validated through duplicate insertion testing. 
Quality and effectiveness of JUnits Tests
	Coverage and behavioral validation were used to measure the effectiveness of the Junits test. High coverage showed that validation logic and update methods were used frequently. 
The report demonstrated that all public method of service were executed during the testing process, exceptions were triggered during invalid inputs and the validations were verified. Tests evaluated both scenarios; successful and failed scenarios confirming functionality and robust against incorrect data. 
Experience Writing Junit Test
Writing JUnits Tests enhanced my understanding of requirements driven developments. Creating test cases require careful analysis on expected behavior before implementation. With time, I learned to implement test alongside writing the program which in terms made debugging easier. 
Using annotation such as “@Test” helped organize development, while assertion methods invited precise use of verification outcomes. Writing test allowed cleaner codes structure to render outputs be testable. 
Ensuring Code efficiency
Code efficiency was implemented by testing only behaviors that were necessary and avoiding unnecessary and redundancies. Assertion supported successful execution without iterations and repeated checks.
Reflection
Working on this project I implemented caution with an analytical mindset. Acting as a developer and a tester demanded careful distinction between implementation and verification logic. This was a really important step because any small changes could cause a snowball effect and affect multiple behaviors. 
	To avoid any bias behavior during the testing process, I purposely created negative test scenarios to trigger exception, break functionality, null values invalid lengths and duplicate ID inputs to simulate real-word scenarios. 
	Having discipline in testing situations is critical for a well-functioning and longevity of a software quality. Shortcuts can leave the door open can introduce non apparent defects that can become expensive down the line. Comprehensive unit tests reduce the likeliness of future changes affecting existing functioning code. As a future software engineer, I plan to implement and incorporate the habits I learned while working on this project to support quality software
<img width="468" height="655" alt="image" src="https://github.com/user-attachments/assets/60e6ad96-3adb-4986-a81b-f57e73dd0177" />
