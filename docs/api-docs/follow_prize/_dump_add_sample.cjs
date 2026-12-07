// Print the request_sample of add_follow_prize from the raw JSON.
const fs = require('fs');
const path = require('path');

const j = JSON.parse(fs.readFileSync(path.join(__dirname, 'add_follow_prize.json'), 'utf8'));
let params = j.params;
if (typeof params === 'string') { params = JSON.parse(params); }
console.log(JSON.stringify(params.request_sample, null, 2));