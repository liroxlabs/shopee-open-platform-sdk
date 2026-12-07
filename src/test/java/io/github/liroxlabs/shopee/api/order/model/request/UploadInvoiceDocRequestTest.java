package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.Charset;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.request.MultipartForm;

class UploadInvoiceDocRequestTest {

    private static final byte[] FILE = "PDF-CONTENT".getBytes(Charset.forName("UTF-8"));

    @Test
    void buildsMultipartWithFieldsAndFile() {
        UploadInvoiceDocRequest request = UploadInvoiceDocRequest.builder()
                .orderSn("201218V2Y6E59M")
                .fileType(1)
                .fileName("invoice.pdf")
                .fileBytes(FILE)
                .build();

        MultipartForm form = request.toMultipart();
        assertEquals("201218V2Y6E59M", form.getFields().get("order_sn"));
        assertEquals("1", form.getFields().get("file_type"));
        assertEquals("file", form.getFileFieldName());
        assertEquals("invoice.pdf", form.getFileName());
        assertEquals("application/pdf", form.getFileContentType());
        assertTrue(java.util.Arrays.equals(FILE, form.getFileBytes()));
    }

    @Test
    void rejectsFileTypeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> UploadInvoiceDocRequest.builder()
                .orderSn("SN").fileType(0).fileName("f").fileBytes(FILE).build());
        assertThrows(IllegalArgumentException.class, () -> UploadInvoiceDocRequest.builder()
                .orderSn("SN").fileType(5).fileName("f").fileBytes(FILE).build());
    }

    @Test
    void rejectsFileOver1Mb() {
        byte[] tooBig = new byte[1024 * 1024 + 1];
        assertThrows(IllegalArgumentException.class, () -> UploadInvoiceDocRequest.builder()
                .orderSn("SN").fileType(2).fileName("f").fileBytes(tooBig).build());
    }

    @Test
    void rejectsMissingFileBytes() {
        assertThrows(IllegalArgumentException.class, () -> UploadInvoiceDocRequest.builder()
                .orderSn("SN").fileType(1).fileName("f").build());
    }
}