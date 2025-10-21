@echo off
echo Compiling Bill-related classes...

set CLASSPATH=target\classes;%USERPROFILE%\.m2\repository\org\springframework\boot\spring-boot-starter-web\3.2.0\*;%USERPROFILE%\.m2\repository\org\springframework\boot\spring-boot-starter-data-mongodb\3.2.0\*;%USERPROFILE%\.m2\repository\org\springframework\data\spring-data-mongodb\4.2.0\*;%USERPROFILE%\.m2\repository\org\springframework\spring-web\6.1.1\*;%USERPROFILE%\.m2\repository\org\springframework\spring-webmvc\6.1.1\*;%USERPROFILE%\.m2\repository\org\springframework\spring-context\6.1.1\*;%USERPROFILE%\.m2\repository\org\springframework\spring-beans\6.1.1\*;%USERPROFILE%\.m2\repository\org\springframework\spring-core\6.1.1\*;%USERPROFILE%\.m2\repository\org\springframework\boot\spring-boot-starter-security\3.2.0\*

javac -cp "%CLASSPATH%" -d target\classes src\main\java\com\healthcare\appointment\model\Bill.java
javac -cp "%CLASSPATH%" -d target\classes src\main\java\com\healthcare\appointment\repository\BillRepository.java
javac -cp "%CLASSPATH%" -d target\classes src\main\java\com\healthcare\appointment\service\BillService.java
javac -cp "%CLASSPATH%" -d target\classes src\main\java\com\healthcare\appointment\service\impl\BillServiceImpl.java
javac -cp "%CLASSPATH%" -d target\classes src\main\java\com\healthcare\appointment\controller\BillController.java

echo Compilation complete!
pause