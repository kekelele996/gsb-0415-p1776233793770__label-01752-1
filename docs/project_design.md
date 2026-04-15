# 宠物领养平台 - 项目设计文档

## 1. 系统架构

```mermaid
flowchart TD
    A[Vue 3 前端 - 用户端] -->|HTTP/REST| B[SpringMVC Controller]
    B --> C[Service 业务层]
    C --> D[MyBatis Mapper]
    D --> E[(MySQL 8.0)]
    B -->|Session| F[用户认证]
    C -->|AOP| G[日志记录]
    B -->|全局| H[异常处理]
```

## 2. ER 图

```mermaid
erDiagram
    USER {
        bigint id PK
        varchar username
        varchar password
        varchar nickname
        varchar phone
        varchar email
        varchar avatar
        text address
        datetime create_time
        datetime update_time
    }
    PET {
        bigint id PK
        varchar name
        varchar breed
        int age
        varchar gender
        varchar size
        varchar health_status
        text personality
        text description
        varchar image_url
        varchar status
        datetime create_time
        datetime update_time
    }
    ADOPTION_APPLICATION {
        bigint id PK
        bigint user_id FK
        bigint pet_id FK
        text reason
        text experience
        varchar housing_type
        varchar status
        text reject_reason
        datetime create_time
        datetime update_time
    }

    USER ||--o{ ADOPTION_APPLICATION : "提交"
    PET ||--o{ ADOPTION_APPLICATION : "被申请"
```

## 3. 接口清单

### UserController (`/api/user`)
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /register | 用户注册 |
| POST | /login | 用户登录 |
| GET  | /info | 获取当前用户信息 |
| PUT  | /update | 修改个人资料 |
| POST | /logout | 退出登录 |

### PetController (`/api/pet`)
| 方法 | 路径 | 说明 |
|------|------|------|
| GET  | /list | 宠物列表(分页+筛选) |
| GET  | /detail/{id} | 宠物详情 |
| GET  | /breeds | 获取品种列表 |

### AdoptionController (`/api/adoption`)
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /apply | 提交领养申请 |
| GET  | /my | 我的申请记录 |
| GET  | /detail/{id} | 申请详情 |
| DELETE | /cancel/{id} | 取消申请 |

## 4. UI/UX 规范

- 主色调: `#FF6B35` (温暖橙色，传递关爱)
- 辅助色: `#2EC4B6` (清新绿色)
- 背景色: `#FFF8F0` (暖白)
- 卡片圆角: `12px`
- 字体: `"Nunito", "PingFang SC", sans-serif`
- 间距基准: `8px` 倍数
- 阴影: `0 4px 20px rgba(0,0,0,0.08)`
