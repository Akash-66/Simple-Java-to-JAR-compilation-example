# Simple-Java-to-JAR-compilation-example
Java Executable JAR Example: Demonstrates how to compile, package, and run Java applications using Maven/Gradle and the command line (javac/jar).


🚀 Building an Executable "Fat JAR" in IntelliJ IDEA
Follow these steps to package your application along with its dependencies (like Selenium) into a single, runnable file.

Step 1: Open Project Structure
Navigate to File > Project Structure (or use the shortcut Ctrl + Alt + Shift + S).

On the left sidebar, select Artifacts.

Step 2: Create a New JAR Artifact
Click the green plus (+) button at the top.

Select JAR > From modules with dependencies...

Main Class: Click the folder icon and select the class containing your public static void main(String[] args) method.

JAR files from libraries: Select "extract to the target JAR". This creates a "Fat JAR" by merging your logic and dependencies (Selenium, etc.) into one file.

Directory for META-INF/MANIFEST.MF: Ensure this points to your project's source root (typically src/main/resources or src).

Note: If prompted to overwrite an existing manifest, click OK.

Click OK.

Step 3: Configure Output Layout
In the Output Layout tab, verify that all your Maven/Project libraries are included in the list.

⚠️ Important – External Folders: Since your code looks for drivers in System.getProperty("user.dir") + "/Drivers", the Drivers folder should NOT be inside the JAR. It must remain as a physical folder in the same directory where your JAR file will be located.

Click Apply and then OK.

Step 4: Build the JAR
Go to the top menu bar: Build > Build Artifacts...

A small popup will appear; select your JAR (e.g., JarExampleTesting:jar) and click Build.

Once finished, your JAR will be located in the out/artifacts/ folder of your project.

🏃 How to Run
To run your newly created JAR, open your terminal/command prompt, navigate to the output folder, and use:

Bash -> java -jar YourFileName.jar
Note: Ensure your /Drivers folder is in the same directory as the .jar file before running, otherwise Selenium will be unable to locate the browser drivers.