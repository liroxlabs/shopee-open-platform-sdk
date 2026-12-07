# v2.first_mile.get_waybill_filelink

method: POST  path: /api/v2/first_mile/get_waybill_filelink

## Request Parameters

- first_mile_tracking_number_list (string[]) REQUIRED
  sample: ["CNF880344919515201212"]
  desc: <p>The first mile tracking number that you want to print waybill.limit [1, 50]</p>

## Response Parameters

file_link (string): <p>The download link to the waybill file. The link will be valid for 30 minutes.</p>

## Response Sample

```json
{
	"file_link": "https://sfile-origin.sp-cdn.susercontent.com/sd-sg-1/global-0001_4325667--normal_pdf_shipping_label.pdf"
}
```
