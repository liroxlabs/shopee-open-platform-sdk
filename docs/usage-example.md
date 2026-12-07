# Shopee Open Platform SDK 使用大全（所有用法）

> 本文按"场景"组织，覆盖 SDK 的**全部配置与用法**：7 种客户端构建入口、全部配置键、
> 5 个网关站点、OAuth 授权、三种调用风格、4 种 token 持久化（redis 的
> key/value 格式可经 `RedisTokenCodec` 自定义）、多店铺/多站点、
> 推送接收（inbound）接线（第 14 章）、
> Spring Boot 接入（4 种）、扩展新接口、测试手段、常见问题、扩展口子一览。
>
> 配套文档：
> - [README.md](../README.md) —— 入口：5 分钟上手 + 接入清单 + 路线图
> - [feature-overview.md](feature-overview.md) —— 维护者视角的已实现功能清单（源码索引）
> - [api-list.md](api-list.md) —— Shopee 开放平台 v2 全部接口目录（33 个模块）+ SDK 实现状态

---

## 目录

1. [概览](#1-概览)
2. [快速上手（5 分钟）](#2-快速上手5-分钟)
3. [配置键全表](#3-配置键全表)
4. [客户端构建：全部入口](#4-客户端构建全部入口)
5. [网关 / 站点选择](#5-网关--站点选择)
6. [OAuth 首次授权（每店一次）](#6-oauth-首次授权每店一次)
7. [API 调用与错误处理](#7-api-调用与错误处理)
8. [Token 生命周期与持久化](#8-token-生命周期与持久化)
9. [多店铺 / 多站点](#9-多店铺--多站点)
10. [Spring Boot 接入（4 种）](#10-spring-boot-接入4-种)
11. [扩展新接口（三步模板）](#11-扩展新接口三步模板)
12. [测试](#12-测试)
13. [常见问题（FAQ）](#13-常见问题faq)
14. [推送接收（inbound）：Shopee 推数据给你](#14-推送接收inboundshopee-推数据给你)
15. [扩展口子一览（共19个）](#15-扩展口子一览共19个)

---

## 1. 概览

Shopee 开放平台 **v2** 接口的 Java 客户端 SDK：签名、HTTP、JSON、token 生命周期
（自动刷新 + 持久化）全部自动处理；强类型门面 + 多店铺配置；作为 jar 被业务工程引用。

| 项             | 值                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
|---------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Maven 坐标      | `io.github.liroxlabs:shopee-open-platform-sdk:1.0.0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| 运行环境          | JDK 8+                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 核心依赖          | `jackson-databind`（JSON）、`slf4j-api`（日志门面，实现由你的工程提供）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| 编译期依赖         | `lombok`（provided，实体类访问器由注解生成，不传递给使用方）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 可选依赖          | `lettuce-core`（仅 `token-store.type=redis` 需要）；`snakeyaml`（仅 YAML 构建入口需要，Spring Boot 自带）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| 线程安全          | `ShopeeClient` 线程安全，应用内建**一个全局实例**即可                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| 已实现接口         | **31 个模块共 474 个接口**（全部经本地 mock 服务端到端测试）：Product 65（类目/品牌/商品详情/属性/上下架/改价改库存/批量任务/组合装/变体/SPU/SSP）、GlobalProduct 33（跨境商品发布）、ShopCategory 7、TopPicks 4、Order 22（`v2.order.*`，含 multipart 上传/二进制下载）、Returns 15（售后单查询/回复/协商/退货物流/证明图片）、FBS 4（BR：店铺报名/封禁状态/发票失败/SKU 封禁状态）、Voucher 6、Discount 12（商品折扣 + SIP 店铺折扣）、ShopFlashSale 11、Add-On Deal 14、Bundle Deal 10、Follow Prize 6、Logistics 50（渠道/仓库/运费模板/包裹/批量发货/取件/投递/发货单/自提柜/退货地址）、FirstMile 18（首公里取件）、SBS 6（BR 仓：绑定仓/实时库存/效期/库龄/库存流水/履约映射库存）、Shop 9（`v2.shop.*`）、Merchant 6（`merchant_id` 鉴权域）、AccountHealth 6、Installation 2（安装服务商接单/OTP 校验，partner 级签名）、Payment 18（账单/结算/佣金/预付账户/分期/收入文件下载）、AMS 36（商家账户）、Chat 18（`v2.sellerchat.*`，含图片/视频 multipart 上传）、Push 4（推送配置管理）、MediaSpace 6（视频分片上传 + 图片上传）、Media 6（图片上传 + 视频分片上传流程）、Video 15、Livestream 25（直播：场/流/商品/礼物等）、Ads 23（2 个接口官方文档已下线）、Public 6（OAuth token 获取/刷新、店铺/商家列表、IP 白名单）、BrandPortal 11（`principal_id` 鉴权域） |
| 推送接收（inbound） | **35 个 topic / 8 大分类全量支持**（Shopee → 你的回调 URL）：`PushVerifier`（HMAC-SHA256 验签）+ `PushEvent` 信封 + `PushTopic` 35 机制枚举 + `PushReceiver`（验签 → 路由 → 解析）+ 35 个强类型 payload DTO；使用方式见第 14 章，各 topic payload 文档快照见 `docs/api-docs/push/`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| 未实现           | Buybox 5（BR）、BusinessInsights 1（BR）、Ads 2（官方文档 2026-11 已下线，无规格可依据）；全部官方接口目录与实现状态见 [api-list.md](api-list.md)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

一次调用的完整链路（全部自动）：

```
你的业务代码
  └─ ShopeeOrderApi.getOrderList(req, "sg-main-shop")
       └─ ShopeeClient.execute(...)
            ├─ 从 ShopRegistry 解析该店的 host + access/refresh token
            ├─ 组装公共参数 partner_id / shop_id / timestamp / access_token
            ├─ ShopeeSigner 签名（HMAC-SHA256 → 64 位小写 hex）
            ├─ HttpExecutor 发送（GET: query 参数 / POST: JSON body）
            ├─ 解析 {error, message, request_id, warning, response} 信封
            ├─ 命中 common.error_auth？→ 自动刷新 token + 重试一次（业务无感）
            └─ 返回 ShopeeApiResponse<T>
```

---

## 2. 快速上手（5 分钟）

**1. 本目录安装到本地仓库**（一次性）：

```bash
mvn clean install
```

**2. 业务工程加依赖**：

```xml

<dependency>
    <groupId>io.github.liroxlabs</groupId>
    <artifactId>shopee-open-platform-sdk</artifactId>
    <version>1.0.0</version>
</dependency>
```

**3. 业务工程配置**（`application.properties`，Spring Boot 直接可用）：

```properties
shopee.partner-id=80001
shopee.partner-key=${SHOPEE_PARTNER_KEY}     # 密钥用环境变量，不要写死
shopee.host=china                            # 按你的服务部署位置选，见第 5 章
shopee.shops[0].name=sg-main-shop
shopee.shops[0].shop-id=1001094
shopee.shops[0].site=international
shopee.shops[0].access-token=${SHOPEE_SG_ACCESS_TOKEN}
shopee.shops[0].refresh-token=${SHOPEE_SG_REFRESH_TOKEN}
```

**4. 建客户端（全局单例）**：

```java
Properties props = new Properties();
try(InputStream in = getClass().getResourceAsStream("/application.properties")) {
    props.load(in);
}
ShopeeClient client = ShopeeClientBuilder.fromProperties(props).build();
ShopeeOrderApi orderApi = new ShopeeOrderApi(client);
```

**5. 调接口**：

```java
long now = System.currentTimeMillis() / 1000;
GetOrderListRequest req = GetOrderListRequest.builder()
        .timeRangeField(TimeRangeField.CREATE_TIME)
        .timeFrom(now - 3600)                    // 最近 1 小时（窗口最大 15 天）
        .timeTo(now)
        .pageSize(50)
        .responseOptionalFields(ResponseOptionalFields.ORDER_STATUS)
        .build();

ShopeeApiResponse<GetOrderListResult> resp = orderApi.getOrderList(req, "sg-main-shop");
if(resp.isSuccess()){
    resp.getData().getOrderList().forEach(o -> System.out.println(o.getOrderSn()));
    // 分页：resp.getData().isMore() 为 true 时，把 resp.getData().getNextCursor() 传给下一页请求的 .cursor(...)
}else{
    // 业务错误：resp.getError() / getMessage() / getRequestId()（requestId 用于提工单）
}
```

---

## 3. 配置键全表

前缀默认 `shopee`，**可整体替换**（如 `myapp.shopee.*`，传 `fromProperties(props, "myapp.shopee")`）。

约定：

- **relaxed binding**：`partner-id` / `partnerId` / `partner_id` 等价（大小写不敏感，忽略 `-`/`_`）
- **店铺索引两种写法**：`shopee.shops[0].xxx` 或 `shopee.shops.0.xxx`
- **值支持 `${ENV_VAR}` 环境变量占位**（未设置的变量展开为空串）——真实密钥放环境变量/配置中心，
  不要把填了真实值的 properties 提交 git
- `site` / `host` 的值：站点名（`international` / `china` / `americas` / `sandbox` /
  `sandbox-china`，大小写、`-`/`_` 不敏感）**或**完整 `http(s)://...` 网关地址

### 3.1 partner 与客户端（顶层）

| 键                            | 必填 | 默认                                 | 说明                                       |
|------------------------------|----|------------------------------------|------------------------------------------|
| `shopee.partner-id`          | 是  | -                                  | partner 数字 id                            |
| `shopee.partner-key`         | 是  | -                                  | partner 密钥（建议 `${ENV_VAR}`）              |
| `shopee.host`                | 否  | `https://partner.shopeemobile.com` | 客户端默认网关；站点名或完整 URL（见第 5 章）               |
| `shopee.auto-refresh-tokens` | 否  | `true`                             | 命中 `common.error_auth` 时自动刷新 token 并重试一次 |
| `shopee.connect-timeout-ms`  | 否  | `15000`                            | 连接超时                                     |
| `shopee.read-timeout-ms`     | 否  | `30000`                            | 读取超时                                     |

### 3.2 店铺列表（`shopee.shops[N].*`，至少一个；也可完全不配 → 显式 token 模式）

| 键                | 必填  | 说明                                          |
|------------------|-----|---------------------------------------------|
| `.name`          | 是   | 店铺别名，代码里按它寻址（如 `sg-main-shop`）              |
| `.shop-id`       | 是   | shopId（Merchant 接口为 merchantId）             |
| `.site`          | 是   | 该店铺的网关：站点名或完整 URL（省略/留空时跟随 `shopee.host`）   |
| `.access-token`  | 首次是 | 初始 access token（配了 token-store 后以 store 为准） |
| `.refresh-token` | 建议  | refresh token（开启自动刷新必需）                     |

### 3.3 token 持久化（`shopee.token-store.*`，可选，见第 8 章）

| 键                                         | 说明                                   |
|-------------------------------------------|--------------------------------------|
| `shopee.token-store.type`                 | `database` / `redis`；**不配此键 = 无 store 模式**（token 只来自配置/显式传递，刷新仅存内存） |
| `shopee.token-store.db.table`             | database 模式表名，默认 `shopee_shop_token` |
| `shopee.token-store.redis.host` / `.port` | 默认 `127.0.0.1` / `6379`              |
| `shopee.token-store.redis.password`       | 可 `${ENV_VAR}`；空则匿名                  |
| `shopee.token-store.redis.database`       | 默认 `0`                               |
| `shopee.token-store.redis.key-prefix`     | 默认 `shopee:token:`                   |
| `shopee.token-store.redis.timeout-ms`     | 默认 `2000`                            |

### 3.4 完整配置模板（properties / yml）

**properties**（完整模板如下）：

```properties
# ---- partner 凭证（必填）----
shopee.partner-id=80001
shopee.partner-key=${SHOPEE_PARTNER_KEY}
# ---- 客户端（可选）----
shopee.host=https://partner.shopeemobile.com
shopee.auto-refresh-tokens=true
#shopee.connect-timeout-ms=15000
#shopee.read-timeout-ms=30000
# ---- 店铺列表（至少一个；每个店铺可属于不同站点）----
shopee.shops[0].name=sg-main-shop
shopee.shops[0].shop-id=1001094
shopee.shops[0].site=international
shopee.shops[0].access-token=${SHOPEE_SG_ACCESS_TOKEN}
shopee.shops[0].refresh-token=${SHOPEE_SG_REFRESH_TOKEN}
#shopee.shops[1].name=cn-cross-shop
#shopee.shops[1].shop-id=209920
#shopee.shops[1].site=china
#shopee.shops[1].access-token=${SHOPEE_CN_ACCESS_TOKEN}
#shopee.shops[1].refresh-token=${SHOPEE_CN_REFRESH_TOKEN}
# ---- token 持久化（可选；refresh_token 会轮换，生产建议开启）----
#shopee.token-store.type=database
#shopee.token-store.db.table=shopee_shop_token
#
#shopee.token-store.type=redis
#shopee.token-store.redis.host=127.0.0.1
#shopee.token-store.redis.port=6379
#shopee.token-store.redis.password=${REDIS_PASSWORD}
#shopee.token-store.redis.database=0
#shopee.token-store.redis.key-prefix=shopee:token:
#shopee.token-store.redis.timeout-ms=2000
```

**yml / yaml**（同样的键，YAML 嵌套写法；列表自动展平成 `shops[0].*`）：

```yaml
shopee:
    partner-id: 80001
    partner-key: ${SHOPEE_PARTNER_KEY}
    host: china
    auto-refresh-tokens: true
    
    shops:
        -   name: sg-main-shop
            shop-id: 1001094
            site: international
            access-token: ${SHOPEE_SG_ACCESS_TOKEN}
            refresh-token: ${SHOPEE_SG_REFRESH_TOKEN}
        -   name: cn-cross-shop
            shop-id: 209920
            site: china
            access-token: ${SHOPEE_CN_ACCESS_TOKEN}
            refresh-token: ${SHOPEE_CN_REFRESH_TOKEN}
    
    token-store:
        type: database
        db:
            table: shopee_shop_token
```

---

## 4. 客户端构建：全部入口

所有入口最终都产出同一个 `ShopeeClient`（线程安全全局单例）。
**配置归属于使用方工程**——SDK jar 本身不打包任何配置。

### 4.1 入口总表

| # | 入口                                                                | 适用                                       | 额外依赖                  |
|---|-------------------------------------------------------------------|------------------------------------------|-----------------------|
| 1 | `ShopeeClientBuilder.fromProperties(props[, prefix])`             | 已有 `Properties` 对象（手工拼、测试注入）             | -                     |
| 2 | `ShopeeClientBuilder.fromPropertiesFile(path[, prefix])`          | 磁盘上的 `.properties` 文件（UTF-8）             | -                     |
| 3 | `ShopeeClientBuilder.fromClasspathProperties(resource[, prefix])` | classpath 资源（如 `application.properties`） | -                     |
| 4 | `ShopeeClientBuilder.fromYaml(text[, prefix])`                    | YAML 文本                                  | `snakeyaml`（optional） |
| 5 | `ShopeeClientBuilder.fromYamlFile(path[, prefix])`                | 磁盘上的 `.yml`/`.yaml`（UTF-8）               | `snakeyaml`（optional） |
| 6 | `ShopeeClientBuilder.fromClasspathYaml(resource[, prefix])`       | classpath 资源（如 `application.yml`）        | `snakeyaml`（optional） |
| 7 | `new ShopeeClientBuilder()...` 逐值 fluent setter（含 `setXxx` 别名）    | 代码里硬编码 / 逐值构造 / DI 绑定                    | -                     |
| 8 | `new ShopeeClientBuilder().registry(预构建 ShopRegistry)`            | 跨组件共享同一份店铺配置                             | -                     |

> 入口 1–6 可继续链式追加 builder 方法（如 `.dataSource(ds)`），见 8.2。
> 入口 7 的 `addShop(...)` 与入口 8 的 `registry(...)` **二选一**，混用 `build()` 时报错。

### 4.2 properties 三入口

```java
// ① 已有 Properties 对象
Properties props = new Properties();
props.load(new FileInputStream("config/application.properties"));
ShopeeClient client = ShopeeClientBuilder.fromProperties(props).build();

// 自定义前缀（你的工程用 myapp.shopee.* 时）
ShopeeClient c2 = ShopeeClientBuilder.fromProperties(props, "myapp.shopee").build();

// ② 文件路径（UTF-8）
ShopeeClient client = ShopeeClientBuilder.fromPropertiesFile("config/application.properties").build();

// ③ classpath 资源（Spring Boot 的 application.properties 直接这样读）
ShopeeClient client = ShopeeClientBuilder.fromClasspathProperties("application.properties").build();
```

### 4.3 YAML 三入口（需 optional 依赖 snakeyaml；Spring Boot 自带）

```java
ShopeeClient a = ShopeeClientBuilder.fromYaml(yamlText).build();
ShopeeClient b = ShopeeClientBuilder.fromYamlFile("config/application.yml").build();
ShopeeClient c = ShopeeClientBuilder.fromClasspathYaml("application.yml").build();
```

纯 Java 工程需要自行加：

```xml

<dependency>
    <groupId>org.yaml</groupId>
    <artifactId>snakeyaml</artifactId>
    <version>1.33</version>
</dependency>
```

### 4.4 手动 fluent（三种典型形态）

每个 fluent setter 都有 **JavaBean 风格 `setXxx` 别名**（`partnerId(...)` ⇔
`setPartnerId(...)`），两种命名可混写；这也是 DI 容器（如 Spring
`@ConfigurationProperties`）能直接绑定 builder 的原因。

可用 setter 全表（括号内为默认值 / 对应配置键）：

| 方法（⇔ setXxx）                               | 默认            | 对应配置键                           |
|--------------------------------------------|---------------|---------------------------------|
| `partnerId(long)`                          | -             | `shopee.partner-id`             |
| `partnerKey(String)`                       | -             | `shopee.partner-key`            |
| `host(String)`                             | international | `shopee.host`（站点名或完整 URL）       |
| `connectTimeoutMs(int)`                    | 15000         | `shopee.connect-timeout-ms`     |
| `readTimeoutMs(int)`                       | 30000         | `shopee.read-timeout-ms`        |
| `proxy(java.net.Proxy)`                    | 无             | 仅代码可设                           |
| `ignoreSslCheck(boolean)`                  | false（生产慎用）   | 仅代码可设                           |
| `autoRefreshTokens(boolean)`               | true          | `shopee.auto-refresh-tokens`    |
| `addShop(...)` ×3 重载                       | -             | `shopee.shops[N].*`             |
| `registry(ShopRegistry)`                   | -             | 预构建店铺注册表                        |
| `tokenUpdateListener(TokenUpdateListener)` | 无             | 仅代码可设（token 刷新回调）               |
| `dataSource(DataSource)`                   | 无             | `token-store.type=database` 时必传 |
| `tokenStore(TokenStore)`                   | 无             | 自定义存储（优先于配置）                    |
| `tokenStoreSpec(TokenStoreSpec)`           | 无             | `shopee.token-store.*` 的逐值等价    |
| `clock(LongSupplier)`                      | 系统 unix 秒     | 仅代码可设（测试用）                      |

**形态 ①：单店铺 / 显式 token**（不建 registry，每次调用传 token）：

```java
ShopeeClient client = new ShopeeClientBuilder()
        .partnerId(80001L)
        .partnerKey("你的partner_key")
        .host(HostConstants.CHINA)          // 同 shopee.host：站点名或完整 URL
        .build();

ShopeeApiResponse<GetOrderListResult> resp =
        new ShopeeOrderApi(client).getOrderList(req, 1001094L, "access_token");
```

**形态 ②：多店铺手动**（`shopee.shops[N].*` 的逐值等价写法）：

```java
ShopeeClient client = new ShopeeClientBuilder()
        .partnerId(80001L)                          // shopee.partner-id
        .partnerKey("你的partner_key")               // shopee.partner-key
        .host(HostConstants.CHINA)                  // shopee.host（店铺 site 省略时的默认网关）
        .autoRefreshTokens(true)                    // shopee.auto-refresh-tokens
        .connectTimeoutMs(15000)                    // shopee.connect-timeout-ms
        .readTimeoutMs(30000)                       // shopee.read-timeout-ms
        .proxy(myProxy)                             // 可选
        .addShop("sg-main-shop", 1001094L, SiteEnum.INTERNATIONAL, "at1", "rt1")
        .addShop("cn-cross-shop", 209920L, "china", "at2", "rt2")
        // addShop 三个重载：
        //   (name, shopId, SiteEnum, accessToken, refreshToken)
        //   (name, shopId, "china" | "sandbox-china" | 完整URL, accessToken, refreshToken)
        //   (ShopConfig.of(name, site, shopId, at, rt))
        .dataSource(myDataSource)                   // token-store.type=database 时必传
        .tokenUpdateListener((shopId, at, rt) -> {  
            // 可选：token 刷新回调
        })
        .build();
```

token-store 的手动入口：

```java
// 逐值 spec（等价 shopee.token-store.*）
TokenStoreSpec spec = new TokenStoreSpec();
spec.setType("redis");
spec.setRedisHost("127.0.0.1");
spec.setRedisPort(6379);
spec.setRedisPassword("...");
clientBuilder.tokenStoreSpec(spec);

// 或直接给 store 实例（优先于配置）
clientBuilder.tokenStore(new DatabaseTokenStore(ds, "shopee_shop_token"));
clientBuilder.tokenStore(RedisTokenStore.create(spec));
clientBuilder.tokenStore(myCustomTokenStore);   // 自实现 TokenStore
```

**形态 ③：预构建 ShopRegistry**（跨组件共享同一份店铺配置）：

```java
ShopRegistry registry = ShopRegistry.builder()
        .partnerId(80001L)
        .partnerKey("你的partner_key")
        .autoRefreshTokens(true)                  // 可选，默认 true
        .shop(ShopConfig.of("sg-main-shop", SiteEnum.INTERNATIONAL, 1001094L, "at1", "rt1"))
        .shop(ShopConfig.of("cn-cross-shop", HostConstants.CHINA, 209920L, "at2", "rt2"))
        .build();

ShopeeClient client = new ShopeeClientBuilder()
        .registry(registry)          // partner 凭证从 registry 取
        .build();

// 显式设置的凭证必须与 registry 一致，否则 build 报错
```

`ShopConfig.of(...)` 重载：`(name, hostString, scopeId, at[, rt])` 与
`(name, SiteEnum, scopeId, at[, rt])`。

### 4.5 `ShopeeClient` 上的访问器（进阶/排错用）

| 方法                                     | 说明                                           |
|----------------------------------------|----------------------------------------------|
| `partnerId()` / `host()`               | 客户端凭证 id / 默认网关                              |
| `signer()` / `json()`                  | 签名器 / JsonMapper（高级定制时复用）                    |
| `hasRegistry()` / `registry()`         | 是否有店铺注册表 / 取注册表（无则抛 `IllegalStateException`） |
| `isAutoRefreshTokens()`                | 自动刷新是否生效                                     |
| `currentEpochSecond()`                 | 当前签名用时钟（unix 秒，`clock(...)` 可注入）             |
| `auth()`                               | 授权流客户端（第 6 章）                                |
| `execute(request, accessToken, Class)` | 低层执行：显式 token（第 7.4 节）                       |
| `execute(target, request, Class)`      | 低层执行：指定 `ShopTarget`（第 7.4 节）                |
| `executeRaw(request)`                  | 签名后直发，不做信封解析（AuthClient 内部用）                 |

---

## 5. 网关 / 站点选择

**域名取决于「你的服务部署在哪」，与店铺所在国家无关**——官方按开发者服务部署位置划分网关
（就近接入、降低跨境延迟）；网关按请求里的 `shop_id` 自动路由到对应地区的店铺，
**一个网关可服务你 partner 名下所有店铺**。

| 环境 | 配置值 / 常量                                        | 网关地址                                                 | 适用                        |
|----|-------------------------------------------------|------------------------------------------------------|---------------------------|
| 生产 | `international` / `HostConstants.INTERNATIONAL` | `https://partner.shopeemobile.com`                   | 服务在新加坡附近（**不配置时的硬编码默认值**） |
| 生产 | `china` / `HostConstants.CHINA`                 | `https://openplatform.shopee.cn`                     | 服务在中国大陆附近                 |
| 生产 | `americas` / `HostConstants.AMERICAS`           | `https://openplatform.shopee.com.br`                 | 服务在美国附近                   |
| 沙箱 | `sandbox` / `HostConstants.SANDBOX`             | `https://openplatform.sandbox.test-stable.shopee.sg` | 所有开发者                     |
| 沙箱 | `sandbox-china` / `HostConstants.SANDBOX_CHINA` | `https://openplatform.sandbox.test-stable.shopee.cn` | 中国大陆开发者                   |

- 不配 `shopee.host` → 硬编码默认（INTERNATIONAL）；配了就用配置值
- 个别店铺要单独走别的网关：在该店铺的 `.site` 上覆盖（每个店铺可挂不同站点）
- `SiteEnum.resolveHost(...)` 接受站点名（大小写、`-`/`_` 不敏感，如 `Sandbox_China`）
  或完整 `http(s)://...` 地址
- 签名规则所有网关一致，token 跨网关有效
- `ShopeeClientBuilder.host(...)` / `addShop(...)` 也可传任意自定义地址（如内网代理）

---

## 6. OAuth 首次授权（每店一次）

完整流程（对应 `AuthClient`，`client.auth()` 获取）：

```java
AuthClient auth = client.auth();

// 1) 生成授权链接，发给店铺负责人打开并完成授权
String authUrl = auth.buildShopAuthUrl("https://你的域名/shopee/callback");
// → https://<网关>/api/v2/shop/auth_partner?partner_id=...&timestamp=...&sign=...&redirect=...
// 也可 pin 到指定网关：auth.buildShopAuthUrl(redirect, "china")

// 2) 你的回调收到一次性 code（10 分钟有效、只能用一次）
//    Spring 示例：
//    @GetMapping("/shopee/callback")
//    public String callback(@RequestParam String code,
//                           @RequestParam long shopId) { ... }

// 3) 换 token 对
TokenResult t = auth.exchangeShopToken(code, 1001094L);
// 主账号（Merchant API）：auth.exchangeAccountToken(code, mainAccountId)
t.getAccessToken();    // 约 4 小时有效
t.getRefreshToken();   // 续期凭证
t.getExpireIn();       // 有效期（秒）

// 4) 写入 SDK（内存生效 + 写 token-store，一次调用完成）
client.registry().updateTokens(1001094L, t.getAccessToken(), t.getRefreshToken());
```

运行期刷新（一般不需要手工调——SDK 在 `common.error_auth` 时自动做；
手工场景如"提前批量续期"）：

```java
TokenResult t = auth.refreshShopToken(shopId, refreshToken);        // 店铺级
TokenResult t = auth.refreshMerchantToken(merchantId, refreshToken); // 主账号级
// 通用形式：auth.refreshAccessToken(ApiType.SHOP, scopeId, refreshToken, hostOrNull)
```

`TokenResult` 字段：`accessToken` / `refreshToken` / `expireIn` / `requestId` /
`shopId` / `merchantId` / `error` / `message`；`isSuccess()` / `requireSuccess()`
（失败抛 `ShopeeApiException`）。

---

## 7. API 调用与错误处理

### 7.1 三种调用风格（每个接口方法都有）

```java
ShopeeOrderApi orderApi = new ShopeeOrderApi(client);
// ① 按 shopId（registry 查 token）
resp = orderApi.getOrderList(req, 1001094L);
// ② 按店铺别名
resp = orderApi.getOrderList(req, "sg-main-shop");
// ③ 显式 token（无需 registry）
resp = orderApi.getOrderList(req, 1001094L, "临时token"); 
```

### 7.2 `v2.order.get_order_list` 完整示例（含分页循环）

请求字段（`GetOrderListRequest.builder()`，`build()` 时自动校验 Shopee 限制）：

| 字段                          | 必填 | 说明                                                                                                                                                                                                                  |
|-----------------------------|----|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `timeRangeField`            | 是  | `TimeRangeField.CREATE_TIME` / `UPDATE_TIME`（时间范围按哪个时间戳过滤）                                                                                                                                                          |
| `timeFrom` / `timeTo`       | 是  | unix 秒；`timeTo >= timeFrom`，**窗口最大 15 天**（超限 build 直接抛错）                                                                                                                                                            |
| `pageSize`                  | 是  | 1–100                                                                                                                                                                                                               |
| `cursor`                    | 否  | 下一页游标（来自 `GetOrderListResult.getNextCursor()`）                                                                                                                                                                      |
| `orderStatus`               | 否  | **单次只能一个**状态过滤。`OrderStatus`：`UNPAID` / `READY_TO_SHIP` / `PROCESSED` / `SHIPPED` / `COMPLETED` / `IN_CANCEL` / `CANCELLED` / `INVOICE_PENDING` / `PENDING`（需配合 `requestOrderStatusPending=true`）/ `UNKNOWN`（兜底，不发） |
| `responseOptionalFields`    | 否  | `ResponseOptionalFields.ORDER_STATUS`（要求响应里带 order_status）                                                                                                                                                          |
| `requestOrderStatusPending` | 否  | 迁移兼容：包含 PENDING 状态订单                                                                                                                                                                                                |
| `logisticsChannelId`        | 否  | 物流渠道 id，仅巴西（BR）有效                                                                                                                                                                                                   |

```java
// 分页拉取一个时间窗内的全部订单
long now = System.currentTimeMillis() / 1000;
String cursor = null;
do{
    GetOrderListRequest req = GetOrderListRequest.builder()
        .timeRangeField(TimeRangeField.CREATE_TIME)
        .timeFrom(now - 15L * 24 * 3600)   // ≤15 天
        .timeTo(now)
        .pageSize(100)
        .cursor(cursor)                    // 首页为 null
        .responseOptionalFields(ResponseOptionalFields.ORDER_STATUS)
        .build();

    ShopeeApiResponse<GetOrderListResult> resp = orderApi.getOrderList(req, "sg-main-shop");
    resp.requireData();                        // 失败直接抛 ShopeeApiException

    GetOrderListResult data = resp.getData();
    data.getOrderList().forEach(o -> System.out.println(o.getOrderSn() + " " + o.getOrderStatus() + " " + o.getBookingSn()));
    cursor = data.isMore() ? data.getNextCursor() : null;
} while(cursor != null);
```

### 7.3 响应与错误

```java
if(resp.isSuccess()){
    GetOrderListResult data = resp.getData();      // 或 resp.requireData() 失败即抛
    resp.getWarning();                             // 可选告警字段（可能为 null）
    resp.getRawBody();                             // 原始 JSON（排错用）
}else{
    resp.getError();       // 如 "order.order_list_invalid_time"
    resp.getMessage();     // 如 "Start time must be earlier than end time and diff in 15days."
    resp.getRequestId();   // 提工单给 Shopee 的追踪号
}
```

| 场景                                      | 行为                                                                     |
|-----------------------------------------|------------------------------------------------------------------------|
| 200 且 `error` 空                         | `isSuccess() == true`，`getData()` 有值                                   |
| 200 但 `error` 非空（业务错误）                  | `isSuccess() == false`，`requireData()` 抛 `ShopeeApiException`          |
| 4xx/5xx 且响应是 JSON 信封                    | 同上（错误码来自信封，`httpStatus` 有值）                                            |
| 非 JSON 响应 / 网络故障                        | 抛 `ShopeeApiException`（`non_json_response.<status>` / `network_error`） |
| 命中 `common.error_auth` 且有 refresh token | **自动刷新 + 重试一次**（对业务透明；刷新失败则把业务错误照常返回）                                  |

`ShopeeApiException`（继承 `RuntimeException`）提供：
`getErrorCode()` / `getMessage()`（自动拼 `[code] - message (HTTP n) (requestId=...)`）/
`getRequestId()` / `getHttpStatus()`（无 HTTP 状态时为 -1）。

SDK 内部错误码约定：`network_error` / `non_json_response.<status>` /
`http_error.<status>` / `invalid_request` / `json_serialize_error` /
`config_parse_error` / `config_not_found` / `config_read_error` / `token_store_error`
（`token_store_error` 只出现在你直接调 store 的场景；SDK 内部刷新写回失败仅记 WARN 不抛）。

### 7.4 低层调用（调任意 v2 端点，不经过门面类）

门面类没覆盖的接口，可以直接用 `ShopeeApiRequest` + `client.execute(...)`：

```java
// GET：业务参数进 query（snake_case Map）
ShopeeApiRequest get = ShopeeApiRequest.get(
        "/api/v2/shop/get_shop_info", ApiType.SHOP, 1001094L,
        new LinkedHashMap<String, String>());
ShopeeApiResponse<Map> r1 = client.execute(get, accessToken, Map.class);   // 显式 token

// POST：业务参数作为 JSON body（POJO / Map，JsonMapper 序列化为 snake_case）
Map<String, Object> payload = new LinkedHashMap<>();
payload.put("order_sn","SN123");

ShopeeApiRequest post = ShopeeApiRequest.post("/api/v2/order/xxx", ApiType.SHOP, 1001094L, payload);
ShopeeApiResponse<Map> r2 = client.execute(client.registry().target("sg-main-shop"), post, Map.class);  // registry 解析

// 进阶：
// ShopeeApiRequest
//      .withHost("china") 覆盖网关；
//      .withTimestamp(123L) 固定时间戳（测试）
// ApiType：SHOP（shop_id）/ MERCHANT（merchant_id）/ PUBLIC（仅 partner_id，无 token）
```

`dataType` 可以是任意 POJO（字段驼峰自动映射 snake_case、未知字段忽略）或 `Map.class`。

### 7.5 约定

- 金额字段 Shopee 返回字符串（`"35.00"`），DTO 用 `String` 接收，**不要转 double**
- `ShopeeClient` 线程安全，应用内建一个全局实例即可
- 原始 JSON：`resp.getRawBody()`
- 日志只记路径/partnerId/host/错误信息/耗时，**不含密钥和完整请求参数**

---

## 8. Token 生命周期与持久化

背景：Shopee 的 **refresh_token 每次刷新都会轮换**，access_token 仅 ~4 小时有效，
配置文件里的初始值只够撑到下次重启前。`TokenStore` 机制解决持久化。

### 8.1 四种模式

| 模式             | 适用                     | 你要做的                                                                             |
|----------------|------------------------|----------------------------------------------------------------------------------|
| 无 store（默认）    | 沙箱、单机、长期不重启          | 无（token 只从配置/显式传递读，刷新存内存，**重启丢失**）                                          |
| `database` | 生产       | 建表（DDL 见下）+ `ShopeeClientBuilder.dataSource(你工程的 DataSource)`             |
| `redis`    | 生产       | 工程加 optional 依赖 `io.lettuce:lettuce-core`，配 `token-store.redis.*`         |
| 自定义        | 任意自研存储   | 实现 `TokenStore`（`load`/`save`）+ `ShopeeClientBuilder.tokenStore(myStore)` |

### 8.2 database 模式（任意 RDBMS，SDK 不捆绑驱动/连接池）

```sql
-- 建一次即可（标准 SQL；SQL Server 把 TIMESTAMP 换成 DATETIME2 DEFAULT CURRENT_TIMESTAMP，
-- Oracle 建议 VARCHAR2；token 列可视情况放宽到 512）
CREATE TABLE shopee_shop_token (
    shop_id       BIGINT PRIMARY KEY,
    access_token  VARCHAR(255) NOT NULL,
    refresh_token VARCHAR(255),
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

```java
// 配置：shopee.token-store.type=database（+ 可选 shopee.token-store.db.table=...）
ShopeeClient client = ShopeeClientBuilder.fromProperties(props)
        .dataSource(myDataSource)   // Spring 里注入你工程的 HikariCP/Druid 即可
        .build();
```

SDK 只跑 3 句标准 SQL（SELECT / UPDATE 未命中则 INSERT），表名正则校验
（支持 `schema.table`）。MySQL 建议给 `updated_at` 加 `ON UPDATE CURRENT_TIMESTAMP`
（SDK 本身不维护该列）。

### 8.3 redis 模式

```xml
<!-- 使用方工程加（SDK 中为 optional，不传递引入；6.x 为 Java 8 兼容线，7.x 需 Java 17） -->
<dependency>
    <groupId>io.lettuce</groupId>
    <artifactId>lettuce-core</artifactId>
    <version>6.9.0.RELEASE</version>
</dependency>
```

未加 lettuce-core 依赖却配了 redis 会 fail-fast 报清晰的 `config_parse_error`。

连接模型：Lettuce 单连接多路复用（Netty，线程安全，无每次调用的连接借还；`redis.timeout-ms` 映射为命令超时）。

**先判断你是哪种情况，再选配置**（情况 C 与 A/B 正交，可叠加）：

| 情况 | 说明                                                               | 做法                                                                        |
|----|------------------------------------------------------------------|---------------------------------------------------------------------------|
| A  | 没有已有 token 缓存（全新部署），SDK 全自管                                      | 只配 `type=redis` + 连接参数（内置双 key 明文）                                        |
| B  | 已有 token 缓存、结构不同（任意 key 命名 / 字段名 / 嵌套 / Redis Hash / 数组 / 其它序列化） | 实现 `RedisTokenCodec`（代码级，见下）+ `RedisTokenStore.of(connection, codec)`     |
| C  | 复用已有 Lettuce 连接（如 Spring 管理的共享连接）                                | `RedisTokenStore.of(connection, ...)` + `tokenStore(...)`（配 A/B 任意 codec） |

**情况 A：没有已有缓存（内置双 key 明文）** —— key 布局
`<key-prefix><shopId>:access` / `<key-prefix><shopId>:refresh`（默认前缀
`shopee:token:`，`redis.key-prefix` 可改）：

```properties
shopee.token-store.type=redis
shopee.token-store.redis.host=<your-redis-host>
shopee.token-store.redis.port=6379
shopee.token-store.redis.password=${REDIS_PASSWORD}
# shopee.token-store.redis.database=0
# shopee.token-store.redis.key-prefix=shopee:token:
# shopee.token-store.redis.timeout-ms=2000
```

**情况 B：复用已有 token 缓存（自定义 `RedisTokenCodec`）**

已有缓存不是上面的双 key 明文（key 命名 / value 结构任意：JSON、Hash、数组、
其它序列化）时，实现 `RedisTokenCodec`（`core/store/`，`load` / `save` 两个方法）
即可复用 SDK 的 redis 连接管理与异常语义。示例——已有缓存是 Hash
`shopee:shop:token:{shopId}`，字段 `access` / `refresh` / `expires`：

```java
// 例：已有缓存是 Redis Hash  shopee:shop:token:{shopId} → access / refresh / expires
public final class MyHashTokenCodec implements RedisTokenCodec {
    @Override
    public TokenPair load(RedisCommands<String, String> commands, long shopId) {
        Map<String, String> h = commands.hgetall("shopee:shop:token:" + shopId);
        if (h == null || h.isEmpty() || h.get("access") == null) {
            return null;                      // 没存过 = 首次，保留 properties 值
        }
        return new TokenPair(h.get("access"), h.get("refresh"));
    }

    @Override
    public void save(RedisCommands<String, String> commands, long shopId,
                     String accessToken, String refreshToken, Long expireAtEpochSec) {
        String key = "shopee:shop:token:" + shopId;
        Map<String, String> cur = commands.hgetall(key);
        if (accessToken == null) { accessToken = cur.get("access"); }   // null = 保留旧值
        if (refreshToken == null) { refreshToken = cur.get("refresh"); }
        Map<String, String> patch = new HashMap<>();
        if (accessToken != null) { patch.put("access", accessToken); }
        if (refreshToken != null) { patch.put("refresh", refreshToken); }
        if (expireAtEpochSec != null) { patch.put("expires", String.valueOf(expireAtEpochSec)); }
        if (!patch.isEmpty()) { commands.hset(key, patch); }
    }
}

ShopeeClient client = ShopeeClientBuilder.fromProperties(props)
        .tokenStore(RedisTokenStore.of(existingConnection, new MyHashTokenCodec()))
        .build();
```

契约与 `TokenStore` 一致：

- `load` 返回 `null` = 没存过（首次，保留 properties 值）；抛异常 = 启动时按店记 WARN 并保留配置值
- `save` 的 `accessToken` / `refreshToken` / `expireAtEpochSec` **都可能是 null**
  （分别表示保留旧 access / 保留旧 refresh / 过期时间未知），实现必须处理 null
- 刷新后 save 失败只记 WARN，**不打断 API 调用**
- 不想走 SDK 的 Lettuce 连接（如自己用 Jedis / Spring Data Redis）时，可以跳过
  codec 直接实现 §8.4 的 `TokenStore` 接口

**案例 C：复用已有 Lettuce 连接（Spring 管理的共享连接等）**

`RedisTokenStore.of(connection, keyPrefix)`（双 key 明文）或
`of(connection, codec)`（任意 codec，含上面自定义的），再 `ShopeeClientBuilder.tokenStore(...)`。
`of()` 传入的连接由**调用方持有生命周期**，SDK 的 `close()` 不会关闭它：

```java
// 工程里已有共享的 Lettuce 连接（自建或 Spring Bean）：
ShopeeClient client = ShopeeClientBuilder.fromProperties(props)
        .tokenStore(RedisTokenStore.of(redisConnection, "shopee:token:"))
        // 或换任意 codec：RedisTokenStore.of(redisConnection, new MyHashTokenCodec())
        .build();
```

**通用注意（各案例都适用）**

- SDK 只读写自己的 token key；lock / backoff 之类的**瞬态 key 不由 SDK 管理**，
  不要指望 SDK 帮你创建或维护
- 自定义 codec 如果选择存过期时间（save 的 `expireAtEpochSec` 参数），是给**外部
  刷新器**看的：SDK 自己在内存里管过期，不读取也不使用该值，存不存由 codec 自定
- token 内容不解析、原样透传（16 进制串与 JWT 两种格式都合法）；refresh_token
  每次刷新都轮换，store 里的值必须跟上，否则下次刷新会用旧的

### 8.4 自定义 TokenStore

```java
public class MyTokenStore implements TokenStore {
    @Override
    public TokenPair load(long shopId) {
        // 返回 null 表示"还没存过"（保留 properties 文件值 = 首次状态）
        return null;
    }

    @Override
    public void save(long shopId, String accessToken, String refreshToken) {
        // refreshToken 可能为 null：表示沿用旧值，需自行保留
    }
}

ShopeeClient client = ShopeeClientBuilder.fromProperties(props)
        .tokenStore(new MyTokenStore())     // 优先于 tokenStoreSpec / 配置
        .build();
```

### 8.5 行为语义（四种模式一致）

1. **启动**：（配了 store 时）从 store 读每店最新 token 对，**覆盖** properties 值（store 为空则保留文件值）
2. **首次授权后**：`client.registry().updateTokens(shopId, at, rt)` 一次即可（内存生效 + 写 store）
3. **运行期**：自动刷新后新 token 对**自动写回** store（写失败只记 WARN，**不打断 API 调用**）
4. **重启后**：再读 store 最新值 → **永远无需重新授权**

配套钩子：

- `.tokenUpdateListener((shopId, at, rt) -> ...)` —— 挂自己的回调（与 store 写回**同时触发**，可并存；
  监听器抛异常会被吞掉并记日志，不会打断调用）
- `ShopeeClientBuilder.autoRefreshTokens(false)` 或 `shopee.auto-refresh-tokens=false` —— 关闭自动刷新

### 8.6 多实例部署（多机/多容器共享一个 token store）

**问题**：多个应用实例共享同一个 `token-store`，access_token 到期时各实例几乎同时收到
`common.error_auth`，同时调刷新接口。Shopee 的 refresh_token **一次性**（见 §8.7），
N 个实例并发刷新最多 1 个成功，其余 N-1 个的刷新必然失败（手里的 refresh_token
已被成功者轮换掉）——若不处理，这些实例将带着旧 token 卡死到重启。

SDK 分三层处理（①③ 内置，② 可选的宿主侧快路径）：

**① 自愈合（内置：配了 store 即自动生效，无需任何配置）**
刷新失败时自动重读 store 一次：若另一实例已把新 token 对写入（与内存值不同），
直接采用存储的 token 对、更新内存注册表并重试业务接口——**调用仍成功**，
失败的刷新不会抛给调用方。store 与内存一致（无人刷新）或 store 读取失败 →
回退原行为（返回 `common.error_auth`）。

**② 快路径（可选，宿主侧实现）** 不想让输家干等，可让赢家主动把刷新结果推给其它实例：

- **DB 版**：各实例轮询 `shopee_shop_token`（建议 5s），发现 `access_token` 与内存不同即
  `client.registry().updateTokens(shopId, at, rt)`（内存立即生效，不调任何接口）：

  ```java
  poller.scheduleAtFixedRate(() -> {
      TokenPair stored = store.load(shopId);
      ShopConfig cur = client.registry().require(shopId);
      if (stored != null && !stored.getAccessToken().equals(cur.getAccessToken())) {
          client.registry().updateTokens(shopId, stored.getAccessToken(), stored.getRefreshToken());
      }
  }, 5, 5, TimeUnit.SECONDS);
  ```

- **Redis 版**：赢家刷新成功后 PUBLISH（在 `tokenUpdateListener` 里加一行），输家订阅后
  执行同样的 `updateTokens`：

  ```java
  builder.tokenUpdateListener((shopId, at, rt) ->
          channel.publish("shopee:token:refresh", shopId + ":" + at + ":" + rt));
  // 订阅侧：长驻线程收到消息解析后 client.registry().updateTokens(shopId, at, rt)
  // （订阅回调在 Lettuce 回调线程上，勿在其中做阻塞操作）
  ```

**③ 刷新锁（内置 SPI）** `TokenRefreshCoordinator` —— 抢到锁的实例才调刷新接口；
抢锁失败的实例**等待 store 变化**（先查后睡：默认 500ms 间隔、最多 10s；若期间另一
实例已写入新 token 对则立即采用并重试业务接口，**不再调刷新**），超时后二次抢锁
（TTL 过期/持锁方崩溃），仍失败则降级为无锁刷新。锁在 `finally` 中释放（刷新失败
也释放、幂等）；锁操作抛异常一律捕获并降级无锁，**永不打断业务调用**。TTL 默认 10s，
持锁实例崩溃最多阻塞其它实例 10 秒。

| 实现 | 说明 |
|---|---|
| `DatabaseTokenRefreshCoordinator` | 锁表（任意 RDBMS，可与 `token-store` 共用 DataSource）：先 `INSERT`，主键冲突则 `UPDATE` 接管**已过期**的锁（原子）；释放 = `DELETE ... AND holder=<本实例>` |
| `RedisTokenRefreshCoordinator` | `SET <prefix><shopId> <holder> NX PX 10000` + Lua 比较删除（防止误删他人锁） |
| 自定义 | 实现 `TokenRefreshCoordinator`（`tryBeginRefresh` / `endRefresh`）+ `.refreshCoordinator(c)` |

```java
// DB 版：holderId = 实例唯一标识（主机名 / Pod 名 / UUID）
ShopeeClient client = ShopeeClientBuilder.fromProperties(props)
        .dataSource(myDataSource)   // token-store database 模式（多实例共享同一个库）
        .refreshCoordinator(new DatabaseTokenRefreshCoordinator(myDataSource, hostName))
        .build();

// Redis 版：syncCommands 来自同一 Lettuce 连接（可与 store 复用），key 前缀可传
RedisTokenRefreshCoordinator coord =
        new RedisTokenRefreshCoordinator(syncCommands, hostName);
```

锁表 DDL（建一次即可，标准 SQL 同 token 表）：

```sql
CREATE TABLE shopee_token_lock (
    shop_id    BIGINT PRIMARY KEY,
    holder     VARCHAR(64) NOT NULL,
    expires_at TIMESTAMP NOT NULL
);
```

行为矩阵：

| 场景 | 结果 |
|---|---|
| 单实例（不配协调器） | 正常刷新 + 写回 store，零额外开销 |
| 多实例、一次刷新成功 | 其它实例经 ①自愈合 / ③等锁 采用新 token，业务调用全部成功 |
| 多实例、刷新全部失败（限流/平台异常） | ①自愈合无新值可取，照常返回 `common.error_auth`（②快路径此时也无济于事，只能等重试） |
| 持锁实例崩溃 | TTL 10s 内其它实例被阻塞，之后自动接管 |
| 刷新成功但 store 写失败 | 内存立即生效；save 按 1s/5s/30s 退避重试，3 次后 WARN 放弃（不影响当前调用） |

> **单实例部署完全不需要本节**：配 store 后 ① 自动生效，②③ 均只在多进程/多容器/多机时配置。

### 8.7 Shopee 平台 token 语义（官方文档核实）

§8.6 多实例设计的依据，摘自 Shopee 官方文档
（[Developer Guide 20 — Token 说明](https://open.shopee.com/developer-guide/20)，
本 SDK 编写时逐条核实；原文英文）：

| 语义 | 内容 | 来源 |
|---|---|---|
| access_token 有效期 | 约 4 小时（`expire_in` 示例值 14400），有效期内可多次调用 | 官方文档 ✓ |
| 刷新后旧 token | **新 access_token 生成后，旧 access_token 仍继续有效 5 分钟**——这个重叠窗口正是吸收多实例刷新风暴的缓冲 | 官方文档 ✓（原文：*"After a new access_token is generated, the previous access_token will remain valid for another 5 minutes"*） |
| refresh_token 一次性 | **每个 refresh_token 有效期 30 天，且只能被一个 shop_id 或 merchant_id 使用一次**——一次成功刷新后旧 refresh_token 立即失效（"后刷新者必失败"的根源） | 官方文档 ✓（原文：*"Each refresh_token is valid for 30 days, and can only be used once by either a shop_id or merchant_id"*） |
| 重新授权 | 重新授权生成新 token 对，旧对失效 | 官方文档 ✓ |
| 主账号多店铺 | 初次授权得到一套 token，可服务多个店铺；某店铺首次刷新后转为该店铺独立的 token 对 | 官方文档 ✓ |
| 旧 refresh_token 4 小时宽限 | 轮换后旧 refresh_token 最长 4 小时内仍可再用；宽限期内重复提交同一旧 refresh_token 幂等重发同一新对；新 refresh_token 一旦使用则旧者提前失效 | ⚠️ **仅官方 AI Assistant 口头答复**，书面文档未记载——仅供参考，**正确性不得依赖它** |

> **结论**：平台书面保证只有"5 分钟重叠 + refresh 一次性"两条。SDK 的正确性因此
> **不依赖**未记载的 4 小时宽限：即使按最坏情况（宽限不存在、旧 refresh_token
> 立即失效），①自愈合 + ③刷新锁 的组合仍保证多实例下每次刷新风暴只有一个成功刷新，
> 其余实例自动采用赢家写入 store 的新 token 对。

---

## 9. 多店铺 / 多站点

- **一个 partner 凭证 + N 个店铺**：`shopee.shops[N].*` 逐个声明；每个店铺可挂**不同站点**
  （`sg` 店走 international、`cn` 店走 china 完全合法）
- **寻址**：`orderApi.getOrderList(req, 1001094L)` 按 shopId，或
  `orderApi.getOrderList(req, "sg-main-shop")` 按别名
- **运行时解析**：每次调用由 `ShopRegistry.target(scopeId|name)` 产出 `ShopTarget`
  （该店 host + 当前 token），token 刷新后**就地更新**（volatile），所有并发调用立即可见
- **手工操作注册表**：

```java
ShopRegistry r = client.registry();
r.allShops();                 // 全部 ShopConfig（不可变视图）
r.hasShop(1001094L);          // 按 id / r.hasShop("sg-main-shop") 按别名
r.require(1001094L);          // 取 ShopConfig，没有则抛 IllegalArgumentException
r.target("sg-main-shop");     // 取 ShopTarget（host + 当前 token）
r.updateTokens(1001094L, newAt, newRt);   // 授权/手工换 token（null 保留旧值）
r.partnerId();  
r.partnerKey(); 
r.isAutoRefreshTokens();
```

- **无 registry 模式**：完全不配店铺（properties 不写 `shops`、builder 不调 `addShop`/`registry`）
  得到纯凭证客户端，只能用 7.1 的"显式 token"风格调用；此时 `client.registry()` 抛
  `IllegalStateException`，`client.hasRegistry()` 为 false
- **跨组件共享**：同一 `ShopRegistry` 实例传给多个 `ShopeeClientBuilder`，token 刷新全局一致

---

## 10. Spring Boot 接入（4 种）

> 本章是 Spring Boot 接入的完整指南：OAuth 回调 Controller 写法见第 6 章，分页 Service 循环见 §7.2，
> token 表建表 SQL 见 §8.2。

**① `@Bean` + 读 classpath 文件（最简单，无 profile 拆分时）**

```java

@Bean
public ShopeeClient shopeeClient() throws IOException {
    return ShopeeClientBuilder
            .fromClasspathProperties("application.properties")   // yml 工程用 fromClasspathYaml
            .build();
}
```

**② `@Bean` + 从 `Environment` 收集（推荐：profile 覆盖 / 环境变量 / 命令行参数全生效）**

```java
// ShopeePropsBinder：从 Spring Environment 收集 shopee.*（一次性放进工程）
final class ShopeePropsBinder {
    static Properties bind(ConfigurableEnvironment env, String prefix) {
        String p = prefix.endsWith(".") ? prefix : prefix + ".";
        Map<String, String> found = new LinkedHashMap<String, String>();
        for (PropertySource<?> ps : env.getPropertySources()) {
            if (!(ps instanceof EnumerablePropertySource)) continue;
            for (String name : ((EnumerablePropertySource<?>) ps).getPropertyNames()) {
                if (name.startsWith(p) && !found.containsKey(name)) {   // 先命中 = 优先级最高
                    Object v = ps.getProperty(name);                    // 原始值，${ENV_VAR} 由 SDK 展开
                    if (v != null) found.put(name, String.valueOf(v));
                }
            }
        }
        Properties props = new Properties();
        props.putAll(found);
        return props;
    }

    private ShopeePropsBinder() {
    }
}

@Configuration
public class ShopeeConfig {
    @Bean
    public ShopeeClient shopeeClient(ConfigurableEnvironment env, DataSource dataSource) {
        return ShopeeClientBuilder.fromProperties(ShopeePropsBinder.bind(env, "shopee"))
                .dataSource(dataSource)   // token-store.type=database 时必传
                .build();
    }
}
```

好处：`application-prod.yml` 覆盖、环境变量、命令行参数（`--shopee.host=sandbox`）自动生效。

**③ database 模式 + DataSource 注入**：即 ② 里的 `.dataSource(dataSource)`——
Spring Boot 配好 `spring.datasource.*` 后，注入的 `DataSource` 直接复用（SDK 不引入驱动/连接池）。

**④ `@ConfigurationProperties` 直接绑定 builder（顶层键）**

builder 每个 fluent setter 都有 `setXxx` 别名，所以可以直接绑：

```java

@Bean
@ConfigurationProperties(prefix = "shopee")
public ShopeeClientBuilder shopeeClientBuilder() {
    return new ShopeeClientBuilder();
}
// shopee.partner-id / partner-key / host / connect-timeout-ms / read-timeout-ms /
// auto-refresh-tokens 自动绑到 setPartnerId / setPartnerKey / setHost / ...
```

注意：`shops[N].*`（索引化列表）走不了 JavaBean 属性绑定，店铺仍走 ①② 的
`fromProperties`/`fromClasspathYaml` 入口或 `addShop(...)`。

---

## 11. 扩展新接口（三步模板）

每个官方模块一个门面类（`io.github.liroxlabs.shopee.api.<module>`），接口 1:1 方法名。
`<module>` 以 [api-list.md](api-list.md) 的**官方模块名**命名（小写、去分隔符），**而非 API 路径前缀**——如
Chat→`chat`（路径 `v2.sellerchat.*`）、BrandPortal→`brandportal`（路径 `v2.principal.*`）、Public→`publicapi`（`public` 为关键字）。
新增固定三步（参照 `api/order/` 的既有实现）：

**1. 请求模型**（`api/<module>/model/request/XxxRequest`）：字段 + Builder + 校验；
GET 接口实现 `toQueryParams()`（snake_case Map，null 字段不发），POST 接口字段直接作为 JSON body。

**2. 结果模型**（`api/<module>/model/response/XxxResult`）：Java 驼峰字段名（自动映射 snake_case，未知字段自动忽略）；
推荐加 Lombok：`@Getter @Setter @ToString @EqualsAndHashCode`。

**3. 门面方法**（`ShopeeXxxApi`，三种调用风格 + 一个私有实现）：

```java
public class ShopeeXxxApi {

    private static final String PATH_XXX = "/api/v2/xxx/yyy";

    private final ShopeeClient client;

    public ShopeeXxxApi(ShopeeClient client) {
        this.client = client;
    }

    /** 显式 token（无需 registry）。 */
    public ShopeeApiResponse<XxxResult> xxx(XxxRequest request, long shopId, String accessToken) {
        return xxx(request, ShopTarget.of(shopId, accessToken));
    }

    /** 按 shopId 从 registry 解析。 */
    public ShopeeApiResponse<XxxResult> xxx(XxxRequest request, long shopId) {
        return xxx(request, client.registry().target(shopId));
    }

    /** 按店铺别名从 registry 解析。 */
    public ShopeeApiResponse<XxxResult> xxx(XxxRequest request, String shopAlias) {
        return xxx(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<XxxResult> xxx(XxxRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_XXX, ApiType.SHOP, target.getScopeId(), request);   // GET 接口改用：
        // ShopeeApiRequest.get(PATH_XXX, ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, XxxResult.class);
    }
}
```

要点：

- 方法名 = 官方端点名 camelCase（`get_order_list` → `getOrderList`）
- `ApiType`：SHOP（`shop_id`）/ MERCHANT（`merchant_id`）/ PUBLIC（无 token）
- 分页、15 天窗口等接口限制在请求模型的 `validate()` 里提前抛 `IllegalArgumentException`，
  让调用方在发网络请求前就发现参数问题
- **包放置约定**：模块自己的枚举放 `api/<module>/enums/`（不放 request/response）；
  其他模块也会用到的类型（如 `Pagination` 嵌套分页、`TimeRangeField` 时间范围字段、
  `ResponseOptionalFields` 可选响应字段、`Geolocation` 经纬度）放 `api/common/`，
  避免模块之间互相依赖（参照 Order 模块的既有结构）

**特殊响应形态**（Order 模块已踩过，新增接口遇到时照抄）：

- **信封里数据字段不是 `response`**：payload 在信封顶层某字段（如
  `get_buyer_invoice_info` 的 `invoice_info_list`、FBS 两接口的 `result_list`）时，
  用 `ShopeeApiRequest.builder()...dataField("invoice_info_list")` 覆盖。
- **payload 本身就是数组**：该字段直接是 JSON 数组（无包装对象）时，结果 DTO
  继承 `ArrayList<Entry>`（无参构造 + 泛型超类），`client.execute(..., XxxResult.class)`
  即可（参见 `GetBuyerInvoiceInfoResult` / `GenerateFbsInvoicesResult` /
  `GetFbsInvoicesResult`）。
- **`error` 是数字 0**：FBS 两接口成功时 `error: 0`（整型）——core 的
  `parseEnvelope` 已把数字 0 当成功，`error_msg` 兜底到 `message`。
- **文件上传**（multipart/form-data）：请求 DTO 实现 `toMultipart()` 产出
  `MultipartForm`（文本字段 + 一个二进制 part），`ShopeeApiRequest.builder()...
  .multipart(form).build()`，POST-only；见 `upload_invoice_doc`。
- **二进制下载**（成功响应是文件而非 JSON）：用 `ShopeeClient.download(target,
  apiRequest)` 返回 `BinaryHttpResponse`（原始字节 + Content-Type），门面返回
  `byte[]`；见 `download_invoice_doc`（注意：下载路径不做 token 自动刷新）。
- **无 payload 响应**（`unsplit_order`/`set_note`/`upload_invoice_doc`）：
  `client.execute(target, apiRequest, Void.class)`，`resp.getData()` 为 null。
- **字段类型不一致**：同一个字段在不同接口/样例里可能是标量或数组（如
  `product_location_id`）——JsonMapper 已开 `ACCEPT_SINGLE_VALUE_AS_ARRAY`，
  结果 DTO 一律用 `List<T>` 收最稳。

---

## 12. 测试

| 手段                   | 用法                                                                                                           |
|----------------------|--------------------------------------------------------------------------------------------------------------|
| **时钟注入**             | `ShopeeClientBuilder.clock(() -> fixedUnixSeconds)` —— 固定签名时间戳，测试可复现                                         |
| **时间戳覆盖**            | `ShopeeApiRequest.withTimestamp(123L)` —— 单请求固定 timestamp                                                    |
| **Mock HTTP server** | 本地起 `com.sun.net.httpserver.HttpServer`（SDK 自带测试就是这么做的），`host("http://127.0.0.1:port")` 指过去，可端到端验证签名/信封/自动刷新 |
| **H2 内存库**           | `DatabaseTokenStore` 的 load/save 用 H2（`com.h2database:h2`, test scope）端到端测                                   |
| **沙箱环境**             | `host("sandbox")` / `sandbox-china` 用沙箱凭证联调                                                                  |
| **签名黄金向量**           | 参照 `ShopeeSignerTest`：固定输入断言 HMAC-SHA256 输出，保证签名实现不漂移                                                        |

SDK 当前 119 个测试类 / 482 个用例（签名、DTO 校验、JSON 映射、URL、registry、
properties 解析、H2 store、mock Lettuce store、客户端端到端、构建器、
Order 模块 19 个请求 DTO 单测 + 23 个接口端到端用例，
Product 模块 65 个接口端到端 + 54 个 DTO 单测，
Shop 模块 9 个接口端到端 + 5 个 DTO 单测，
Voucher 模块 6 个接口端到端 + 6 个 DTO 单测，
Chat 模块 18 个接口端到端 + 9 个 DTO 单测），
`mvn test` 全量回归约 15 秒。

---

## 13. 常见问题（FAQ）

**Q1：启动后提示 token 无效（`common.error_auth`）？**
配了 refresh-token 时 SDK 会自动刷新重试；仍然失败说明 refresh token 已彻底失效
（被撤销/被其他实例轮换），需要重新走第 6 章 OAuth。生产务必配 token-store
（database/redis），否则多实例/重启后旧 refresh token 会互相作废。

**Q2：多实例部署会不会 token 互相冲掉？**
refresh token 每次刷新都会轮换——多实例**必须**共享同一个 token-store（同一个库/Redis），
且 SDK 的写回是"刷新即写"。若某实例刷新失败，其他实例下次 `common.error_auth` 时重试即可。

**Q3：`time_from/time_to` 报错 `order.order_list_invalid_time`？**
窗口超过 15 天（或 `timeTo < timeFrom`）。SDK 的 `build()` 已本地拦截，
若在运行时收到说明用的是低层 `execute` 绕过了 DTO——按错误信息改时间窗。

**Q4：YAML 入口报 `snakeyaml` 相关错误？**
纯 Java 工程缺 optional 依赖，按 4.3 节加 `org.yaml:snakeyaml`；Spring Boot 工程自带，不会发生。

**Q5：redis 模式报 `config_parse_error: requires the optional dependency ... lettuce-core`？**
按 8.3 节在使用方工程加 `io.lettuce:lettuce-core` 依赖（Spring Boot 工程通常已传递引入）。

**Q6：`token-store.type=database` 报 "requires a DataSource"？**
properties 里带不了 DataSource 对象，必须代码追加：`ShopeeClientBuilder.fromProperties(props).dataSource(ds).build()`。

**Q7：IDE 里 Lombok 注解标红/找不到生成的 getter？**
IntelliJ：Settings → Build → Compiler → Annotation processors → 勾选 Enable annotation processing
（Lombok 插件内置）。Maven 构建不受影响（`annotationProcessorPaths` 已配置）。

**Q8：金额/数量怎么取？**
Shopee 金额是字符串（`"35.00"`），DTO 用 `String` 接收，展示层再格式化；不要转 double 参与运算。

**Q9：怎么拿到原始响应 JSON？**
`ShopeeApiResponse.getRawBody()`。

**Q10：能关掉自动刷新吗？**
`shopee.auto-refresh-tokens=false` 或 `ShopeeClientBuilder.autoRefreshTokens(false)`；
关闭后 `common.error_auth` 会原样返回给业务，由你处理。

**Q11：`addShop` 和 `registry(...)` 能一起用吗？**
不能，混用 `build()` 直接抛 `IllegalArgumentException`（二选一）。

**Q12：配置前缀必须是 `shopee` 吗？**
不是。`fromXxx(props, "myapp.shopee")` 可整体换前缀；relaxed binding 让
`partner-id`/`partnerId`/`partner_id` 等价。

---

## 14. 推送接收（inbound）：Shopee 推数据给你

Shopee 会把业务变化（订单状态、包裹、售后、Webchat 消息、库存…）**主动 POST**
到你的回调 URL。本模块（`api/push/inbound/`，35 个 topic / 8 大分类）负责
**验签 + 信封解析 + topic 路由 + 强类型 payload**；SDK 不监听端口，
宿主应用只需接一个 HTTP 端点（约 5 行，见 §14.2）。

> 与出站推送配置的区别：`ShopeePushApi`（4 个 `v2.push.*` 端点：set/get 推送配置、
> 丢失推送查询/确认消费）是**你去调 Shopee**，用来订阅 topic / 对账丢失的推送；
> 本章是 **Shopee 调你**。两者独立，先出站订阅、再入站接收。

### 14.1 平台语义（必读）

- **3s 响应时限**：Shopee 期望 3 秒内收到响应 → 端点**立即返回 HTTP 200**，
  重逻辑（落库 / 调 API / 发通知）全部异步做
- **重试 3 次**（300s / 1800s / 10800s）：HTTP 非 200、超时、**甚至验签失败**
  都会触发重试 → 被拒（rejected）的推送也应回 200，但要**记日志 + 告警**
  （验签失败是安全信号，不是普通错误）
- **无顺序保证、可能重复**：同一推送最多到达 4 次（1 次原始 + 3 次重试），
  按 payload 业务键（`order_sn`、`package_id`…）幂等去重
- **推送只是通知**：payload 告诉你"变了"，不是全量最新状态 → 收到后调对应
  查询接口（如 `get_order_detail`）回查最新值

### 14.2 接回调端点（约 5 行）

```java
// 一次构建，全应用共用（无状态、线程安全）
PushReceiver receiver = new PushReceiver(partnerKey); // app 的 partner key，与出站 API 签名同一个

@PostMapping("/shopee/push/callback")
public void onPush(HttpServletRequest req) throws IOException {
    // ① 原始 body：必须按收到的字节读，禁止经框架参数解析 / JSON 再序列化
    //    （签名覆盖这串精确字节，多一个空格都不验得过）
    String body = StreamUtils.copyToString(req.getInputStream(), StandardCharsets.UTF_8);

    // ② 验签 + 路由 + 解析（纯 CPU，毫秒级）
    PushResult<Object> result = receiver.handle(
            req.getRequestURL().toString(),  // ③ 签名用的精确 URL（scheme://host:port/path）
            body,
            req.getHeader("Authorization")); // ④ 签名头

    // ⑤ accepted → 异步分发；rejected → 记日志告警
    if (result.isAccepted()) {
        onPushEvent(result.getEvent());
    } else {
        log.warn("shopee push rejected: {} body={}",
                result.getRejectReason(), result.getRawBody());
    }
    // 无论 accepted / rejected 都直接返回 200（void 处理器默认即 200）
}
```

验签公式（`PushVerifier`）：`Authorization` 头 =
`HMAC-SHA256(key = partnerKey, data = callbackUrl + "|" + rawBody)` 的小写 hex；
比较用 `MessageDigest.isEqual`（**常量时间**，防时序侧信道）。

本地调试：`PushVerifier.sign(url, body, partnerKey)` 自己算合法签名，
用 `curl -H "Authorization: <sign>" --data @body.json <url>` 打端点即可
（`docs/api-docs/push/` 有各 topic 的 payload 样例可当 body）。

### 14.3 事件分发（PushEvent → 业务）

`PushEvent<T>` 字段：`topic`（`PushTopic` 枚举）/ `data`（强类型 payload，
`api/push/inbound/payload/` 下 35 个 DTO）/ `code`（信封原值）/
`shopId`（店铺授权类推送用 `partnerId`）/ `timestamp`（epoch 秒）/ `rawBody`。

```java
private void onPushEvent(PushEvent<?> event) {
    switch (event.getTopic()) {
        case ORDER_STATUS:                       // code=3
            OrderStatusPushData d = (OrderStatusPushData) event.getData();
            asyncExecutor.submit(() -> handleOrderStatus(event.getShopId(), d));
            break;
        case WEBCHAT:                            // code=10
            ...
        default:
            // 其余 topic 见 §14.5 表；新 topic 上线前会先 unknown_topic_code
    }
}
```

`PushResult` 上有便捷访问器 `getTopic()` / `getData()` / `getShopId()` /
`getPartnerId()` / `getTimestamp()`（rejected 时均为 null）。

### 14.4 拒绝原因（rejected → 记日志 + 告警）

| rejectReason                    | 含义                               |
|---------------------------------|----------------------------------|
| `invalid_signature`             | Authorization 缺失或不匹配 —— **安全事件** |
| `malformed_json`                | body 不是 JSON 对象                  |
| `missing_code` / `invalid_code` | 信封缺 `code` / `code` 非整数          |
| `unknown_topic_code=<code>`     | code 不在已知 35 个机制内（平台新 topic 先行）  |
| `parse_error: <detail>`         | `data` 与该 topic 的 payload 结构不匹配  |

### 14.5 topic 一览（35 个 / 8 大分类）

| 分类                          | topic（envelope code）                                                                                                                                                                                                                                |
|-----------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Shopee Push（6）              | shop_authorization(1) / shop_authorization_canceled(2) / shopee_updates(5) / open_api_authorization_expiry(12) / shop_penalty_update(28) / video_upload_result(38)                                                                                  |
| Order Push（9）               | order_status(3) / order_trackingno(4) / shipping_document_status(15) / booking_status(23) / booking_trackingno(24) / booking_shipping_document_status(25) / package_fulfillment_status(30) / courier_delivery_binding_status(37) / package_info(47) |
| Return Push（1）              | return_updates(29)                                                                                                                                                                                                                                  |
| Marketing Push（2）           | item_promotion(7) / promotion_update(9)                                                                                                                                                                                                             |
| Product Push（7）             | reserved_stock_change(8) / video_upload(11) / brand_register_result(13) / violation_item(16) / item_price_update(22) / item_scheduled_publish_failed(27) / v2.ssp_update(48)                                                                        |
| Webchat Push（1）             | webchat(10)                                                                                                                                                                                                                                         |
| Consignment Service Push（4） | supplier_create_product(18) / supplier_product_review_result(19) / purchase_order(20) / inbound_status(21)                                                                                                                                          |
| FBS Push（5）                 | fbs_br_invoice_issued(31) / fbs_br_invoice_error(33) / fbs_br_block_shop(34) / fbs_br_block_sku(35) / fbs_sellable_stock(36)                                                                                                                        |

完整目录与 payload 字段见 [api-list.md](api-list.md) 的 Push 章节；
内部流程（逐步、含类级细节）见 [feature-overview.md](feature-overview.md) 的推送接收端条目。

### 14.6 常见坑

- **先回 200 再干活**：同步做重活超过 3s → 触发重试 → 业务重复
- **幂等**：按业务键去重（同一事件 4 次内到达合法）
- **不要把推送当状态源**：回查对应查询 API 才是最终一致
- **partnerKey 必须与出站一致**：推送签名用的是 app 的 partner key；
  配错 → 所有推送 `invalid_signature`
- **一个端点服务所有店铺**：`shop_id` 在信封里，无需按店开端点
  （店铺授权/取消类推送是 `partner_id`，无 `shop_id`）

---

## 15. 扩展口子一览（共19个）

SDK 共开放 19 个自定义口子。**完整清单（含源码位置）的唯一事实源是
[feature-overview.md](feature-overview.md) 第 7 章**；本节是速查索引，
每个口子在本手册都有具体示例。

**接口级（组件替换 / 回调挂点）**：
- 自定义 token 存储（`tokenStore`，§8.4）
- 任意 JDBC DataSource（`dataSource`，§8.2）
- 复用已有 Lettuce 连接（`RedisTokenStore.of`，§8.3）
- 自定义 Redis key/value 格式（`RedisTokenCodec`，§8.3）
- token 刷新回调 （`tokenUpdateListener`，§8.5）
- 预构建店铺集合（`registry`，§4.4 形态③）
- 时钟注入（`clock`，§12）
- 低层调任意 v2 端点（`ShopeeApiRequest` + `execute`/`executeRaw`，§7.4）
- 手动接管刷新（`autoRefreshTokens(false)` + `auth()`，§6）
- 多实例刷新锁（`refreshCoordinator` + 内置 DB/Redis 实现，§8.6）

**参数级（传值调行为）**：
- 配置来源与前缀（7 入口 × `prefix`，§3、§4）
- 任意网关 `host`/按店 `site`（§5） 
- 代理 `proxy`（§4.4）
- 跳过证书校验 `ignoreSslCheck`（§4.4）
- 连接/读超时 （§4.4）
- 代码指定店铺 `addShop`/`ShopConfig.of`（§4.4）
- 代码指定 store `tokenStoreSpec`（§8）
- 授权任意网关（`auth()` host 重载，§6） 
- 门面方法 3 种调用风格（显式 token 无需 registry，§7.1）

**故意不开放的边界**：
- HTTP 客户端（`HttpURLConnection` 写死）、JSON 约定（snake_case / 忽略未知字段 / 空值不发送）、签名算法（v2 规范）、错误模型与枚举值。