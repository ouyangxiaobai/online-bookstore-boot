# 网上书城与阅读管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/59809) · [GitHub](https://github.com/ouyangxiaobai/online-bookstore-boot) · [Gitee](https://gitee.com/asdfasdasdfe/online-bookstore-boot)

书城提供分类、作品详情、章节、评价和阅读历史。前台接口可从 ApiBookController、ApiChapterController 开始阅读，后台通过 BookController 管理作品。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 图书展示首页

![图书展示首页](docs/1.png)

### 作品详情

![作品详情](docs/2.png)

### 管理端列表

![管理端列表](docs/3.png)

### 统计面板

![统计面板](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 9 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE c_novel CHARACTER SET utf8mb4;
USE c_novel;
SOURCE schema.sql;
~~~

## 部署应用

先在 [开发配置](src/main/resources/application-dev.yml) 填写数据库及本机文件目录，再在 [主配置](src/main/resources/application.yml) 设置独立 JWT 密钥（jwt.secret）。微信和支付相关字段已置空，启用相应模块需自行配置合法凭据及回调地址。使用 JDK 8 和 Maven，在项目根目录运行 `mvn spring-boot:run`。 启动类为 com.wfuhui.NovelApplication，端口 10001。

请勿将本机数据库口令提交到仓库。

## 功能检查

录入一部自有测试作品和两章内容，检查分类列表与章节跳转。用测试账号打开第二章，再检查阅读历史。无需真实支付。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
