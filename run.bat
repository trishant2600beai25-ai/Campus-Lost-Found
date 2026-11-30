@echo off
cd /d "%~dp0"
echo Starting Campus Lost and Found Registry...
mvn org.codehaus.mojo:exec-maven-plugin:3.3.0:java -Dexec.mainClass="com.campus.registry.Main"
pause
