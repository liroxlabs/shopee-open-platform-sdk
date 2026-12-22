package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileOutputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UploadImageRequestTest {

    private static File temp(String suffix) throws java.io.IOException {
        File f = File.createTempFile("up-test", suffix);
        f.deleteOnExit();
        FileOutputStream out = new FileOutputStream(f);
        out.write(new byte[] { 1, 2, 3 });
        out.close();
        return f;
    }

    @Test
    void buildsValidPng() throws java.io.IOException {
        UploadImageRequest req = UploadImageRequest.builder()
                .filePath(temp(".png").getAbsolutePath()).build();
        req.toMultipart();
    }

    @Test
    void rejectsUnsupportedExtension() throws java.io.IOException {
        assertThrows(IllegalArgumentException.class,
                () -> UploadImageRequest.builder()
                        .filePath(temp(".bmp").getAbsolutePath()).build());
    }

    @Test
    void rejectsMissingPath() {
        assertThrows(IllegalArgumentException.class,
                () -> UploadImageRequest.builder().build());
    }

    @Test
    void rejectsMissingFile() {
        assertThrows(io.github.liroxlabs.shopee.core.ShopeeApiException.class,
                () -> UploadImageRequest.builder()
                        .filePath("/nonexistent/nope.png").build());
    }
}