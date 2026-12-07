// Golden vector generator for PushVerifierTest (HMAC-SHA256, per push mechanism docs).
// base = callbackUrl + "|" + rawBody ; hex lowercase
const c = require('crypto');
const key = '57615053704d6470644f554a78656d50484143644964436a5568777544524579';
const url = 'https://example.com/push/callback';
const body = '{"data":{"ordersn":"220810QSK8S7BX","status":"PROCESSED","update_time":1660123127},"shop_id":727720655,"code":3,"timestamp":1660123127}';
const bodyTampered = body.replace('PROCESSED', 'PAID');
const sig = c.createHmac('sha256', key).update(url + '|' + body).digest('hex');
const sigWrongKey = c.createHmac('sha256', 'deadbeefdeadbeefdeadbeefdeadbeef').update(url + '|' + body).digest('hex');
const sigTamperedWithRightKey = c.createHmac('sha256', key).update(url + '|' + bodyTampered).digest('hex');
console.log('url=', url);
console.log('body=', body);
console.log('sig=', sig);
console.log('bodyTampered=', bodyTampered);
console.log('sigWrongKey=', sigWrongKey);
console.log('sigTamperedBodyRightKey=', sigTamperedWithRightKey);