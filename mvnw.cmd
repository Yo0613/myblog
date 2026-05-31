@echo off
set "JAVA_HOME=C:\Program Files\Zulu\zulu-17"
set "MAVEN_PROJECTBASEDIR=%~dp0"
set "MAVEN_CMD_LINE_ARGS=%*"
"%JAVA_HOME%\bin\java.exe" -classpath "%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %MAVEN_CMD_LINE_ARGS%
