@echo off
echo Starting Healthcare Application...

cd /d "c:\Users\dshyamjo\OneDrive - Capgemini\Desktop\GenAi\healthcare-appointment-system"

echo Compiling Java files...
javac -cp "target\classes" -d "target\classes" src\main\java\com\healthcare\appointment\controller\TestController.java
javac -cp "target\classes" -d "target\classes" src\main\java\com\healthcare\appointment\controller\SimpleBillController.java

echo Starting application...
java -cp "target\classes" com.healthcare.appointment.HealthcareAppointmentApplication

pause