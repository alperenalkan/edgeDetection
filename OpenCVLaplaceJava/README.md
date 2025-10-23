# OpenCV Laplace Demo (Java)

This Maven project demonstrates Laplace edge detection using OpenCV via the bytedeco `opencv-platform` bundle (bundled native binaries).

## Prerequisites
- Java 17+
- Maven 3.8+

## Run
```bash
mvn -q clean package
mvn -q exec:java -Dexec.mainClass=com.example.LaplaceDemo
# With a custom image path
mvn -q exec:java -Dexec.mainClass=com.example.LaplaceDemo -Dexec.args="path/to/image.jpg"
```

The result is shown in a window titled "Laplace Demo" and saved as `laplace_output.png` in the project root.

## Notes
- The dependency `org.bytedeco:opencv-platform` includes prebuilt natives for Windows/macOS/Linux.
- If you prefer classic OpenCV Java bindings, you need to manage `opencv_java*.dll` and `-Djava.library.path` manually.
