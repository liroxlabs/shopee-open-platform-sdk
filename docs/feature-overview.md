# 项目功能总览（已实现功能清单）

> 本文档面向 SDK 的维护者 / 接手人，按功能块梳理 `shopee-open-platform-sdk` 当前（v1.0.0）
> 已实现的能力，并给出对应源码位置。面向使用者的接入入口见 [README.md](../README.md)，
> 全部用法（含 Spring Boot 4 种接入，第 10 章）见 [usage-example.md](usage-example.md)，
> 官方接口目录与实现状态见 [api-list.md](api-list.md)。

## 项目定位

| 项        | 值                                                                                                    |
|----------|------------------------------------------------------------------------------------------------------|
| Maven 坐标 | `io.github.liroxlabs:shopee-open-platform-sdk:1.0.0`                                                |
| 运行环境     | JDK 8+（`maven.compiler.source/target=1.8`）                                                           |
| 核心依赖     | `jackson-databind` 2.17.2（JSON）、`slf4j-api` 1.7.36（日志门面，实现由宿主工程提供）                                   |
| 编译期依赖    | `lombok` 1.18.30（provided：实体类访问器由注解生成，不传递给使用方）                                                       |
| 可选依赖     | `lettuce-core` 6.9.0（仅 `token-store.type=redis` 需要；6.x 为 Java 8 兼容线）、`snakeyaml` 1.33（仅 YAML 配置入口需要） |
| 构建插件     | compiler 3.13.0 / surefire 3.2.5 / source-plugin 3.3.0（打 jar + sources jar）                          |

**一句话定位**：自研的 Shopee 开放平台（Open Platform v2）Java 签名 API 客户端 SDK。
作为 jar 集成到宿主应用，提供带签名、多店铺、token 自动刷新与持久化的 Shopee API 客户端。
当前处于「**核心框架完整、31 个业务模块 474 个接口 + 推送接收端 35 个 topic 全量落地**」阶段：框架能力
（签名 / 授权 / 多店多站 / token 生命周期 / 配置化）已闭环，业务 API 已实现
Product / Order / Logistics / AMS / GlobalProduct / Livestream / FirstMile /
Payment / Video / Returns / Add-On Deal / Discount / ShopFlashSale / BrandPortal /
Bundle Deal / Shop / ShopCategory / Voucher / MediaSpace / Media / Merchant /
AccountHealth / Follow Prize / Public / SBS / Chat / Push / TopPicks / FBS /
Installation / Ads 共 474 个接口（含 multipart 文件上传、二进制文件下载、
四种信封包体、SHOP / MERCHANT / USER / PRINCIPAL / PUBLIC 五种鉴权域；
推送接收端（inbound）全量实现 35 个 topic / 8 大分类（`api/push/inbound`：
验签 + 路由 + 35 个强类型 payload DTO，宿主应用提供回调端点，SDK 不监听端口）；
官方目录共 482 个接口，其中 8 个（Ads 2、Buybox 5、BusinessInsights 1）
2026-11 已从官方文档下线，无规格可依据，未实现）。

---

## 包结构

```
io.github.liroxlabs.shopee
├── core/                  ShopeeClient / ShopeeClientBuilder / ShopTarget / ShopeeApiException
│   │                      / ApiPartnerKeyProvider（API key 轮换来源）
│   ├── request/           ShopeeApiRequest（含 dataField / multipart 扩展）
│   │                      / MultipartForm / ApiType(SHOP/MERCHANT/USER/PRINCIPAL/PUBLIC) / HttpMethod
│   ├── response/          ShopeeApiResponse<T>（error/message/requestId/warning/data/rawBody）
│   ├── sign/              ShopeeSigner（v2 签名：HMAC-SHA256 → 64 位小写 hex；
│   │                      key 支持运行期热替换）
│   ├── http/              HttpExecutor（HttpURLConnection：GET/POST/gzip/代理/超时/SSL/
│   │                      二进制 download）/ HttpResponse / BinaryHttpResponse / UrlUtils
│   ├── json/              JsonMapper（Jackson：snake_case、忽略未知字段、空值不发送）
│   ├── auth/              AuthClient（授权 URL / code 换 token / 刷新）
│   │   └── model/         TokenResult
│   ├── shop/              ShopConfig / ShopRegistry / SiteEnum / ShopeeProperties
│   │                      / TokenUpdateListener
│   ├── store/             TokenStore / TokenPair / TokenStoreSpec / TokenSaveRetry
│   │                      / DatabaseTokenStore / RedisTokenStore / RedisTokenCodec
│   │                      / TokenRefreshCoordinator（Database / Redis 实现）
│   └── constants/         ApiConstants（含 isPartnerKeyError）/ HostConstants
└── api/
    ├── common/            跨模块共享类型：TimeRangeField / ResponseOptionalFields /
    │                      Pagination（请求侧嵌套分页）/ Geolocation
    ├── order/             ShopeeOrderApi（22 个端点）
        ├── enums/         OrderStatus / CancelOrderReason / CancellationOperation /
        │                  BookingStatus
        └── model/
            ├── request/   请求 DTO（Builder + validate + toQueryParams/toPayload）
            └── response/  结果 DTO（OrderDetail / PackageDetail / BookingDetail 等）
    ├── product/           ShopeeProductApi（65 个端点）
    ├── shop/              ShopeeShopApi（9 个端点）
    ├── voucher/           ShopeeVoucherApi（6 个端点）
    ├── chat/              ShopeeChatApi（18 个端点，v2.sellerchat.*）
    ├── push/              ShopeePushApi（4 个端点，推送配置管理）
    └── push/inbound/      推送接收端：PushVerifier（验签）/ PushEvent（信封）/
                           PushTopic（35 机制枚举）/ PushResult / PushReceiver /
                           PushPartnerKeyProvider（轮换来源）/
                           payload/（35 个强类型 DTO）
```

> **建包规则（包名 = 模块名，非路径前缀）**：`api/` 下每个模块包以 [api-list.md](api-list.md) 的官方模块名命名——
> 小写、去掉空格/连字符/下划线，**不照抄 API 路径前缀**。多数模块两者恰好一致（GlobalProduct 模块路径即
> `v2.global_product.*` → `globalproduct`）；仅当两者不同或模块名撞上 Java 关键字时例外，且一律以模块名为准：
> Chat（`v2.sellerchat.*`）→ `chat`、BrandPortal（`v2.principal.*`）→ `brandportal`、Public（`v2.public.*`/`v2.auth.*`，
> `public` 为关键字）→ `publicapi`。代码中的 HTTP 路径字符串（`/api/v2/...`）保持官方原样（请求签名依赖），
> 与 Java 包名互不影响。

> 布局约定：模块内 `model/request/` = 请求 DTO、`model/response/` = 响应 DTO；
> 模块内跨端点共享的实体提取到 `<module>/model/common/`（27 个同形实体，如
> `product/model/common/DimensionEntry`、`logistics/model/common/WeeklyOperatingHoursEntry`、
> `product/model/common/VehicleInfoEntry`（含 @Builder + validate()））；跨模块共享
> 类型在 `api/common/`（Geolocation / Pagination / ResponseOptionalFields / TimeRangeField）。

## 1. 核心请求管线（`core/`）

- **`ShopeeClient`**（`core/ShopeeClient.java`）：每个 partner（partnerId + apiPartnerKey）一个客户端，线程安全。职责：
    1. 组装公共参数（`partner_id`、`shop_id`/`merchant_id`、`timestamp`、`access_token`）并签名
    2. GET：业务参数进 query string；POST：业务参数序列化为 JSON body（`Content-Type: application/json;charset=UTF-8`）
    3. 解析 Shopee v2 统一响应信封 `{error, message, request_id, warning, response}` 为泛型 `ShopeeApiResponse<T>`；
       包变体经 `ShopeeApiRequest.dataField` 声明：缺省 `response`、`dataField("data")`（如
       `get_variations`）、`dataField("*")`（顶层扁平，如 `get_shop_info`）；数组型
       `response` 用 `execute(target, request, new TypeReference<List<Entry>>(){})` 重载
     4. 命中 `common.error_auth` 时两个独立自愈：① 存在 refresh token 时**透明刷新 token 并原请求重试一次**
        （受 `autoRefreshTokens` 控制）；② store 里有更新 token 对时**重载 + 更新内存 + 重试一次**
        （**始终生效**，不受 `autoRefreshTokens` 影响）
    5. 命中 `error_partner_key_expired` / `error_sign` 且配了 `ApiPartnerKeyProvider` 时，
       **reload 一次 key 并原请求重试一次**（API key 轮换自愈，usage-example §16.3/§16.5）
- **错误模型**：业务错误随 `ShopeeApiResponse` 返回（调用方看 `isSuccess()`）；
  网络/传输/非 JSON 响应抛 `ShopeeApiException`（`core/ShopeeApiException.java`）
- **`ShopeeSigner`**（`core/sign/`）：v2 签名算法 —— HMAC-SHA256、64 位**小写** hex；
  签名基串按类型拼接：
    - SHOP：`partner_id + api_path + timestamp + access_token + shop_id`
    - MERCHANT：`partner_id + api_path + timestamp + access_token + merchant_id`
    - USER：`partner_id + api_path + timestamp + access_token + user_id`
    - PRINCIPAL：`partner_id + api_path + timestamp + access_token + principal_id`
    - PUBLIC：`partner_id + api_path + timestamp`
- **`ShopeeApiRequest`**（`core/request/`）：声明式请求对象（Builder），只承载业务部分：
  `apiPath` / `apiType`(SHOP/MERCHANT/USER/PRINCIPAL/PUBLIC) / `scopeId` / `queryParams`(GET) / `payload`(POST) /
  可选 `host` 覆盖 / 可选 `timestamp` 覆盖（测试用）
- **`HttpExecutor`**（`core/http/`）：基于 HttpURLConnection；连接/读超时、代理（`java.net.Proxy`）、
  可选关闭 SSL 校验（`ignoreSslCheck`，默认关）、gzip
- **`UrlUtils`**（`core/http/`）：URL 拼装（query 参数编码）
- **`JsonMapper`**（`core/json/`）：Jackson 封装 —— snake_case 字段映射、忽略未知字段、空值不发送
- **`ShopTarget`**（`core/`）：单次调用的执行目标（scopeId + host + 当前 access/refresh token）
- **`ShopeeApiResponse<T>`**（`core/response/`）：`error` / `message` / `requestId` / `warning` / `data` / `rawBody`

## 2. 授权流程（`auth/`）

`ShopeeAuthClient`（`auth/AuthClient.java`，通过 `client.auth()` 获取）覆盖 v2 完整授权链路：

| 方法                                                         | 对应端点                                 | 说明                             |
|------------------------------------------------------------|--------------------------------------|--------------------------------|
| `buildShopAuthUrl(redirectUrl[, host])`                    | `GET /api/v2/shop/auth_partner`      | 生成带签名的店铺授权页 URL（供店主访问）         |
| `exchangeShopToken(code, shopId[, host])`                  | `POST /api/v2/auth/token/get`        | 一次性 code（10 分钟有效）换 token 对，店铺级 |
| `exchangeAccountToken(code, mainAccountId[, host])`        | `POST /api/v2/auth/token/get`        | 同上，主账号级                        |
| `refreshShopToken(shopId, refreshToken[, host])`           | `POST /api/v2/auth/access_token/get` | 刷新店铺 access token              |
| `refreshMerchantToken(merchantId, refreshToken[, host])`   | `POST /api/v2/auth/access_token/get` | 刷新 merchant access token       |
| `refreshAccessToken(apiType, scopeId, refreshToken, host)` | `POST /api/v2/auth/access_token/get` | 通用刷新（客户端自动刷新路径也走它）             |

返回 `auth/model/TokenResult`（`error`/`message`/`request_id`/`access_token`/`refresh_token`）。
授权端点走 `client.executeRaw(...)`（签名后直发，不做信封解析）。

## 3. 多店铺 + 多站点（`core/shop/`）

- **`ShopeeShopRegistry`**（`ShopeeShopRegistry.java`）：partner 凭证 + 店铺集合；按 shopId 或别名（name）查找；
  `target(scopeId/name)` 解析出 `ShopTarget`（每店独立 host + 当前 token）；
  `updateTokens` 就地更新 token（volatile，并发调用方立即可见）并触发 `ShopeeTokenUpdateListener`
  （监听器异常被吞掉，持久化问题永不打断 API 调用）；也支持从 `Properties` 构建
  （`ShopeeShopRegistry.fromProperties`）
- **`ShopeeShopConfig`**（`ShopeeShopConfig.java`）：单店配置 —— 别名 name / 网关 host / scopeId（shopId 或
  merchantId）/ volatile 的 access+refresh token；token 就地更新（null 保留旧值）
- **`ShopeeSiteEnum`**（`ShopeeSiteEnum.java`）：五个网关站点 —— `INTERNATIONAL` / `CHINA` / `AMERICAS` /
  `SANDBOX` / `SANDBOX_CHINA`（host 定义在 `constants/HostConstants.java`，SDK 硬编码默认
  `INTERNATIONAL`）；`resolveHost(...)` 接受站点名（大小写、`-`/`_` 不敏感）或完整 `http(s)://` URL
- **`ShopeeTokenUpdateListener`**（`ShopeeTokenUpdateListener.java`）：token 更新回调接口
- **`ShopeeProperties`**（`ShopeeProperties.java`）：`.properties` 配置解析器，见第 4 节

## 4. 配置方式（jar 友好设计，`core/ShopeeClientBuilder.java`）

`ShopeeClientBuilder` 支持 4 种配置入口，配置归属于**宿主应用**（SDK jar 不打包任何配置）：

1. **`.properties`**：`fromProperties(props)` / `fromPropertiesFile(path)` /
   `fromClasspathProperties(resource)`（可直接吃 Spring Boot 的 `application.properties`）
2. **`.yml` / `.yaml`**：`fromYaml(text)` / `fromYamlFile(path)` /
   `fromClasspathYaml(resource)` —— 同样的 `shopee.*` 键、YAML 写法（列表自动展平成 `shops[0].*`）；
   需可选 snakeyaml 依赖（Spring Boot 自带，纯 Java 工程自行添加）；YAML→Properties 转换见
   `core/YamlConfig.java`
3. **Fluent setter**：`partnerId / apiPartnerKey / host / connectTimeoutMs / readTimeoutMs /
   proxy / ignoreSslCheck / autoRefreshTokens / addShop(...) / dataSource / shopeeTokenStore /
   shopeeTokenUpdateListener / clock(...)`（clock 可注入 unix 秒时间源，主要供测试）。
   每个 fluent setter 另有 JavaBean 风格 `setXxx` 别名（如 `setPartnerId`），
   可被 Spring `@ConfigurationProperties` 等 DI 绑定直接使用
4. **预构建 registry**：`registry(ShopRegistry)`（partner 凭证从 registry 取，显式设置的凭证必须与
   registry 一致，否则 build 报错）

解析约定（`ShopeeProperties`）：

- 前缀默认 `shopee`，可整体替换（如 `myapp.shopee`）
- relaxed binding：`partner-id` / `partnerId` / `partner_id` 等价
- 店铺索引两种写法：`shopee.shops[0].x` 或 `shopee.shops.0.x`
- 值支持 `${ENV_VAR}` 环境变量占位（未设置的变量展开为空串）——密钥不落盘
- `site` 接受站点名或完整 URL（`ShopeeSiteEnum.resolveHost`）

## 5. Token 持久化（`core/store/`）

背景：Shopee 的 access token 仅 ~4 小时有效，refresh token **每次刷新都会轮换**，
配置文件里的初始值在首次自动刷新后即过期。`ShopeeTokenStore` 接口（`ShopeeTokenStore.java`）解决持久化：

- **启动时**：按店 `load`，store 有值则**覆盖** properties 配置值（store 为空保留文件值 = 首次状态）
- **每次自动刷新后**：新 token 对自动 `save` 回写（写失败只记 WARN，**不中断 API 调用**）
- 与用户自定义 `ShopeeTokenUpdateListener` 并存（store 写回与用户回调同时触发）

内置实现（`shopee.token-store.type` 选择，`ShopeeTokenStoreSpec` 承载解析后的配置值）：

| 模式             | 实现                   | 说明                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
|----------------|----------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| 无 store（默认）    | 不配置 `shopee.token-store.type` | token 只来自配置/显式传递，刷新后仅存内存（重启丢失）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `database` | `ShopeeDatabaseTokenStore` | 基于任意 JDBC `DataSource`（SDK **不捆绑**驱动/连接池，传宿主工程自己的）；表结构文档化（`shop_id` 主键 + access/refresh token + updated_at）；save 策略 = UPDATE 未命中则 INSERT；表名正则校验防注入                                                                                                                                                                                                                                                                                                                                                                                                        |
| `redis`    | `ShopeeRedisTokenStore`    | Lettuce 单连接多路复用（Netty，线程安全，密码/database 可选，`timeout-ms` 映射为命令超时）；key/value 布局 = 内置 `ShopeeDefaultRedisTokenCodec` 双 key 明文 `<key-prefix><shopId>:access` / `:refresh`（前缀 `redis.key-prefix` 可改，token 不解析原样透传）；已有 token 缓存结构不同（任意 key 命名 / JSON / Hash / 其它序列化）时实现 `ShopeeRedisTokenCodec`（`load`/`save` 两方法）经 `ShopeeRedisTokenStore.of(connection, codec)` 注入；缺 lettuce-core 依赖时 fail-fast 报清晰错误；`of()` 亦可复用外部已有 Lettuce 连接（连接生命周期由调用方持有，不随 SDK `close()` 关闭）；全部使用案例见 usage-example.md §8.3 |

自定义存储：实现 `ShopeeTokenStore`（`load`/`save`）后 `ShopeeClientBuilder.shopeeTokenStore(myStore)`，
优先级高于配置。token 对值对象：`ShopeeTokenPair`。

## 6. 业务 API 门面（`api/`）

已实现 **31 个模块共 474 个接口**（每个模块一个门面类，方法名与官方接口 1:1 对应，
全部 1142 个单测/端到端测试通过）：

- **`ShopeeOrderApi`**（`api/order/ShopeeOrderApi.java`）：`v2.order.*` 1:1 对应方法
  （`getOrderList` / `getOrderDetail` / `getShipmentList` / `searchPackageList` /
  `getPackageDetail` / `splitOrder` / `unsplitOrder` / `cancelOrder` /
  `handleBuyerCancellation` / `setNote` / `getPendingBuyerInvoiceOrderList` /
  `getBuyerInvoiceInfo` / `uploadInvoiceDoc` / `downloadInvoiceDoc` /
  `handlePrescriptionCheck` / `getWarehouseFilterConfig` / `getBookingList` /
  `getBookingDetail` / `generateFbsInvoices` / `getFbsInvoicesResult` /
  `downloadFbsInvoices` / `getEstimateCancelValue`），每个方法三种调用风格：
    1. `(request, shopId, accessToken)` —— 显式 token，无需 registry
    2. `(request, shopId)` —— registry 按 shopId 解析 token
    3. `(request, shopAlias)` —— registry 按别名解析 token
- **特殊形态端点**：
    - `uploadInvoiceDoc`：multipart/form-data 上传（`MultipartForm`，限 1MB）
    - `downloadInvoiceDoc` / `downloadInvoiceDocAsResponse`：二进制下载，返回 `byte[]` /
      `BinaryHttpResponse`（不自动刷新 token）
    - `getBuyerInvoiceInfo` / `generateFbsInvoices` / `getFbsInvoicesResult`：payload 在
      信封顶层（`invoice_info_list` / `result_list`），经 `dataField` 解析；FBS 两接口
      数字 `error=0` 视为成功
    - `unsplitOrder` / `setNote`：无 payload 响应（`Void`）
- **其余模块门面**（同样"一接口一方法 + 三种调用风格"，`Builder + validate()`
  请求 DTO、snake_case wire）：
    - `ShopeeProductApi`（65 端点）：类目/品牌/商品、属性树、上下架、改价改库存、
      批量任务（`get_batch_task_result` 轮询）、组合装/变体/车型库/品牌注册、
      SPU/SSP（`get_ssp_detail` / `search_ssp_list` / `link_item_to_ssp` 等）、
      内容诊断；批量入口（`batch_add_item` 36 字段条目）与 `add_item` 复用共享类型（`model/common`）
    - `ShopeeShopApi`（9 端点）：覆盖 v2 四种响应包变体 ——
      `response` 标准包装、顶层扁平（`get_shop_info`，`dataField("*")`）、
      JSON 数组（`get_warehouse_detail`，`TypeReference<List<…>>` 重载）、
      cursor+data 顶层（`get_shop_notification`）；无参 GET 端点 3 个重载
    - `ShopeeVoucherApi`（6 端点）：优惠券增删改查与提前结束；`add_voucher`
      按 reward_type 条件必填（fix amount → `discount_amount`；percentage/coin →
      `percentage`+`max_price`）
    - `ShopeeChatApi`（18 端点，`v2.sellerchat.*`）：会话/消息读写、置顶/静音/已读、
      自动回复、消息撤回、CSAT 明细；`upload_image` / `upload_video` 走
      `MultipartForm`（10MB / 30MB 限制）；GET 多值参数（`message_id_list`）
      经 `queryParamsMulti` 发送
    - `ShopeeLogisticsApi`（50 端点）：渠道/仓库/运费模板/包裹/批量发货（`mass_ship_order`
      ≤50 包）、取件/投递预约、发货单（multipart）、自提柜、退货地址、承运商面单等
    - `ShopeeReturnsApi`（15 端点）：售后单查询/回复/协商/拒绝、退货物流轨迹、
      证明图片 multipart 上传
    - `ShopeePaymentApi`（18 端点）：账单/结算/佣金/预付账户/分期/收入文件下载
    - `ShopeePushApi`（4 端点，`v2.push.*`）：推送配置管理（set/get 推送配置、
      丢失推送查询 / 确认消费）
    - **推送接收端（inbound）**（`api/push/inbound/`，35 个 topic / 8 大分类）：
      `ShopeePushVerifier`（`Authorization` 头验签：hex(HMAC-SHA256(pushPartnerKey,
      url + "|" + 原始请求体))，`MessageDigest.isEqual` 常量时间比较；push key 与
      出站 API key 独立，`shopee.push-partner-key`，2025-02 起）+
      `ShopeePushEvent` 信封（data / shop_id / partner_id / code / timestamp /
      rawBody）+ `ShopeePushTopic` 35 机制枚举（envelope code → 强类型 payload，
      `fromCode` 路由）+ `ShopeePushResult`（accepted/rejected + 拒绝原因）+
      `PushReceiver`（验签 → 路由 → 解析）+ `payload/` 35 个强类型 DTO；
      信封与 payload 两层映射：35 个 DTO 只映射 `data` 节点，信封字段
      （shop_id/partner_id/code/timestamp）统一由 `ShopeePushEvent` 承载，避免
      每个 DTO 重复（设计理由见 usage-example.md §14.3）；
      SDK 不监听端口，宿主应用提供回调端点（约 5 行接线，
      使用方式见 usage-example.md 第 14 章）；平台语义：3s 响应时限、
      3 次重试（300s/1800s/10800s）、无顺序保证、可能重复（去重靠业务键）
      - **内部流程**（`PushReceiver.handle(url, rawBody, authorization)`，
        纯 CPU 无 I/O，毫秒级返回；每步失败都转 rejected 不外抛）：
        ① 验签：先 current key；current 失败且旧 key 在宽限期内再试旧 key
        （`ShopeePushVerifier.verify` 现算期望签名并与 Authorization 常量时间比较）→
        都失败且配了 `PushPartnerKeyProvider` → reload 一次再验（轮换自愈）；
        仍失败即 `invalid_signature`（**不继续解析**，不泄露失败在哪一步）
        ② 信封 `JsonMapper.readTree` → 非 JSON 对象
        `malformed_json` ③ 取 `code` 字段 → 缺/非整数 `missing_code` /
        `invalid_code` ④ `ShopeePushTopic.fromCode(code)` 路由到 payload 类 →
        未知 code `unknown_topic_code=<code>`（平台新 topic 先行上线时的兜底）
        ⑤ `jsonMapper.convertValue(dataNode, topic.getDataClass())` 转强类型 →
        不匹配 `parse_error: <detail>` ⑥ 组装 `ShopeePushEvent`（topic/data/code/
        shopId/partnerId/timestamp/rawBody）→ `ShopeePushResult.accepted`
      - 线程安全（key / 宽限 key / 到期时刻均为 volatile 字段 + JsonMapper；支持
        运行期轮换：`updatePushPartnerKey` / `reloadPushPartnerKey` / provider 自愈，
        usage-example §14.7），宿主可单例；HTTP 状态码由宿主决定（建议 rejected 也回 200 + 告警）
    - `ShopeeShopFlashSaleApi`（11 端点）：闪购场次/商品/时间段管理
    - `ShopeeDiscountApi`（12 端点）：商品折扣 + SIP 店铺折扣（条件必填字段随
      reward_type 变化）
    - `ShopeeBundleDealApi`（10 端点）：捆绑销售活动与商品（`additional_tiers` 单对象
      经 `ACCEPT_SINGLE_VALUE_AS_ARRAY` 归一为 List）
    - `ShopeeAddOnDealApi`（14 端点）：加购优惠主商品/子商品增删改查
    - `ShopeeShopCategoryApi`（7 端点）：店铺类目增删改查 + 类目商品维护（wire 保留
      官方拼写 `shop_categorys`）
    - `ShopeeAccountHealthApi`（6 端点，全 GET）：店铺绩效、指标来源明细（14 类
      订单/商品明细列表）、罚分/处罚历史、问题商品/迟发货订单
    - `ShopeeMerchantApi`（6 端点，`merchant_id` 鉴权域）：商家信息（扁平包体
      `dataField("*")`）、店铺列表（`sip_affi_shops` 嵌套）、仓库列表（裸数组
      `TypeReference<List<…>>` 重载）、仓库可用店铺、预付账户
    - `ShopeeMediaSpaceApi`（6 端点）：视频分片上传流程 `init_video_upload` →
      `upload_video_part`（multipart，4MB/片）→ `complete_video_upload`，
      `get_video_upload_result`（GET）/ `cancel_video_upload` + `upload_image`
      （multipart，10MB 限制）
- **模型**（`api/<module>/model/`，各模块请求/结果 DTO 独立包；
  跨模块共享类型在 `api/common/`）：
    - 请求 DTO 一律 Builder + `build()` 时 `validate()` 强制 Shopee 限制（时间窗口 ≤15 天、
      `page_size` 1–100、批量 ≤50、拆单 ≤30 包、`file` ≤1MB 等）；GET 接口 `toQueryParams()`、
      POST 接口 `toPayload()`（snake_case，null 不发送）
    - 结果 DTO：大对象 `OrderDetail`（含 `Item` / `OrderPackage` / `PaymentInfo` /
      `InvoiceData` 等嵌套）、`PackageDetail`（含 `DriverInfo` / `StatusInfoTag` 等）、
      `BookingDetail` 等；数组型 payload 的结果类直接继承 `ArrayList<Entry>`
    - 枚举：`TimeRangeField` / `OrderStatus` / `ResponseOptionalFields` / `CancelOrderReason` /
      `CancellationOperation` / `BookingStatus`；布尔字段一律 `Boolean` 包装类型，
      保证 wire 字段名与官方一致（如 `is_approved`、`is_success`）

扩展新接口的固定模板见 [usage-example.md](usage-example.md) 第 11 章（请求 DTO + 结果 DTO + 门面方法三件套）。

## 7. 扩展口子（自定义接口清单）

SDK 共开放 **21 个自定义口子**：12 个接口级（传对象 / 实现接口，替换整个组件或挂回调）

+ 9 个参数级（传值调整行为）。使用场景速览与示例见
  [usage-example.md](usage-example.md) 第 15 章。

### 7.1 接口级（组件替换 / 回调挂点）

| # | 口子                             | 入口（源码位置）                                                                                                                 | 能自定义什么                                                                                                                                                                 |
|---|--------------------------------|--------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| 1 | `ShopeeTokenStore` 接口（`load`/`save`） | `core/store/TokenStore.java`；`ShopeeClientBuilder.shopeeTokenStore(myStore)`                                                   | **最核心的扩展点**：任意自研存储（本地文件、ZooKeeper、自家 KV、内存…）。显式传入**优先级高于** `shopee.token-store.*` 配置                                                                                   |
| 2 | `java.sql.DataSource`          | `ShopeeClientBuilder.dataSource(ds)`                                                                                     | database 模式接**任意 JDBC 数据源**（HikariCP/Druid/任意 RDBMS）；SDK 只跑 3 句标准 SQL，驱动/连接池全归宿主工程                                                                                     |
| 3 | 已有 Lettuce 连接                  | `ShopeeRedisTokenStore.of(connection, keyPrefix)`                                                                              | 复用外部 `StatefulRedisConnection<String,String>`（如 Spring 管理的共享连接）；外部连接不随 SDK `close()` 关闭（生命周期归调用方）                                                                      |
| 4 | `ShopeeTokenUpdateListener`          | `core/shop/TokenUpdateListener.java`；`ShopeeClientBuilder.shopeeTokenUpdateListener(l)`                                        | 每次 token 刷新后的回调 `onTokensUpdated(shopId, at, rt)`；与 store 写回同时触发、可并存（监听器异常被吞，不打断 API 调用）                                                                               |
| 5 | `ShopeeShopRegistry`                 | `ShopeeClientBuilder.registry(registry)`；独立构建 `ShopeeShopRegistry.builder()` / `ShopeeShopRegistry.fromProperties()`                 | 传入**预构建店铺集合**，店铺管理完全脱离 SDK 配置流程（显式凭证必须与 registry 一致，否则 build 报错）                                                                                                       |
| 6 | `clock(LongSupplier)`          | `ShopeeClientBuilder.clock(supplier)`                                                                                    | 注入时钟源（unix 秒），固定签名时间戳（测试/回放）                                                                                                                                           |
| 7 | 低层请求 API                       | `core/request/ShopeeApiRequest.java`（`get`/`post`/`builder`）；`ShopeeClient.execute(...)` / `executeRaw(...)`             | 调**任意 v2 端点**（不经过门面类）：自定义 apiPath/apiType(SHOP/MERCHANT/USER/PRINCIPAL/PUBLIC)/method/queryParams/payload；`executeRaw` 拿原始 `HttpResponse`；`withHost()`/`withTimestamp()` 按请求覆盖网关与签名时间 |
| 8 | `autoRefreshTokens(false)`     | `ShopeeClientBuilder.autoRefreshTokens(false)` 或 `shopee.auto-refresh-tokens=false`                                      | 关闭自动刷新，**把 token 刷新完全接管回宿主**（`client.auth().refreshShopToken(...)` 手动刷 + `registry().updateTokens(...)` 写回）；注意：error_auth 时「从 store 重载更新 token 对 + 重试」的自愈不受此开关影响，仍生效                                                            |
| 9 | `ShopeeRedisTokenCodec`              | `core/store/RedisTokenCodec.java`；`ShopeeRedisTokenStore.of(connection, codec)` + `ShopeeClientBuilder.shopeeTokenStore(...)` | Redis token 存储的 **key 模板与 value 解析格式**：配置驱动模式恒用内置双 key 明文；自研布局（任意 key 命名 / JSON / Hash / 其它序列化）直接实现接口（`load`/`save` 两方法）        |
| 10 | `ShopeeTokenRefreshCoordinator`     | `core/store/TokenRefreshCoordinator.java`；`ShopeeClientBuilder.refreshCoordinator(c)` | **多实例刷新互斥**：内置 `DatabaseShopeeTokenRefreshCoordinator`（锁表，任意 RDBMS，INSERT/过期接管/holder 精确释放）与 `RedisShopeeTokenRefreshCoordinator`（SET NX PX + Lua 比较删除）；TTL 10s 容崩溃；抢锁失败者等 store 变化（500ms/10s），超时二次抢锁或降级无锁；锁异常一律降级，不打断业务调用 |
| 11 | `ApiPartnerKeyProvider`       | `core/ApiPartnerKeyProvider.java`；`ShopeeClientBuilder.apiPartnerKeyProvider(p)` | **API key 轮换来源**：SDK 只在错误路径（`error_partner_key_expired` / `error_sign` → reload 一次 + 重试）或应用主动 `reloadApiPartnerKey()` / `updateApiPartnerKey(newKey)` 时调用；运行期热替换、无需重启（usage-example §16.3） |
| 12 | `PushPartnerKeyProvider`      | `api/push/inbound/PushPartnerKeyProvider.java`；`PushReceiver.setPushPartnerKeyProvider(p)` | **push key 轮换来源**：验签失败时自动 reload 一次再验（自愈）；配合 `updatePushPartnerKey(newKey)` 的宽限期双 key 验签（默认 24h，平台要求 ≥1 天；usage-example §14.7） |

### 7.2 参数级（传值调行为）

| #  | 口子                                                   | 能自定义什么                                                                                                                  |
|----|------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------|
| 13 | 配置来源 7 入口 + `prefix` 重载                              | `fromProperties/File/Classpath` 与 `fromYaml/YamlFile/ClasspathYaml`，每个都带前缀重载——配置前缀不限于 `shopee`；值支持 `${ENV_VAR}` 环境变量占位  |
| 14 | `host`（全局 / 按店 `site`）                               | 5 个内置站点之外**直接填任意 `http(s)://` URL**（自建转发层/私有网关）；`ShopeeSiteEnum.resolveHost` 对非枚举值原样当 host                                    |
| 15 | `proxy(java.net.Proxy)`                              | 自定义出网代理（`HttpExecutor` 层生效）                                                                                             |
| 16 | `ignoreSslCheck`                                     | 跳过 TLS 证书校验（自签中间人/内网环境，默认关）                                                                                             |
| 17 | `connectTimeoutMs` / `readTimeoutMs`                 | 连接/读超时分别配置                                                                                                              |
| 18 | 店铺构造：`addShop(...)` 3 重载 / `ShopeeShopConfig.of(...)` 4 工厂 | 别名、scopeId（shopId 或 merchantId）、站点或自定义 host、初始 access/refresh token 全可代码指定；`ShopeeShopConfig.setTokens` 可后置改 token（null 保留旧值） |
| 19 | `tokenStoreSpec(TokenStoreSpec)`                     | 不走配置文件，纯代码指定 store 模式（database/redis；type 留空 = 无 store）及全部 db/redis 参数                                                               |
| 20 | `auth()` 各方法的 host 重载                                | `buildShopAuthUrl(redirect, host)`、`exchangeShopToken(code, shopId, host)` 等——授权 URL 与 token 交换可指向任意网关                  |
| 21 | 门面方法的 3 种调用风格                                        | `(req, shopId, accessToken)` 显式 token（**无需 registry**）/ `(req, shopId)` / `(req, shopAlias)`——token 可每次调用现传             |

### 7.3 故意不开放的边界

- **HTTP 客户端不可替换**：`HttpExecutor` 基于 `HttpURLConnection` 写死，无 transport 接口
- **JSON 映射不可替换**：`JsonMapper` 固定 Jackson 约定（snake_case / 忽略未知字段 / 空值不发送）；`client.json()` 只读暴露实例
- **签名算法不可替换**：`ShopeeSigner` 按 v2 规范固定（key 本身支持运行期热替换，见 #11）；`client.signer()` 只读暴露
- **错误模型与枚举值固定**：`ShopeeApiException`、`OrderStatus` 等枚举（含 `@JsonEnumDefaultValue` 兜底）
- **`shops` 列表不能走 `@ConfigurationProperties` JavaBean 绑定**（仅顶层键可绑，见 usage-example.md 第 10 章）

## 测试

JUnit 5（5.10.2）+ slf4j-simple + Mockito 4.11.0（test），**151 个测试类共 1142 个用例**（全绿，`mvn test` 本地运行）。核心测试类（节选）：

| 测试类                                            | 覆盖                                                                                                                                                                                          |
|------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `ShopeeSignerTest`                             | 签名黄金向量（SHOP/MERCHANT/PUBLIC 基串 + HMAC 结果）                                                                                                                                                   |
| `GetOrderListRequestTest`                      | DTO 校验（15 天窗口、page_size、必填项）与 query 序列化                                                                                                                                                     |
| `JsonMapperTest`                               | snake_case 映射、忽略未知字段、空值处理                                                                                                                                                                   |
| `UrlUtilsTest`                                 | URL 拼装与参数编码                                                                                                                                                                                 |
| `ShopeeShopRegistryTest`                             | registry 构建/查找/target/`updateTokens` 回调（含 4 参 `expireAt` 监听器、3 参 lambda 经 default 方法）                                                                                                       |
| `ShopeePropertiesTest`                         | properties 解析（relaxed binding、两种索引写法、前缀、占位符、旧 `partner-key` 迁移报错、店铺 `.site`/`.host` 必填）                                                                                                                                                |
| `ShopeeDatabaseTokenStoreTest`                       | H2（2.2.224）内存库端到端 load/save                                                                                                                                                                 |
| `ShopeeRedisTokenStoreTest`                          | mock Lettuce 连接（Mockito）：键格式、null 处理、部分值、自定义前缀、codec 委托（自定义 codec 键值、4 参 save、`getCodec`）                                                                                                   |
| `TokenSaveRetryTest`                           | 刷新成功但 save 失败的退避重试：恢复、新刷新覆盖时跳过旧对（防回退）、重试 3 次后放弃                                                                                                       |
| `DatabaseShopeeTokenRefreshCoordinatorTest`          | H2 锁表端到端：互斥、释放、TTL 过期接管（注入 Clock）、非持有者释放无效、幂等释放、非法表名拒绝                                                                                                      |
| `RedisShopeeTokenRefreshCoordinatorTest`             | mock Lettuce：SET NX 获取、持锁拒绝、Lua 比较删除释放、释放异常吞掉、自定义前缀/holder 校验                                                                                                   |
| `ShopeeClientTest` / `ShopeeClientBuilderTest` | 客户端执行链路、构建器配置入口与校验；多实例：刷新失败从 store 自愈合（含 store 同值 no-op）、抢锁失败等 store（不调刷新接口）、坏协调器降级无锁刷新、autoRefreshTokens=false 时 store 重载自愈仍生效（store 同值 no-op、无 refresh token 时同样自愈）；API key 轮换：错误路径 provider 自愈（重读 + 至多重试一次）、update/reload 入口                                                                                          |
| `PushReceiverTest`                             | 验签/信封/路由/35 topic 解析（含深解析）；拒绝路径（坏签名/坏 JSON/缺 code/未知 topic/解析错误）；key 轮换宽限期：新 key + 宽限内旧 key 通过、0 宽限立即失效、clearGrace、轮换同 key 保留窗口、验签失败 provider 自愈、同 key/无 provider no-op |
| `ApiConstantsTest`                             | `isPartnerKeyError` 对 `error_partner_key_expired` / `error_sign` 的双前缀匹配矩阵（不误报无关错误） |
| `YamlConfigTest`                               | YAML → Properties 展平（含列表 → `shops[0].*`）                                                                                                                                                    |

测试资源：`shopee-test.yml`、`application-test.properties`、`simplelogger.properties`。

## 其他说明

- **`lazop-api-sdk-1.2.2.jar`**（根目录，含 `-sources.jar`）：Lazada 开放平台 SDK，
  **未进入 pom.xml**，未参与构建，应属参考/对比用途
- **错误码常量**：`constants/ApiConstants.java`（公共参数名、信封字段、授权端点路径、
  `common.error_auth` 等）
- **日志约定**：只记路径/partnerId/host/错误信息/耗时，不含密钥与完整请求参数
- **Lombok 约定**：实体类访问器一律由 Lombok 注解生成（`provided` 依赖，
  compiler 插件已配 `annotationProcessorPaths`）。敏感字段处理：ShopTarget / TokenPair /
  ShopConfig / TokenResult 的 `toString()` 排除 token；ShopeeApiResponse 的
  `toString()/equals()` 排除 `rawBody`；ShopConfig 的 `equals()` 只比身份字段
  （name/host/scopeId）。注意 `ShopeeTokenStoreSpec` 的 fluent setter 已改为标准 `setXxx`，
  getter 由自定义名变为标准名（`type()` → `getType()` 等，破坏性 API 变更）
- **当前阶段**：31 个业务模块 474 个接口 + 推送接收端 35 个 topic / 8 大分类
  全量落地，151 个测试类 / 1142 个用例全绿（含多实例 token 自愈合 + 刷新锁）
