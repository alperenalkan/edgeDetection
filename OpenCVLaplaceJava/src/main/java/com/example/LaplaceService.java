package com.example;

import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.global.opencv_highgui;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Size;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class LaplaceService {
    public Path process(byte[] imageBytes, String originalName) throws IOException {
        Path tempDir = Files.createTempDirectory("laplace-");
        String ext = (originalName != null && originalName.contains(".")) ? originalName.substring(originalName.lastIndexOf('.')) : ".png";
        Path inputPath = tempDir.resolve("input" + ext);
        Path outputPath = tempDir.resolve("output.png");
        Files.write(inputPath, imageBytes);

        Mat src = opencv_imgcodecs.imread(inputPath.toString(), opencv_imgcodecs.IMREAD_COLOR);
        if (src == null || src.empty()) {
            throw new IOException("Görsel okunamadı");
        }

        Mat blurred = new Mat();
        opencv_imgproc.GaussianBlur(src, blurred, new Size(3, 3), 0);

        Mat gray = new Mat();
        opencv_imgproc.cvtColor(blurred, gray, opencv_imgproc.COLOR_BGR2GRAY);

        Mat lap16S = new Mat();
        opencv_imgproc.Laplacian(gray, lap16S, opencv_core.CV_16S, 3, 1, 0, opencv_core.BORDER_DEFAULT);

        Mat absDst = new Mat();
        opencv_core.convertScaleAbs(lap16S, absDst);

        opencv_imgcodecs.imwrite(outputPath.toString(), absDst);
        return outputPath;
    }
}


