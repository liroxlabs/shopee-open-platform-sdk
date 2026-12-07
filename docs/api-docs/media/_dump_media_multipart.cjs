// Dump full request_params objects of the two Media multipart endpoints.
const fs = require('fs');
const path = require('path');

for (const f of ['upload_image.json', 'upload_video_part.json']) {
  const j = JSON.parse(fs.readFileSync(path.join(__dirname, f), 'utf8'));
  let params = j.params;
  if (typeof params === 'string') { params = JSON.parse(params); }
  console.log('== ' + j.api_name);
  console.log(JSON.stringify(params.request_params, null, 2));
}