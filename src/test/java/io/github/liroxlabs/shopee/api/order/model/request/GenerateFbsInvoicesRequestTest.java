package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class GenerateFbsInvoicesRequestTest {

    @Test
    void serializesPayload() {
        GenerateFbsInvoicesRequest request = GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240101L)
                        .end(20240131L)
                        .documentType(1)
                        .fileType(3)
                        .cnpj("00.000.000/0000-00")
                        .build())
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"batch_download\":{\"start\":20240101,\"end\":20240131,\"document_type\":1,"
                        + "\"file_type\":3,\"cnpj\":\"00.000.000/0000-00\"}}",
                json);
    }

    @Test
    void omitsNullDocumentStatus() {
        GenerateFbsInvoicesRequest request = GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240101L)
                        .end(20240131L)
                        .documentType(7)
                        .fileType(1)
                        .cnpj("00.000.000/0000-00")
                        .build())
                .build();
        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"batch_download\":{\"start\":20240101,\"end\":20240131,\"document_type\":7,"
                        + "\"file_type\":1,\"cnpj\":\"00.000.000/0000-00\"}}",
                json);
    }

    @Test
    void rejectsMissingBatchDownload() {
        assertThrows(IllegalArgumentException.class,
                () -> GenerateFbsInvoicesRequest.builder().build());
    }

    @Test
    void rejectsInvertedDateRange() {
        assertThrows(IllegalArgumentException.class, () -> GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240131L).end(20240101L)
                        .documentType(1).fileType(1).cnpj("CNPJ").build())
                .build());
    }

    @Test
    void rejectsInvalidDocumentType() {
        assertThrows(IllegalArgumentException.class, () -> GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240101L).end(20240131L)
                        .documentType(14).fileType(1).cnpj("CNPJ").build())
                .build());
    }

    @Test
    void rejectsMissingCnpj() {
        assertThrows(IllegalArgumentException.class, () -> GenerateFbsInvoicesRequest.builder()
                .batchDownload(FbsBatchDownload.builder()
                        .start(20240101L).end(20240131L).documentType(1).fileType(1).build())
                .build());
    }
}