package io.github.liroxlabs.shopee.api.chat.model.request;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileOutputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UploadVideoRequestTest {

    private static File temp(String suffix) throws java.io.IOException {
        File f = File.createTempFile("upv-test", suffix);
        f.deleteOnExit();
        FileOutputStream out = new FileOutputStream(f);
        out.write(new byte[] { 1, 2, 3 });
        out.close();
        return f;
    }

    @Test
    void buildsValidMp4() throws java.io.IOException {
        UploadVideoRequest req = UploadVideoRequest.builder()
                .filePath(temp(".mp4").getAbsolutePath()).build();
        req.toMultipart();
    }

    @Test
    void rejectsMissingPath() {
        assertThrows(IllegalArgumentException.class,
                () -> UploadVideoRequest.builder().build());
    }

    @Test
    void rejectsMissingFile() {
        assertThrows(io.github.liroxlabs.shopee.core.ShopeeApiException.class,
                () -> UploadVideoRequest.builder()
                        .filePath("/nonexistent/nope.mp4").build());
    }
}