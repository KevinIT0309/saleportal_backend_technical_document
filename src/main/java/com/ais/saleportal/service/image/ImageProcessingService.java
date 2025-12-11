package com.ais.saleportal.service.image;

import io.vavr.control.Try;
import org.imgscalr.Scalr;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;

@Service
public class ImageProcessingService {

   public Try<BufferedImage> resizeImage(BufferedImage originalImage, int targetSize) {
      return Try.of(() -> Scalr.resize(originalImage, targetSize));

   }

}
