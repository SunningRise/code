# API 测试流程文档

## 1. 测试环境

| 项目 | 值 |
|------|-----|
| 后端服务 | qa-service-user |
| 后端端口 | 8080 |
| 后端地址 | http://localhost:8080 |
| 数据库 | MySQL 8.0 (qa_healthcare) |
| 前端地址 | http://localhost:5173 |

## 2. 测试接口清单

| 编号 | 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|------|
| API-1 | 获取全部医生 | GET | /api/doctors | 返回所有医生列表(含双语字段) |
| API-2 | 获取在线医生 | GET | /api/doctors/active | 仅返回 isActive=true 的医生 |
| API-3 | CORS 测试(GET) | GET | /api/test/cors | 验证跨域配置是否生效 |
| API-4 | CORS 测试(POST) | POST | /api/test/cors | 验证 POST 跨域配置 |
| API-5 | 健康检查 | GET | /actuator/health | 服务健康状态 |

## 3. 前端功能测试清单

| 编号 | 功能 | 验证方式 | 说明 |
|------|------|---------|------|
| FE-1 | 医生列表页数据加载 | 页面检查 | /doctors 页面从 API 加载医生数据 |
| FE-2 | 首页在线医生数据加载 | 页面检查 | 首诊室区域从 API 加载在线医生 |
| FE-3 | 中英文切换-首页 | 页面检查 | 切换语言后首页文本切换 |
| FE-4 | 中英文切换-医生列表 | 页面检查 | 切换语言后医生字段(name/title/department等)切换 |
| FE-5 | 问诊-身份验证登录 | 页面检查 | 姓名+生日验证登录 |
| FE-6 | 问诊-账号密码登录 | 页面检查 | admin/123 登录 |
| FE-7 | 问诊-登录方式切换 | 页面检查 | Tab 切换身份验证/账号登录 |
| FE-8 | 中英文切换-问诊页 | 页面检查 | 切换语言后问诊页所有文本切换 |

## 4. curl 测试命令

### 4.1 API-1: 获取全部医生

```bash
curl -s http://localhost:8080/api/doctors | python -m json.tool
```

**预期结果：**
- HTTP 200
- 返回 JSON 数组，包含 5 个医生对象
- 每个对象包含 id, username, name, nameEn, title, titleEn, department, departmentEn, avatar, experience, experienceEn, specialties, specialtiesEn, isActive 字段
- specialties 和 specialtiesEn 为字符串数组

**验证要点：**
- doc001 的 name="张伟医生", nameEn="Dr. Zhang Wei"
- doc001 的 specialties=["高血压","冠心病","心律失常"], specialtiesEn=["Hypertension","Coronary Disease","Arrhythmia"]
- doc004 的 isActive=false，其余医生 isActive=true

### 4.2 API-2: 获取在线医生

```bash
curl -s http://localhost:8080/api/doctors/active | python -m json.tool
```

**预期结果：**
- HTTP 200
- 返回 JSON 数组，仅包含 isActive=true 的医生
- 应返回 4 个医生(doc001, doc002, doc003, doc005)
- 不包含 doc004(刘敏医生，isActive=false)

### 4.3 API-3: CORS 测试 (GET)

```bash
curl -s http://localhost:8080/api/test/cors \
  -H "Origin: http://localhost:5173" \
  -H "Access-Control-Request-Method: GET" \
  -v | grep -i "access-control"
```

**预期结果：**
- HTTP 200
- 响应头包含 Access-Control-Allow-Origin
- 返回 JSON 包含 message, timestamp, service 字段

### 4.4 API-4: CORS 测试 (POST)

```bash
curl -s -X POST http://localhost:8080/api/test/cors \
  -H "Content-Type: application/json" \
  -H "Origin: http://localhost:5173" \
  -d '{"test":"data"}' \
  | python -m json.tool
```

**预期结果：**
- HTTP 200
- 返回 JSON 包含 message, receivedData, timestamp, service 字段
- receivedData 包含发送的测试数据

### 4.5 API-5: 健康检查

```bash
curl -s http://localhost:8080/actuator/health | python -m json.tool
```

**预期结果：**
- HTTP 200
- 返回 JSON 包含 status 字段
- status 值为 "UP"

### 4.6 API-1 字段完整性验证

```bash
# 验证单个医生的所有双语字段是否存在
curl -s http://localhost:8080/api/doctors | python -c "
import json, sys
data = json.load(sys.stdin)
doctor = data[0]
required_fields = ['id','username','name','nameEn','title','titleEn','department','departmentEn','avatar','experience','experienceEn','specialties','specialtiesEn','isActive']
missing = [f for f in required_fields if f not in doctor]
if missing:
    print(f'MISSING fields: {missing}')
else:
    print('ALL required fields present')
    print(f'name: {doctor[\"name\"]}')
    print(f'nameEn: {doctor[\"nameEn\"]}')
    print(f'title: {doctor[\"title\"]}')
    print(f'titleEn: {doctor[\"titleEn\"]}')
    print(f'specialties: {doctor[\"specialties\"]}')
    print(f'specialtiesEn: {doctor[\"specialtiesEn\"]}')
"
```

**预期结果：**
- 输出 "ALL required fields present"
- 所有中英双语字段有对应的值

### 4.7 API-2 在线医生数量验证

```bash
# 验证在线医生数量和排除离线医生
curl -s http://localhost:8080/api/doctors/active | python -c "
import json, sys
data = json.load(sys.stdin)
print(f'Active doctors count: {len(data)}')
ids = [d['id'] for d in data]
offline_id = 'doc004'
if offline_id in ids:
    print(f'ERROR: doc004 (offline doctor) should not be in active list')
else:
    print(f'PASS: doc004 not in active list (correctly excluded)')
all_ids = [d['id'] for d in data]
print(f'Active doctor IDs: {all_ids}')
"
```

**预期结果：**
- Active doctors count: 4
- doc004 not in active list
- Active doctor IDs: ['doc001', 'doc002', 'doc003', 'doc005']

### 4.8 前端静态资源加载验证

```bash
# 验证前端服务是否正常运行
curl -s -o /dev/null -w "%{http_code}" http://localhost:5173/
```

**预期结果：**
- HTTP 200

### 4.9 前端医生列表页加载验证

```bash
# 验证医生列表页路由是否可访问
curl -s -o /dev/null -w "%{http_code}" http://localhost:5173/doctors
```

**预期结果：**
- HTTP 200 (Vue SPA 返回 index.html)

## 5. 测试执行顺序

1. 先确认后端服务启动: API-5 (健康检查)
2. 验证跨域配置: API-3, API-4
3. 验证核心数据接口: API-1, API-2
4. 验证数据字段完整性: 4.6, 4.7
5. 验证前端服务: 4.8, 4.9
6. 手动验证前端功能: FE-1 ~ FE-8