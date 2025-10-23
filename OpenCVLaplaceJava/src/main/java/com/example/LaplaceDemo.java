package com.example;

import org.bytedeco.opencv.global.opencv_imgcodecs;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_java;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_highgui;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Size;

public class LaplaceDemo {
    public static void main(String[] args) {
        // bytedeco platform loads natives automatically on first use

        String imageName = (args.length > 0) ? args[0] : "lena.jpg";

        Mat src = opencv_imgcodecs.imread(imageName, opencv_imgcodecs.IMREAD_COLOR);
        if (src == null || src.empty()) {
            System.out.println("Görsel açılamadı: " + imageName);
            System.out.println("Kullanım: mvn -q exec:java -Dexec.args=\"<image>\" (varsayılan lena.jpg)");
            return;
        }

        // Gaussian blur for denoising
        Mat blurred = new Mat();
        opencv_imgproc.GaussianBlur(src, blurred, new Size(3, 3), 0);

        // Convert to grayscale
        Mat gray = new Mat();
        opencv_imgproc.cvtColor(blurred, gray, opencv_imgproc.COLOR_BGR2GRAY);

        // Laplacian with 16-bit depth, kernel size 3
        Mat lap16S = new Mat();
        opencv_imgproc.Laplacian(gray, lap16S, opencv_core.CV_16S, 3, 1, 0, opencv_core.BORDER_DEFAULT);

        // Convert scale abs to 8-bit
        Mat absDst = new Mat();
        opencv_core.convertScaleAbs(lap16S, absDst);

        // Show and save
        opencv_highgui.imshow("Laplace Demo", absDst);
        opencv_highgui.waitKey(0);

        opencv_imgcodecs.imwrite("laplace_output.png", absDst);
    }
}


