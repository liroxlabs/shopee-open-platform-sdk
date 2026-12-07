# v2.shop.get_br_shop_onboarding_info

method: GET  path: /api/v2/shop/get_br_shop_onboarding_info

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Onboarding information of the Shop.</p>
  tax_id_type (int32): <p>Type of the shop’s tax ID. Applicable values:&nbsp;</p><p> </p><p>1: Personal seller (CPF)<br /> 2: Company seller (C
  tax_id (string): <p>The shop’s tax ID.<br />- When tax_id_type = 1 (Personal seller), it is CPF.</p><p>- When tax_id_type = 2 (Company se
  cpf_id (string): <p>CPF number of the individual seller. Valid only when tax_id_type = 1.</p>
  cnpj_id (string): <p>CNPJ number of the company seller. Valid only when tax_id_type = 2.</p>
  name (string): <p>Full name of the individual seller. Valid&nbsp;only when&nbsp;tax_id_type = 1.</p>
  legal_entity_name (string): <p>Legal name of the company seller. Valid&nbsp;only when&nbsp;tax_id_type = 2.</p>
  birthday (int64): <p>Birthday of the individual seller (stored as Unix timestamp).&nbsp;Valid only when tax_id_type = 1.</p>
  birthday_str (string): <p>Birthday of the individual seller (formatted as&nbsp;YYYY-MM-DD). Valid only when tax_id_type = 1.</p>
  state_registration (string): <p>State registration number of the shop.</p>
  billing_address (object): <p>Shop’s billing address details.</p>
    state (string): <p>State of the billing address.</p>
    city (string): <p>City of&nbsp;the billing address.</p>
    address (string): <p>Specific detail of&nbsp;the billing address.</p>
    zipcode (string): <p>ZIP code&nbsp;of&nbsp;the billing address.</p>
    neighborhood (string): <p>Neighborhood&nbsp;of&nbsp;the billing address.</p>
  onboarding_status (int32): <p>Status of the shop’s current KYC onboarding process. Applicable values:</p><p>0: None<br />1: Regis Processing</p><p>
  submission_time (int32): <p>Timestamp when the onboarding information was submitted.</p>
  nationality (string): <p>Nationality of the individual seller. Valid only when tax_id_type=1.</p>
  cnae_main (string): <p>Main CNAE code.</p>
  cnae_secondary (string): <p>Secondary CNAE code.</p>
  mei_check (string): <p>MEI verification result. Applicable values:</p><p>0: No<br />1: Yes</p>
  onboarding_passed (boolean): <p>Indicate if the shop has passed KYC verification.</p>

## Response Sample

```json
{
    "response": {
        "billing_address": {
            "address": "api, str, ",
            "city": "Barracão",
            "name": "",
            "neighborhood": "Operario",
            "phone": "",
            "state": "Rio Grande do Sul",
            "zipcode": "95370000"
        },
        "cnae_main": "47.51-2-01 - Comércio varejista especializado de equipamentos e suprimentos de informática",
        "cnae_secondary": "[\"47.42-3-00 - Comércio varejista de material elétrico\",\"47.89-0-99 - Comércio varejista de outros produtos não especificados anteriormente\",\"45.30-7-03 - Comércio a varejo de peças e acessórios novos para veículos automotores\",\"47.57-1-00 - Comércio varejista especializado de peças e acessórios para aparelhos eletroeletrônicos para uso doméstico, exceto informática e comunicação\",\"47.52-1-00 - Comércio varejista especializado de equipamentos de telefonia e comunicação\",\"47.81-4-00 - Comércio varejista de artigos do vestuário e acessórios\",\"45.41-2-06 - Comércio a varejo de peças e acessórios novos para motocicletas e motonetas\",\"47.63-6-03 - Comércio varejista de bicicletas e triciclos; peças e acessórios\",\"47.63-6-02 - Comércio varejista de artigos esportivos\",\"47.54-7-03 - Comércio varejista de artigos de iluminação\",\"47.82-2-02 - Comércio varejista de artigos de viagem\",\"47.89-0-07 - Comércio varejista de equipamentos para escritório\",\"47.82-2-01 - Comércio varejista de calçados\",\"47.83-1-02 - Comércio varejista de artigos de relojoaria\",\"47.83-1-01 - Comércio varejista de artigos de joalheria\"]",
        "cnpj_id": "55585487000103",
        "legal_entity_name": "55.585.487 Luiz Felipe Santos Spanholi",
        "mei_check": "1",
        "onboarding_passed": true,
        "onboarding_status": 7,
        "state_registration": "8003688866",
        "submission_time": 1761559361,
        "tax_id": "55585487000103",
        "tax_id_type": 2
    },
    "request_id": "2e17701b64d646e293bfa53f1882d440"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_br_shop_onboarding_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
