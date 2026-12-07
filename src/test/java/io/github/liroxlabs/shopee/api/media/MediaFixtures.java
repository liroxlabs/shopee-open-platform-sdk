package io.github.liroxlabs.shopee.api.media;

/**
 * Canned response fixtures for the Media module tests. Each
 * constant is the official doc sample (response_sample[0]) of
 * the matching endpoint; doc placeholder envelopes were
 * normalized to the empty success envelope, all payload values
 * kept verbatim.
 *
 * <p>The upload part / complete / cancel endpoints answer with
 * the success envelope only (no {@code response} object).
 */
public final class MediaFixtures {

    private MediaFixtures() {
    }

    public static final String CANCEL_VIDEO_UPLOAD_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\"\n}";

    public static final String COMPLETE_VIDEO_UPLOAD_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\"\n}";

    public static final String GET_VIDEO_UPLOAD_RESULT_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"status\": \"SUCCEEDED\",\n        \"reason\": \"\",\n        \"update_time\": 1758018336,\n        \"video_info\": {\n            \"video_url\": \"http://play-src.vod.shopee.com/api/v4/11110201/mms/sg-11110201-6kh48-mepm7a0ttcw3c3.\",\n            \"video_thumbnail_url\": \"http://img.sp.mms.shopee.sg/sg-11110201-6kh48-mepm7a0ttcw3c3_cover\",\n            \"thumbnail_width\": 1920,\n            \"thumbnail_height\": 1080,\n            \"duration\": 105,\n            \"resolution\": \"960x540\"\n        }\n    }\n}";

    public static final String INIT_VIDEO_UPLOAD_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"video_upload_id\": \"sg-11110201-6kh48-mepm7a0ttcw3c3\",\n        \"part_size\": 10485760\n    }\n}";

    public static final String UPLOAD_IMAGE_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\",\n    \"response\": {\n        \"image_list\": [\n            {\n                \"image_id\": \"test_image_id\",\n                \"image_url\": \"test_image_url\"\n            }\n        ]\n    },\n    \"warning\": \"\"\n}";

    public static final String UPLOAD_VIDEO_PART_OK =
            "{\n    \"error\": \"\",\n    \"message\": \"\",\n    \"warning\": \"\",\n    \"request_id\": \"98eae35efff24dd0974c21a847127184\"\n}";

}
