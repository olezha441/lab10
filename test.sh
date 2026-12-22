set -ex
java -m jdk.compiler/com.sun.tools.javac.Main -d out RoundTrip.java
java -cp out RoundTrip generate
java -m jdk.compiler/com.sun.tools.javac.Main -d out src/*.java Main.java
echo "Compilation OK"
java -cp out Main
java -cp out RoundTrip reverse
