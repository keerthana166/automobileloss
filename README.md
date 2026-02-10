# automobileloss

Steps to Run the Application
Prerequisites
Ensure the following software is installed:
Java JDK 8 or above
Eclipse IDE
Maven (Configured in Eclipse)
Git (Optional)

Step 1: Install and Configure Java
Install Java JDK (Version 8 or above)
Set Java Environment Variable (JAVA_HOME)
Verify installation by running:
java -version
javac -version

Step 2: Clone or Download Project
Clone using Git:
git clone <repository-url>
OR
Download project ZIP and extract it.

Step 3: Import Project into Eclipse
Open Eclipse IDE
Click File → Import
Select Maven → Existing Maven Projects
Click Next
Browse and select the project folder
Click Finish

Step 4: Update Maven Dependencies
Right click project
Select Maven → Update Project
Click OK

Step 5: Add FNOL Input PDF
Place FNOL PDF file inside project folder
Example:
SampleFNOL/fnol.pdf
Ensure file name matches the name used in code

Step 6: Build the Project
Right click project
Click Build Project
Ensure no compilation errors

Step 7: Run Java Application
Open main Java class
Right click file
Select:
Run As → Java Application

Step 8: Output
Application reads FNOL PDF
Extracts required details
Generates JSON output file in project directory

Technologies Used
Java
Maven
Eclipse IDE
Apache PDFBox (For PDF extraction)
JSON Writer
