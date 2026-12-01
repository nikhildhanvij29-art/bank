# Use Java 21 with Tomcat 10.1
FROM tomcat:10.1-jdk21-temurin

# Remove default Tomcat applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy Banking Application WAR file
COPY target/bank.war /usr/local/tomcat/webapps/ROOT.war

# Tomcat application port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
