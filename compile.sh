mvn clean compile
mvn spring-boot:run

mvn clean
mvn spring-boot:run


# mvn clean
# mvn clean package


# mvn clean compile exec:java -Dexec.mainClass="com.example.GreetingApplication" -DskipTests


>run as administrator

netstat -ano | findstr :8080

taskkill /PID 9380 /F