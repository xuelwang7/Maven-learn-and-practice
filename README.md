# Maven-learn-and-practice (maven-learn-and-practice)

Project for interns and entry level hires to get onboarded with simple Maven usage.

See [java-maven-slideshow.html](java-maven-slideshow.html) here in the project to review the slides!

# Assignment

1. First, let's try building the project through maven, including having it run the tests. Do you remember the command?
   If not, review the slides!
    - You should see a large output that ends in something like this if you've done it right:
       ```
       INFO] Results:
       [INFO] 
       [INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
       [INFO] 
       [INFO] 
       [INFO] --- jacoco:0.8.14:report (report) @ maven-learn-and-practice-webapp ---
       [INFO] Loading execution data file /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/jacoco.exec
       [INFO] Analyzed bundle 'Maven-learn-and-practice Web Service' with 3 classes
       [INFO] 
       [INFO] --- jar:3.4.2:jar (default-jar) @ maven-learn-and-practice-webapp ---
       [INFO] Building jar: /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp.jar
       [INFO] 
       [INFO] --- source:3.3.1:jar-no-fork (attach-sources) @ maven-learn-and-practice-webapp ---
       [INFO] Building jar: /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp-sources.jar
       [INFO] 
       [INFO] --- spring-boot:4.0.6:repackage (repackage) @ maven-learn-and-practice-webapp ---
       [INFO] Replacing main artifact /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
       [INFO] The original artifact has been renamed to /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp.jar.original
       [INFO] 
       [INFO] --- install:3.1.4:install (default-install) @ maven-learn-and-practice-webapp ---
       [INFO] Installing /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/pom.xml to /Users/parkerhg/.m2/repository/org/familysearch/maven-learn-and-practice/maven-learn-and-practice-webapp/1.0-SNAPSHOT/maven-learn-and-practice-webapp-1.0-SNAPSHOT.pom
       [INFO] Installing /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp.jar to /Users/parkerhg/.m2/repository/org/familysearch/maven-learn-and-practice/maven-learn-and-practice-webapp/1.0-SNAPSHOT/maven-learn-and-practice-webapp-1.0-SNAPSHOT.jar
       [INFO] Installing /Users/parkerhg/dev/Learning/maven-learn-and-practice/webapp/target/maven-learn-and-practice-webapp-sources.jar to /Users/parkerhg/.m2/repository/org/familysearch/maven-learn-and-practice/maven-learn-and-practice-webapp/1.0-SNAPSHOT/maven-learn-and-practice-webapp-1.0-SNAPSHOT-sources.jar
       [INFO] ------------------------------------------------------------------------
       [INFO] Reactor Summary for Maven-learn-and-practice 1.0-SNAPSHOT:
       [INFO] 
       [INFO] Maven-learn-and-practice ........................... SUCCESS [  0.823 s]
       [INFO] Maven-learn-and-practice Acceptance Tests .......... SUCCESS [  3.450 s]
       [INFO] Maven-learn-and-practice Web Service ............... SUCCESS [  6.484 s]
       [INFO] ------------------------------------------------------------------------
       [INFO] BUILD SUCCESS
       [INFO] ------------------------------------------------------------------------
       [INFO] Total time:  11.286 s
       [INFO] Finished at: 2026-05-06T13:27:29-06:00
       [INFO] ------------------------------------------------------------------------
       ```

2. Next, let's run the project locally. You can do that either through the commandline or through IntelliJ, instructions
   below. I recommend learning both because some teams have their projects set up such that it needs to be done one way
   or the other.
    - To run the project via the commandline run the following command from the `webapp` directory:
      ```mvn spring-boot:run ```. You'll know it worked when it logs "Started application in ... seconds" and pauses.
      Stop it by doing `ctrl+c` like any other longrunning Commandline app
    - To run the project via IntelliJ:
        - First you'll first need IntelliJ to sync up with our maven configuration. Near the top of IntelliJ's right
          sidebar you should see a slanted 'M', that hovering over says "Maven". Click it and you'll see IntelliJ's
          Maven window. Find the "Sync all maven projects" button that looks like a refresh symbol and click it to have
          IntelliJ parse our POMs.
        - Now you can run the application. On the right side of IntelliJ's top bar, you should see a dropdown menu next
          to a green arrow and bug. These are the run configurations for this project. Select the dropdown, select
          `Application`, then run it with the green arrow.
        - Stop the application by selecting the red box near the green arrow and bug.
3. For your final task, we want to update one of our dependencies (called Enunciate) to the latest version. 
   - See if you can find our project's Enunciate version in our root pom.xml file. Make note of the version number. It's set to variable, you should be able to find two places where it's used.
   - One of those places has Enunciate's "artifact id"; we'll want that when we search for the latest version.
   - To find the latest version in FamilySearch's Artifactory, go to your [Okta home page](https://fsdpt.okta.com/app/UserHome), you should see "Artifactory" with an image "JFrog Artifactory". Go there. If you need to login to okta, it should be your engineering tools login.
   - In Artifactory, paste in the search bar Enunciate's artifact id, you should see an option for `com.webcohesion.enunciate`. That's the one we want! 
   - Update our `pom.xml` with the latest version
   - Now, run the maven command that lets us see all our dependencies in a tree (it's in the slides if you need it). You should see Enunciate on the updated version now. Yay! Normally in a project after updating dependencies, you'd also want to build, run the project, and run any tests to make sure nothing broke. 

# Other optional resources

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
