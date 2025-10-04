FROM tomcat:10.1-jdk17-temurin
COPY ch09_ex1_download.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
