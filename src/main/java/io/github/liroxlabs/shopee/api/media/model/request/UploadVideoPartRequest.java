package io.github.liroxlabs.shopee.api.media.model.request;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.request.MultipartForm;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Request of {@code v2.media.upload_video_part}
 * ({@code POST /api/v2/media/upload_video_part}, multipart/form-data):
 * uploads one part (chunk) of the video being uploaded.
 *
 * <p>Part size must be exactly the {@code part_size} returned by
 * {@code v2.media.init_video_upload}, except the last part of the file.
 * This is a <b>public</b> endpoint (partner-level).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString(exclude = "partContentBytes")
@EqualsAndHashCode(exclude = "partContentBytes")
public class UploadVideoPartRequest {

    /** The unique ID of the upload task (from v2.media.init_video_upload). Required. */
    private String videoUploadId;

    /** The sequence number of this part, starting from 0. Required. */
    private Integer partSeq;

    /** The MD5 checksum of this part (hex string, 32 chars). Required. */
    private String partMd5;

    /** The file name of the part (defaults to the file name in {@code partContentPath}). */
    private String partFileName;

    /** Absolute path of the part file (alternative to {@code partContentBytes}). */
    private String partContentPath;

    /** In-memory part bytes (alternative to {@code partContentPath}). */
    private byte[] partContentBytes;

    private UploadVideoPartRequest(
            String videoUploadId,
            Integer partSeq,
            String partMd5,
            String partFileName,
            String partContentPath,
            byte[] partContentBytes) {
        this.videoUploadId = videoUploadId;
        this.partSeq = partSeq;
        this.partMd5 = partMd5;
        this.partFileName = partFileName;
        this.partContentPath = partContentPath;
        this.partContentBytes = partContentBytes;
        validate();
        loadFile();
    }

    /**
     * Reads the part from {@code partContentPath} when
     * {@code partContentBytes} is not set.
     *
     * @throws ShopeeApiException when the file cannot be read
     */
    public void loadFile() {
        if (partContentBytes == null) {
            if (partContentPath == null || partContentPath.isEmpty()) {
                throw new IllegalArgumentException(
                        "partContentPath or partContentBytes is required");
            }
            try {
                partContentBytes = Files.readAllBytes(Paths.get(partContentPath));
            } catch (Exception e) {
                throw new ShopeeApiException("file_read_error",
                        "Failed to read file: " + partContentPath + " - " + e.getMessage(),
                        null, e);
            }
            if (partFileName == null || partFileName.isEmpty()) {
                int slash = Math.max(partContentPath.lastIndexOf('/'),
                        partContentPath.lastIndexOf('\\'));
                partFileName = slash >= 0 ? partContentPath.substring(slash + 1)
                        : partContentPath;
            }
        }
    }

    /**
     * The multipart payload: the text fields {@code video_upload_id},
     * {@code part_seq} and {@code part_md5} plus the file part
     * {@code part_content}.
     */
    public MultipartForm toMultipart() {
        String name = partFileName != null && !partFileName.isEmpty()
                ? partFileName : partContentPath;
        if (name == null || name.isEmpty()) {
            name = "part.bin";
        }
        return MultipartForm.builder()
                .field("video_upload_id", videoUploadId)
                .field("part_seq", String.valueOf(partSeq))
                .field("part_md5", partMd5)
                .file("part_content", name, partContentBytes,
                        "application/octet-stream")
                .build();
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
        if (partSeq == null || partSeq < 0) {
            throw new IllegalArgumentException("partSeq must be >= 0 (starts from 0): " + partSeq);
        }
        if (partMd5 == null || !partMd5.matches("[a-fA-F0-9]{32}")) {
            throw new IllegalArgumentException(
                    "partMd5 must be a 32-character hex MD5 checksum: " + partMd5);
        }
        if (partContentBytes == null && (partContentPath == null || partContentPath.isEmpty())) {
            throw new IllegalArgumentException(
                    "partContentPath or partContentBytes is required");
        }
    }
}