package uk.ac.cf.spring.team_4_project.ReadQR;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.clockInOut.ClockInOutService;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;
@RequiredArgsConstructor
@Controller
public class CameraController {
    private byte iterator = 1;
    private final ClockInOutService clockInOutService;

    @PostMapping("/staff/scannedQR")
    public ModelAndView cameraPhoto(@RequestParam("image_data") String imageData) throws IOException, NotFoundException {
        try { //-https://simplesolution.dev/spring-boot-read-and-decode-qr-code-image-file/
//            System.out.println(imageData);
            String base64Image = imageData.split(",")[1]; //separates import of data url into just image data
            byte[] decodedBytes = Base64.getDecoder().decode(base64Image); //turns data into byte array
            BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(decodedBytes)); // turns the byte data into an image
            BufferedImageLuminanceSource luminanceSource = new BufferedImageLuminanceSource(bufferedImage);
            HybridBinarizer hybridBinarizer = new HybridBinarizer(luminanceSource);
            BinaryBitmap binaryBitmap = new BinaryBitmap(hybridBinarizer); // creates binary bitmap from the data
            MultiFormatReader multiFormatReader = new MultiFormatReader(); // creates a zxing qr code / barcode reader
            Result result = multiFormatReader.decode(binaryBitmap); // grabs the result
            ResponseEntity<String> response = ResponseEntity.ok(result.getText());
            String text = response.getBody();
            System.out.println(text);
            String throwError = clockInOutService.clockControl(text);
            if (throwError.equals("bad credentials")) {
                throw new IOException();
            }
            this.iterator = 0;
            iterator++;
            return new ModelAndView("ReadQR/confirmQR").addObject("success","Successful Scan");
        } catch (NotFoundException e) { // if qr code is not found
            return new ModelAndView("ReadQR/confirmQR").addObject("success","No QR Code found");
        } catch (IOException e) { // there is an error in the code
            return new ModelAndView("ReadQR/confirmQR").addObject("success","Error processing image");
        }
    }
    @PostMapping("/staff/scannedQRAjax")
    public ModelAndView ajax(@RequestParam("image_data") String imageData) throws IOException, NotFoundException {
        try { //-https://simplesolution.dev/spring-boot-read-and-decode-qr-code-image-file/
//            System.out.println(imageData);
            String base64Image = imageData.split(",")[1]; //separates import of data url into just image data
            byte[] decodedBytes = Base64.getDecoder().decode(base64Image); //turns data into byte array
            BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(decodedBytes)); // turns the byte data into an image
            BufferedImageLuminanceSource luminanceSource = new BufferedImageLuminanceSource(bufferedImage);
            HybridBinarizer hybridBinarizer = new HybridBinarizer(luminanceSource);
            BinaryBitmap binaryBitmap = new BinaryBitmap(hybridBinarizer); // creates binary bitmap from the data
            MultiFormatReader multiFormatReader = new MultiFormatReader(); // creates a zxing qr code / barcode reader
            Result result = multiFormatReader.decode(binaryBitmap); // grabs the result
            ResponseEntity<String> response = ResponseEntity.ok(result.getText());
            String text = response.getBody();
            System.out.println(text);
            return new ModelAndView("ReadQR/confirmQR").addObject("success","Successful Scan");
        } catch (NotFoundException e) { // if qr code is not found
            return new ModelAndView("ReadQR/confirmQR").addObject("success","No QR Code found");
        } catch (IOException e) { // there is an error in the code
            return new ModelAndView("ReadQR/confirmQR").addObject("success","Error processing image");
        }
    }

    @GetMapping("/staff/scanQR")
    public ModelAndView video () {
        return new ModelAndView("/ReadQR/video");
    }

}
