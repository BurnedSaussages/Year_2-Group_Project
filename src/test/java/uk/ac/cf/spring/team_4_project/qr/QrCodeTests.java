package uk.ac.cf.spring.team_4_project.qr;

import com.google.zxing.WriterException;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class QrCodeTests {
    @Test
    public void QrCodeGeneratesWithValidInputs() throws WriterException, IOException {
        // Given
        final String converted_text = "Testing";
        final int height = 250;
        final int width = 250;

        // When
        byte[] result = QrCode.getQRCodeImage(converted_text, width, height);

        // Then
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    public void qrCodeShouldGenerateWithZeroSize() throws WriterException, IOException {
        // Given
        final String converted_text = "Testing";
        final int height = 0;
        final int width = 0;

        // When
        byte[] result = QrCode.getQRCodeImage(converted_text, width, height);

        // Then
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    public void qrCodeGeneratesWithLargeSize() throws WriterException, IOException{
        // Given
        final String converted_text = "Testing";
        final int height = 2500;
        final int width = 2500;

        // When
        byte[] result = QrCode.getQRCodeImage(converted_text, width, height);

        // Then
        assertNotNull(result);
        assertTrue(result.length > 0);
    }
}
