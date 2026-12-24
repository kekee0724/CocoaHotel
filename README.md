# CocoaHotel

酒店管理系统（学习项目）：客房预订、入住/退房、房态管理，含管理员与客户两类用户。

## 技术栈

- Java + Spring MVC 3.2 + MyBatis（SSM），JSP 前端
- MySQL，连接池/数据源见 `src/applicationContext.xml`
- 依赖以 jar 形式放在 `WebContent/WEB-INF/lib/`（无 Maven/Gradle 构建文件，IDE 导入后部署到 Servlet 容器）

## 目录

- `src/com/hotel/controller`：控制器
- `src/com/hotel/service` / `dao` / `mapper`：业务与 MyBatis 映射
- `src/com/hotel/entity`：实体
- `src/myhotel.sql`：建库脚本
- `WebContent/`：JSP 页面与静态资源

## 数据库配置（环境变量）

数据库账号密码不再写死在代码/配置里，启动前设置环境变量：

| 变量 | 说明 | 默认值 |
| --- | --- | --- |
| `DB_URL` | JDBC 连接串 | `jdbc:mysql://localhost:3306/myhotel?characterEncoding=UTF-8` |
| `DB_USERNAME` | 数据库用户名 | `root` |
| `DB_PASSWORD` | 数据库密码（必填，无默认值） | — |

先执行 `src/myhotel.sql` 建库，再设置上述变量后部署运行。

> 注意：旧版本曾把数据库密码提交进仓库，Git 历史里仍可查到；如该密码还在任何环境使用，请立即轮换。
