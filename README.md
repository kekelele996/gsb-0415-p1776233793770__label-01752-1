# 🐾 爪印 · 宠物领养平台

## How to Run

### 一键启动（推荐）

```bash
# 克隆项目后，在根目录执行：
docker-compose up --build -d
```

等待约 2-3 分钟（首次构建需下载依赖），所有服务启动完成后即可访问。

如需查看启动日志：
```bash
docker-compose logs -f
```

如需停止并清除数据（重新初始化）：
```bash
docker-compose down -v
docker-compose up --build -d
```

### 本地开发

1. 启动 MySQL 数据库（可使用 `docker compose up db -d` 单独启动数据库容器）
2. 执行 `backend/src/main/resources/schema.sql` 初始化数据库（Docker 方式会自动执行）
3. 后端启动（二选一）：
   - 方式 A（Cargo 嵌入式 Tomcat，推荐）：`cd backend && mvn package -DskipTests cargo:run -Dcargo.jvmargs="-Djdbc.url=jdbc:mysql://localhost:3306/pet_adoption?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8&allowPublicKeyRetrieval=true"`
   - 方式 B（外部 Tomcat）：将 `db.properties` 中 `jdbc.url` 的 `db` 改为 `localhost`，然后将 WAR 包部署到 Tomcat 10.1.19
4. 前端：`cd frontend-user && npm install && npm run dev`

> ⚠️ 注意：仓库中 `db.properties` 默认配置指向 Docker Compose 服务名 `db`，适用于一键启动场景。本地开发时需通过系统属性覆盖或临时修改该文件。

## Services

### Docker Compose 一键启动

| 服务 | 地址 | 说明 |
|------|------|------|
| 前台用户端 | http://localhost:8081 | Nginx 反向代理 |
| 后端 API | http://localhost:8080/api | SSM + Tomcat 10.1.19 |
| 数据库 | localhost:3306 | MySQL 8.0 (pet_adoption) |

### 本地开发

| 服务 | 地址 | 说明 |
|------|------|------|
| 前台用户端 | http://localhost:5173 | Vite 开发服务器 |
| 后端 API | http://localhost:8080/api | Cargo 嵌入式 Tomcat |
| 数据库 | localhost:3306 | MySQL 8.0 (pet_adoption) |

## 测试账号

| 用户名 | 密码 | 昵称 | 说明 |
|--------|------|------|------|
| testuser | 123456 | 张小明 | 主测试账号，无申请记录 |
| lihua | 123456 | 李华 | 有3条申请记录（通过/待审核/已拒绝） |
| wangfang | 123456 | 王芳 | 有2条申请记录（待审核/已取消） |

也可通过注册页面创建新账号。

## 题目内容

前台用户端，面向领养申请人，包含的功能有：
- 用户注册
- 用户登录
- 宠物查询（按品种、年龄、性别筛选）
- 宠物详情（健康状况、性格介绍）
- 领养申请
- 个人中心（资料修改、申请记录）

技术栈：SSM（Spring 6 + SpringMVC + MyBatis）、Vue 3、MySQL 8.0、Tomcat 10.1.19

## 质检测试指南

以下为质检人员的完整测试流程，按顺序执行即可覆盖所有功能。

### 前置条件

1. 确保 Docker 和 Docker Compose 已安装
2. 执行 `docker-compose up --build -d` 启动项目
3. 等待所有服务就绪（约2-3分钟），可通过 `docker-compose logs backend` 查看后端是否输出 Tomcat 启动日志
4. 浏览器打开 http://localhost:8081

### 测试场景一：用户注册

1. 点击首页右上角「注册」按钮，进入注册页面
2. 测试空表单提交 → 应显示表单验证错误提示
3. 输入已存在的用户名 `testuser` → 应提示"用户名已存在"
4. 填写新用户信息（用户名、密码、确认密码、昵称），点击注册
5. 注册成功后自动跳转到登录页面，显示成功提示

### 测试场景二：用户登录

1. 使用测试账号 `testuser / 123456` 登录
2. 登录成功后跳转到首页，右上角显示用户昵称「张小明」
3. 测试错误密码 → 应提示"用户名或密码错误"
4. 测试不存在的用户名 → 应提示相应错误

### 测试场景三：首页浏览

1. 首页展示 Hero 区域，包含平台介绍和「开始领养」按钮
2. 下方展示推荐宠物卡片（最多8只），每张卡片有图片、名字、品种、年龄
3. 点击卡片或「查看详情」进入宠物详情页
4. 点击「查看更多」进入宠物列表页

### 测试场景四：宠物查询与筛选

1. 进入「宠物领养」页面，默认显示所有可领养宠物（初始数据共15只宠物，其中2只处于审核中、1只已被领养，列表仅展示状态为"可领养"的12只）
2. 品种筛选：下拉选择「橘猫」→ 只显示橘猫
3. 性别筛选：选择「母」→ 只显示母的宠物
4. 年龄筛选：选择「幼年（0-6月）」→ 只显示6月龄以下的宠物
5. 关键词搜索：输入「金毛」→ 显示金毛相关宠物
6. 重置筛选：点击重置按钮，恢复显示全部
7. 分页功能：确认分页组件为中文（共 X 条）

### 测试场景五：宠物详情

1. 点击任意宠物卡片进入详情页
2. 查看宠物图片、基本信息（品种、年龄、性别、体型）
3. 查看健康状况、性格介绍、详细描述
4. 状态为「可领养」的宠物显示「我要领养」按钮
5. 状态为「审核中」或「已领养」的宠物，领养按钮不可点击

### 测试场景六：领养申请

1. 在宠物详情页点击「我要领养」，弹出领养申请表单
2. 填写领养理由、养宠经验、住房类型
3. 测试空表单提交 → 应显示验证错误
4. 正确填写后提交 → 显示成功提示
5. 再次对同一宠物申请 → 应提示"已提交过该宠物的领养申请"
6. 未登录状态点击领养 → 应跳转到登录页

### 测试场景七：个人中心

1. 点击右上角用户名，进入个人中心
2. 查看当前用户信息（昵称、手机、邮箱、地址）
3. 修改昵称和手机号，点击保存 → 显示修改成功提示
4. 刷新页面确认修改已生效

### 测试场景八：申请记录

1. 进入「我的申请」页面
2. 使用账号 `lihua / 123456` 登录，可看到3条申请记录：
   - 大黄（拉布拉多）→ 状态：已通过（绿色标签）
   - 阿福（哈士奇）→ 状态：待审核（橙色标签）
   - 小橘（橘猫）→ 状态：已拒绝（红色标签），显示拒绝原因
3. 使用账号 `wangfang / 123456` 登录，可看到2条申请记录：
   - 花花（布偶猫）→ 状态：待审核
   - 妞妞（泰迪犬）→ 状态：已取消（灰色标签）
4. 对「待审核」状态的申请，点击「取消申请」→ 弹出确认弹窗 → 确认后状态变为已取消
5. 已通过/已拒绝/已取消的申请不显示取消按钮

### 测试场景九：退出登录

1. 点击右上角「退出」按钮
2. 弹出确认弹窗，点击确认
3. 退出后跳转到首页，右上角恢复显示「登录/注册」

### 测试场景十：中文与编码验证

1. 所有页面文字均为中文，无乱码
2. 分页组件显示中文（如"共 15 条"）
3. 空数据状态显示中文提示
4. 时间格式为中文格式（如"2025年12月15日 14:20"）
5. 所有弹窗、提示均为 Element Plus 组件，无浏览器原生弹窗

### API 接口测试（可选，使用 curl）

```bash
# 1. 用户注册
curl -X POST http://localhost:8080/api/user/register \
  -H "Content-Type: application/json" \
  -d '{"username":"qatest","password":"123456","nickname":"质检员"}'

# 2. 用户登录（保存cookie）
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -c cookies.txt \
  -d '{"username":"testuser","password":"123456"}'

# 3. 获取用户信息
curl -b cookies.txt http://localhost:8080/api/user/info

# 4. 宠物列表
curl http://localhost:8080/api/pet/list

# 5. 宠物列表（品种筛选）
curl "http://localhost:8080/api/pet/list?breed=橘猫"

# 6. 宠物列表（性别筛选）
curl "http://localhost:8080/api/pet/list?gender=female"

# 7. 宠物详情
curl http://localhost:8080/api/pet/detail/1

# 8. 品种列表
curl http://localhost:8080/api/pet/breeds

# 9. 提交领养申请
curl -X POST http://localhost:8080/api/adoption/apply \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d '{"petId":2,"reason":"我很喜欢金毛犬","experience":"有养狗经验","housingType":"独栋别墅"}'

# 10. 我的申请列表
curl -b cookies.txt http://localhost:8080/api/adoption/my

# 11. 退出登录
curl -X POST -b cookies.txt http://localhost:8080/api/user/logout
```

## 技术架构

- 后端：Spring 6 + SpringMVC + MyBatis（适配 Tomcat 10.1.19 Jakarta Servlet API 6.0）
- 前端：Vue 3 + Vite + Element Plus + Pinia + Vue Router + Axios + SCSS
- 数据库：MySQL 8.0（utf8mb4 编码，支持中文）
- 部署：Docker Compose（一键启动）

## 项目结构

```
├── backend/                    # 后端 SSM 项目
│   ├── src/main/java/com/petadoption/
│   │   ├── aspect/            # AOP 日志切面
│   │   ├── common/            # 通用类（Result、异常处理）
│   │   ├── config/            # 配置类（Jackson）
│   │   ├── controller/        # 控制器层
│   │   ├── dto/               # 数据传输对象
│   │   ├── entity/            # 实体类
│   │   ├── mapper/            # MyBatis Mapper
│   │   └── service/           # 业务逻辑层
│   ├── src/main/resources/
│   │   ├── mapper/            # MyBatis XML 映射
│   │   ├── schema.sql         # 建表SQL + 初始化数据
│   │   └── *.xml / *.properties
│   └── Dockerfile
├── frontend-user/              # 前端 Vue 3 项目
│   ├── src/
│   │   ├── api/               # API 请求封装
│   │   ├── store/             # Pinia 状态管理
│   │   ├── views/             # 页面组件
│   │   ├── styles/            # 全局样式
│   │   └── router/            # 路由配置
│   └── Dockerfile
├── docs/                       # 设计文档
├── docker-compose.yml
└── README.md
```

---

label-01752
