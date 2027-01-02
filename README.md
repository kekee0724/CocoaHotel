# CocoaHotel

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F) ![MyBatis](https://img.shields.io/badge/MyBatis-4.1.0-red) ![MySQL](https://img.shields.io/badge/MySQL-8-4479A1)

酒店管理系统（学习项目）：客房预订、入住/退房、房态管理，含管理员与客户两类用户。

## 技术栈与版本

| 组件 | 版本 / 说明 |
| --- | --- |
| Java | 17（`pom.xml` 中 `java.version=17`） |
| Spring Boot | 4.2.1（`spring-boot-starter-webmvc`，内嵌 Tomcat 11.0.30，jakarta JSP/JSTL） |
| MyBatis | 4.1.0（`mybatis-spring-boot-starter`，MyBatis 3.5.19 / MyBatis-Spring 4.1.0） |
| MySQL | 8（`mysql-connector-j`，runtime 依赖） |
| 构建 | Maven，`pom.xml`，WAR 打包（`warSourceDirectory=WebContent`，`failOnMissingWebXml=false`） |

依赖统一由 Maven 管理，仓库内不再附带 `WebContent/WEB-INF/lib` 旧 jar；应用配置见 `src/application.properties`，数据库凭据通过环境变量注入。

## 分支说明

| 分支 | 作用 | 状态 |
| --- | --- | --- |
| `master` | 主分支，Java 17 + Spring Boot 4.2.1 + MyBatis 4.1.0 升级基线 | 活跃（默认分支） |
| `feat/upgrade-boot42` | Spring Boot 3.5.16 → 4.2.1、MyBatis starter 3.0.5 → 4.1.0、`spring-boot-starter-web` 改名 `spring-boot-starter-webmvc`；JSP 本批不迁移，仍为 WAR + `tomcat-embed-jasper`（Tomcat 11.0.30 / jakarta.servlet-api 6.1.0 / JSTL API 3.0.2） | 本轮维护分支（合并入 `master`） |
| `chore/upgrade-boot35-java17` | 清理 `WebContent/WEB-INF/lib` 遗留旧 jar 与旧 SSM XML、同步驱动类并修订本 README | 本轮维护分支（合并入 `master`） |
| `fix/remove-hardcoded-db-credentials` | 将硬编码数据库凭据改为环境变量读取 | 已合并至 `master`（PR #1，远端保留） |

## 目录

- `src/com/hotel/controller`：控制器
- `src/com/hotel/service` / `dao` / `mapper`：业务接口与实现、MyBatis Mapper 及 XML 映射
- `src/com/hotel/entity`：实体
- `src/com/hotel/util`：JDBC 工具类（`BaseDAO` 等）
- `src/com/hotel/CocoaHotelApplication.java`：Spring Boot 启动类
- `src/application.properties`：应用与数据源配置
- `src/myhotel.sql`：建库脚本
- `WebContent/`：JSP 页面与静态资源

## 数据库配置（环境变量）

数据库账号密码不写死在代码/配置里，启动前设置环境变量：

| 变量 | 说明 | 默认值 |
| --- | --- | --- |
| `DB_URL` | JDBC 连接串 | `jdbc:mysql://localhost:3306/myhotel?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai` |
| `DB_USERNAME` | 数据库用户名 | `root` |
| `DB_PASSWORD` | 数据库密码（必填，无默认值） | — |

> 注意：旧版本曾把数据库密码提交进仓库，Git 历史里仍可查到；如该密码还在任何环境使用，请立即轮换。

## 本地运行步骤

需要 JDK 17、Maven 3.x 与 MySQL 8。

```bash
# 1. 建库（先按提示输入 MySQL 密码）
mysql -u root -p < src/myhotel.sql

# 2. 设置数据库连接环境变量
export DB_URL='jdbc:mysql://localhost:3306/myhotel?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai'
export DB_USERNAME=root
export DB_PASSWORD='你的数据库密码'

# 3. 构建并启动（WAR 包由内嵌 Tomcat 运行）
mvn package
java -jar target/cocoa-hotel-0.0.1-SNAPSHOT.war
```

启动后访问 `http://localhost:8080/index.jsp`。若本机未启动 MySQL 或仅需验证编译打包，可执行 `mvn -DskipTests package`。

## 最近维护记录

按日期倒序（同一日多条同消息清理提交仅列前三条）：

| 日期 | Commit | 说明 |
| --- | --- | --- |
| 2027-01-02 | `f5e35cf` | chore: rename spring-boot-starter-web to spring-boot-starter-webmvc for Boot 4 |
| 2027-01-02 | `98369b7` | chore: upgrade Spring Boot 3.5.16 to 4.2.1 and MyBatis starter 3.0.5 to 4.1.0（mvn package 成功；隔离 MySQL 冒烟 /index.jsp、/login.jsp、/UserListServlet 均 200） |
| 2026-12-28 | `7a9385f` | chore: remove legacy Spring 3.2 jars/XML (Boot 3.5 Maven build) |
| 2026-12-28 | `dbc91b5` | chore: remove legacy Spring 3.2 jars/XML (Boot 3.5 Maven build) |
| 2026-12-28 | `32703f6` | chore: remove legacy Spring 3.2 jars/XML (Boot 3.5 Maven build) |
| 2026-12-28 | `7dad807` | chore: upgrade to Java 17 / Spring Boot 3.5.16 / MyBatis 3.0.5 (mvn package success, /index.jsp 200) |
| 2026-12-28 | `74e76a5` | Merge pull request #1 from kekee0724/fix/remove-hardcoded-db-credentials |
| 2026-12-24 | `85e0f5e` | docs: add README with setup and env var configuration |
| 2026-12-24 | `888a530` | fix: read DB credentials from environment variables in BaseDAO |
| 2026-12-24 | `2d3e799` | fix: read DB credentials from environment variables in Spring config |
| 2020-05-22 | `cef6c5e` | commit |
| 2020-05-22 | `47b46ad` | Initial commit |
