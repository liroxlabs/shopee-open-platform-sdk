# Shopee Open Platform SDK (Java) 使用指南

Shopee 开放平台 **v2** 接口的 Java 客户端 SDK。薄客户端 + 强类型门面 + 多店铺配置，
签名 / HTTP / JSON / token 生命周期全部自动处理，作为 jar 被业务工程引用。

- **Maven 坐标**：`io.github.liroxlabs:shopee-open-platform-sdk:1.0.0`
- **运行环境**：JDK 8+
- **依赖**：`jackson-databind`（JSON）、`slf4j-api`（日志门面，实现由你的工程提供）
    + `lettuce-core`（optional，仅 redis 模式需要）
    + `snakeyaml`（optional，仅 YAML 配置入口需要；Spring Boot 工程自带）
    + `lombok`（provided，仅编译期：实体类访问器由注解生成，不传递给使用方）
- **配置方式**：业务工程的 `.properties`（前缀 `shopee`，Spring Boot 的
  `application.properties` 直接可用）或代码硬编码
- **已实现接口**（**31 个模块、474 个接口**，全部经本地 mock 服务端到端测试）
    + **推送接收端（inbound）35 个 topic / 8 大分类全量支持**：

    - **商品**：Product 65（类目/品牌/商品列表与详情、属性、上下架、改价改库存、
      批量任务、组合装、变体、SPU/SSP 等）、GlobalProduct 33（跨境商品发布）、
      ShopCategory 7（店铺类目增删改查 + 类目商品维护）、TopPicks 4（Top Picks
      精选集合增删改查）
    - **交易**：Order 22（订单列表/详情、包裹、拆单/合单、取消、备注、买家发票、
      处方核验、预约单、FBS 发票、预估取消金额等）、Returns 15（售后单查询/回复/
      协商/拒绝、退货物流、证明图片）、FBS 4（BR：店铺报名/封禁状态、发票失败、
      SKU 封禁状态）
    - **营销**：Voucher 6、Discount 12（商品折扣 + SIP 店铺折扣）、
      ShopFlashSale 11（闪购场次/商品/时间段）、Add-On Deal 14（加购优惠主商品/
      子商品）、Bundle Deal 10（捆绑销售活动/商品）、Follow Prize 6（关注有礼活动）
    - **物流与履约**：Logistics 50（渠道/仓库/运费模板/包裹/批量发货/取件/投递/
      发货单/自提柜/退货地址等）、FirstMile 18（首公里取件）、SBS 6（BR 仓：
      绑定仓/实时库存/效期/库龄/库存流水/履约映射库存）
    - **店铺与商家**：Shop 9（店铺信息/资料、仓库、通知、品牌授权、BR 入驻、假期
      模式）、Merchant 6（商家信息/店铺列表/仓库/仓库可用店铺/预付账户，
      merchant_id 鉴权域）、AccountHealth 6（店铺绩效、指标明细、罚分/处罚历史、
      问题商品/迟发货订单）、Installation 2（安装服务商接单/OTP 校验，
      partner 级签名）
    - **资金**：Payment 18（账单/结算/佣金/预付账户/分期/收入文件下载等）、
      AMS 36（商家账户：营销活动/预算/商品/白名单等）
    - **消息与媒体**：Chat 18（会话/消息收发、置顶/静音/已读、图片/视频上传、
      自动回复、消息撤回、CSAT 明细）、Push 4（推送配置管理：set/get 推送配置、
      丢失推送查询/确认消费）、
      MediaSpace 6（视频分片上传 init/part/complete/result/cancel + 图片上传）、
      Media 6（图片上传 + 视频分片上传流程）、Video 15（视频内容管理）、
      Livestream 25（直播：场/流/商品/礼物等）
    - **广告**：Ads 23（广告：计划/自动商品广告/素材等，2 个接口官方文档已下线）
    - **数据与授权**：Public 6（OAuth token 获取/刷新、店铺/商家列表、IP 白名单）、
      BrandPortal 11（品牌门户，principal_id 鉴权域）
    - **推送接收（inbound，35 个 topic / 8 大分类）**：Shopee → 你的回调 URL 的
      推送接收组件 —— `ShopeePushVerifier`（HMAC-SHA256 签名校验，`Authorization`
      头 = hex(HMAC-SHA256(pushPartnerKey, url + "|" + 原始请求体))；push key 与出站
      API key 独立，`shopee.push-partner-key`，2025-02 起）+ `ShopeePushEvent`
      信封（data/shop_id/partner_id/code/timestamp）+ `ShopeePushTopic` 35 机制枚举
      （envelope code → 强类型 payload）+ `PushReceiver`（验签 → 路由 → 解析，
      35 个强类型 payload DTO；支持 key 轮换：宽限期双 key 验签 + provider 自愈）。
      SDK 不监听端口，宿主应用提供回调端点（约 5 行
      接线；接线代码、事件分发示例与平台语义见使用手册 §14，内部流程见
      feature-overview.md 推送接收端条目）；注意 3s 响应时限 / 3 次重试 /
      无顺序保证 / 可能重复（去重靠业务键）
    - **未实现（官方文档 2026-11 已下线，无规格可依据）**：Buybox 5（BR）、
      BusinessInsights 1（BR）、Ads 2
    - 全部官方接口目录与实现状态（含 35 个推送 topic 清单）见
      [docs/api-list.md](docs/api-list.md)；推送文档快照见 `docs/api-docs/push/`

> **建包规则**：上述每个模块在 `api/` 下对应一个**以模块名命名**的包（小写、去分隔符）——
> **按模块建包，不按 API 路径前缀**：Chat→`chat`（路径 `v2.sellerchat.*`）、BrandPortal→`brandportal`（路径
> `v2.principal.*`）、Public→`publicapi`（`public` 为 Java 关键字）。详见 [docs/feature-overview.md](docs/feature-overview.md)「包结构」。

---

## 一、5 分钟上手

**1. 装 jar 到本地仓库**（本目录执行一次）：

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

**3. 业务工程 `application.properties` 加配置**：

```properties
shopee.partner-id=80001
shopee.api-partner-key=${SHOPEE_API_PARTNER_KEY}
# shopee.push-partner-key=${SHOPEE_PUSH_PARTNER_KEY}  # 可选：推送验签 key（接收推送才需要）
shopee.host=china
shopee.shops[0].name=sg-main-shop
shopee.shops[0].shop-id=1001094
shopee.shops[0].site=international
shopee.shops[0].access-token=${SHOPEE_SG_ACCESS_TOKEN}
shopee.shops[0].refresh-token=${SHOPEE_SG_REFRESH_TOKEN}
```

**4. 建客户端（全局单例，线程安全）**：

```java
Properties props = new Properties();
try (InputStream in = getClass().getResourceAsStream("/application.properties")) {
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
        .timeFrom(now - 3600)                       // 最近 1 小时（窗口最大 15 天）
        .timeTo(now)
        .pageSize(50)
        .responseOptionalFields(ResponseOptionalFields.ORDER_STATUS)
        .build();

ShopeeApiResponse<GetOrderListResult> resp = orderApi.getOrderList(req, "sg-main-shop");
if (resp.isSuccess()) {
    resp.getData().getOrderList().forEach(o -> System.out.println(o.getOrderSn()));
    // 分页：resp.getData().isMore() 为 true 时，把 resp.getData().getNextCursor()
    // 传给下一页请求的 .cursor(...)
} else {
    // 业务错误：resp.getError() / getMessage() / getRequestId()（requestId 用于提工单）
}
```

> 速览之外的所有细节（配置键全表、网关选择、授权、错误处理、token 持久化、
> Spring Boot 接入）都在 [docs/usage-example.md](docs/usage-example.md)。

---

## 二、接入清单（从零到上线）

| 步骤 | 做什么                                      | 详细位置       |
|----|------------------------------------------|------------|
| 1  | `mvn clean install`，业务工程加依赖              | 本章 + 三     |
| 2  | 配 partner 凭证 + `shopee.host`（按服务部署位置选网关） | 使用手册 §3、§5 |
| 3  | 每个店铺走一次 OAuth 授权，拿到 token 对              | 使用手册 §6    |
| 4  | token 入库（配 `token-store`；已有 token 缓存结构不同可实现 `ShopeeRedisTokenCodec` 复用，见 §8.3），启动时自动加载、刷新自动写回；**多实例部署**加刷新锁 + 自愈合（见 §8.6/§8.7） | 使用手册 §8（redis 全部案例见 §8.3，多机部署见 §8.6） |
| 5  | 业务代码按"三种调用风格"调接口                         | 使用手册 §7.1  |
| 6  | 上线后按错误码表处理业务错误                           | 使用手册 §7.3  |
| 7  | （可选）订阅推送 topic：暴露回调端点 + 约 5 行接线 `PushReceiver`（验签/路由/解析全自动） | 使用手册 §14  |

> 「使用手册」= [docs/usage-example.md](docs/usage-example.md)

> 各配置项（partner key / token / 刷新锁）该放 Nacos / Redis / 数据库、单机与多机
> 部署的存储选型，见使用手册 §16。

---

## 三、构建与测试

```bash
mvn test       # 1142 个单元测试（签名黄金向量（含推送签名）+ 全部 31 个模块的本地 mock HTTP server 端到端 + 35 个推送接收 topic 路由/解析 + H2 数据库端到端（token 表 + 刷新锁表）+ mock Lettuce 连接（含自定义 codec 键值行为）+ 多实例 token 自愈合/刷新锁）
mvn package    # jar + sources jar
mvn install    # 装入本地仓库供业务工程引用
```

> 实体类（ShopeeApiResponse / ShopeeApiRequest / GetOrderListRequest / GetOrderListResult /
> OrderListItem / TokenResult / TokenPair / ShopTarget / HttpResponse / ShopConfig /
> TokenStoreSpec）的访问器由 **Lombok** 注解生成（`provided` 依赖，不传递给使用方）；
> Maven 已配置 `annotationProcessorPaths`，各 JDK 版本构建行为一致。
> IDE 中需开启 Lombok 注解处理（IntelliJ 内置 Lombok 插件，确认
> Settings → Build → Compiler → Annotation processors → Enable 已勾选）。
> 约定：持 token 的类（ShopTarget / TokenPair / ShopConfig / TokenResult）`toString()`
> 已排除敏感字段；`ShopeeApiResponse` 的 `toString()/equals()` 排除 `rawBody`。
>
> **模型布局约定**：各业务模块 `model/request/`（请求 DTO，Builder + validate()）与
> `model/response/`（响应 DTO）；模块内跨端点共享的实体（同形重复）提取到
> `<module>/model/common/`（27 个，如 `product/model/common/DimensionEntry`、
> `logistics/model/common/DayOperatingHoursEntry`）；跨模块共享类型在 `api/common/`
> （Geolocation / Pagination / ResponseOptionalFields / TimeRangeField）。
> **升级注意（源码不兼容）**：原先定义在请求/响应类内部的 27 组同形嵌套实体已提升为
> `<module>/model/common/` 顶层类——引用旧嵌套路径的代码（如 `AddItemResult.DimensionEntry`、
> `UpdateOperatingHoursRequest.WeeklyOperatingHoursEntry`）请改为新包路径（如
> `product.model.common.DimensionEntry`、`logistics.model.common.WeeklyOperatingHoursEntry`）；
> 序列化字段名与结构完全不变，474 个接口行为零变化。

---

## 四、安全建议

- SSL 证书校验**默认开启**；`ignoreSslCheck(true)` 仅私有 CA 环境用，生产慎用
- 密钥用 `${ENV_VAR}` 占位放环境变量/配置中心；填了真实值的 properties 不提交 git
  （`config/shopee.properties` 已 gitignore）
- 生产必配 `token-store`（使用手册 §8），否则重启后需重新授权
- 配置项存储选型（哪些进 Nacos / 数据库 / Redis）见使用手册 §16：token 不进
  Nacos、partner key 不长期存 Redis

---

## 五、文档导航

| 文档                                                                   | 面向        | 内容                                                                                                                      |
|----------------------------------------------------------------------|-----------|-------------------------------------------------------------------------------------------------------------------------|
| [docs/usage-example.md](docs/usage-example.md)                       | 使用者       | **全场景使用手册**（唯一用法事实源）：7 个构建入口、配置键全表、网关选择、OAuth 授权、API 调用与错误处理、4 种 token 持久化（redis 的 key/value 格式可经 `ShopeeRedisTokenCodec` 自定义）、多店铺多站点、Spring Boot 接入（4 种）、推送接收（inbound）接线（§14）、扩展新接口、测试、FAQ、扩展口子、配置存储位置推荐（§16） |
| [docs/feature-overview.md](docs/feature-overview.md)                 | 维护者 / 接手人 | 已实现功能清单（按功能块，含源码位置索引）+ 包结构 + 21 个扩展口子与故意不开放的边界                                                                          |
| [docs/api-list.md](docs/api-list.md)                                 | 所有人（参考）   | Shopee 开放平台 v2 全部接口目录（33 个模块）+ SDK 实现状态                                                                                 |
