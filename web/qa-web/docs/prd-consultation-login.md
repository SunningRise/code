# PRD：问诊模块患者登录方式增强

## 1. 概述

### 1.1 背景
当前问诊页面（Consultation.vue）仅支持"姓名+生日"身份验证方式，患者需输入姓名和生日才能进入问诊门户。这种方式虽然便捷，但缺乏账号密码登录这一更通用的认证手段，无法满足需要更正式登录体验的用户需求。

### 1.2 目标
- 保留原有"姓名+生日"身份验证方式不变
- 新增账号密码登录方式，默认测试账号为 admin / 123
- 在问诊登录页支持两种登录方式的切换，用户可自由选择
- 后端保持不变，仅修改前端代码
- 支持中英文国际化

## 2. 用户故事

| 编号 | 用户故事 | 优先级 |
|------|---------|--------|
| US-1 | 作为患者，我希望通过账号密码登录问诊系统，以便获得更正式的登录体验 | P0 |
| US-2 | 作为患者，我希望在登录页自由切换"身份验证"和"账号登录"两种方式，以便根据我的需求选择最合适的登录方式 | P0 |
| US-3 | 作为患者，我希望身份验证方式（姓名+生日）仍能正常使用，以便不改变我已有的使用习惯 | P0 |
| US-4 | 作为患者，我希望登录成功后能正常进入问诊门户，以便提交和查看问题 | P0 |
| US-5 | 作为国际用户，我希望切换英文后登录相关文本也能正确显示为英文 | P1 |

## 3. 功能需求详细描述

### 3.1 登录方式切换

**需求描述：** 问诊页面的身份验证区域（auth-section）需同时提供两种登录方式，用户可通过 Tab 标签页切换。

**交互规则：**
- 登录区域使用 `a-tabs` 组件，包含两个标签页
- Tab 1："身份验证" — 姓名加生日验证（原有功能，保持不变）
- Tab 2："账号登录" — 账号加密码登录（新增功能）
- 默认激活 Tab 为"身份验证"（保持原有默认行为）
- 切换 Tab 时不清空已填写的表单数据
- 切换语言时，Tab 标题和表单内所有文本跟随切换

### 3.2 账号密码登录

**需求描述：** 新增账号密码登录表单，患者输入账号和密码后验证身份。

**表单字段：**

| 字段 | 类型 | 校验规则 | 说明 |
|------|------|---------|------|
| 账号 | Input | 必填 | 用户名输入框，prefix图标为 UserOutlined |
| 密码 | InputPassword | 必填 | 密码输入框，prefix图标为 LockOutlined |

**登录逻辑：**
- 用户填写账号和密码，点击"登录"按钮
- 调用 `store.loginPatient(username, password)` 进行验证
- 验证成功：设置 `currentPatient`，显示成功提示，进入问诊门户
- 验证失败：显示错误提示"账号或密码错误"
- 默认测试账号：admin，密码：123

**默认账号患者信息：**
- id: patient_admin
- name: 系统用户 / System User
- birthday: 2000-01-01（占位值）
- phone: ''（空）
- gender: ''（空）
- username: admin
- password: 123

### 3.3 身份验证方式（保持不变）

**需求描述：** 保留原有姓名+生日验证功能，不做任何修改，仅调整 UI 嵌入到 Tab 组件中。

**逻辑不变：**
- 输入姓名和生日进行验证
- 已有患者匹配后登录成功
- 新姓名+生日自动创建患者账户
- 提示信息保持不变

### 3.4 登录后行为（保持不变）

**需求描述：** 无论通过哪种方式登录成功，后续行为完全一致：
- 显示问诊门户（patient-portal）
- 显示当前患者姓名的问诊标题
- 可提交问题、查看我的问题列表
- 可切换用户（退出当前患者）

## 4. UI/交互设计说明

### 4.1 登录页面布局

```
+------------------------------------------+
|          患者登录                          |
|     选择您的登录方式                        |
+------------------------------------------+
|  [身份验证]  |  [账号登录]     <- Tab切换   |
+------------------------------------------+
|                                          |
|  --- 身份验证 Tab ---                     |
|  姓名: [________]                        |
|  生日: [________] (日期选择器)             |
|  [验证身份]                               |
|  提示: 输入任意姓名和生日即可...            |
|                                          |
|  --- 账号登录 Tab ---                     |
|  账号: [________]                        |
|  密码: [________]                        |
|  [登录]                                   |
|  提示: 测试账号 admin / 123               |
|                                          |
+------------------------------------------+
```

### 4.2 设计要点
- 登录卡片样式保持与当前一致（auth-card），圆角16px、白色背景、阴影
- Tab 使用 Ant Design 的 `a-tabs` 组件，居中显示
- 账号登录表单风格参照 DoctorLogin.vue（同样使用 UserOutlined + LockOutlined prefix图标）
- 两种登录方式各有一个提示信息（a-alert），说明使用方法
- 登录按钮样式：type="primary"，size="large"，block

### 4.3 国际化文本映射

| Key | 中文 | 英文 |
|-----|------|------|
| consultation.loginTitle | 患者登录 | Patient Login |
| consultation.loginSubtitle | 选择您的登录方式 | Choose your login method |
| consultation.tabVerify | 身份验证 | Identity Verification |
| consultation.tabAccount | 账号登录 | Account Login |
| consultation.verifyNameLabel | 姓名 | Name |
| consultation.verifyNamePlaceholder | 请输入您的姓名 | Please enter your name |
| consultation.verifyBirthdayLabel | 生日 | Birthday |
| consultation.verifyBirthdayPlaceholder | 请选择您的生日 | Please select your birthday |
| consultation.verifyBtn | 验证身份 | Verify Identity |
| consultation.verifyTipTitle | 提示 | Tip |
| consultation.verifyTipDesc | 输入任意姓名和生日即可使用。首次输入会自动创建账户，再次输入相同信息即可登录。 | Enter any name and birthday to use. First entry will auto-create an account, entering the same info again will log you in. |
| consultation.accountLabel | 账号 | Account |
| consultation.accountPlaceholder | 请输入账号 | Please enter account |
| consultation.passwordLabel | 密码 | Password |
| consultation.passwordPlaceholder | 请输入密码 | Please enter password |
| consultation.accountBtn | 登录 | Login |
| consultation.accountTipTitle | 测试账号提示 | Test Account Tip |
| consultation.accountTipDesc | 账号: admin, 密码: 123 | Account: admin, Password: 123 |
| consultation.verifySuccessNew | 首次登录，已为您创建账户！ | First login, account created for you! |
| consultation.verifySuccessReturn | 验证成功，欢迎回来！ | Verification successful, welcome back! |
| consultation.accountSuccess | 登录成功 | Login successful |
| consultation.accountFail | 账号或密码错误 | Incorrect account or password |
| consultation.portalTitle | {name} 的问诊 | {name}'s Consultation |
| consultation.portalSubtitle | 欢迎使用在线问诊服务 | Welcome to online consultation service |
| consultation.switchUser | 切换用户 | Switch User |
| consultation.nameRequired | 请输入姓名 | Please enter your name |
| consultation.birthdayRequired | 请选择生日 | Please select your birthday |
| consultation.accountRequired | 请输入账号 | Please enter account |
| consultation.passwordRequired | 请输入密码 | Please enter password |

## 5. 数据模型变更

### 5.1 Patient interface 扩展

在 `web/qa-web/src/store/index.ts` 中修改 Patient interface：

```typescript
export interface Patient {
  id: string;
  name: string;
  nameEn?: string;       // 新增：英文姓名
  birthday: string;
  phone: string;
  gender: string;
  username?: string;     // 新增：登录账号（可选）
  password?: string;     // 新增：登录密码（可选）
}
```

### 5.2 store 新增方法

在 `web/qa-web/src/store/index.ts` 中新增 `loginPatient` 方法：

```typescript
loginPatient(username: string, password: string): Patient | null {
  const patient = state.patients.find(
    p => p.username === username && p.password === password
  );
  if (patient) {
    state.currentPatient = patient;
    return patient;
  }
  return null;
}
```

### 5.3 默认账号患者数据

在 store 初始化时，将默认账号患者加入 patients 列表（在 JSON 数据基础上追加）：

```typescript
// 默认账号患者
const defaultPatient: Patient = {
  id: 'patient_admin',
  name: '系统用户',
  nameEn: 'System User',
  birthday: '2000-01-01',
  phone: '',
  gender: '',
  username: 'admin',
  password: '123',
};

const state = reactive<State>({
  ...
  patients: [...patientData as Patient[], defaultPatient],
  ...
});
```

## 6. 非功能需求

| 项目 | 要求 |
|------|------|
| 国际化 | 所有新增文本支持中英文切换，通过 locales 机制管理 |
| 兼容性 | 不影响现有身份验证流程，不修改后端代码 |
| 响应式 | 登录卡片在移动端保持可用（768px以下已有适配样式） |
| 安全提示 | 密码输入框使用 InputPassword 组件遮蔽显示 |
| 测试账号 | 提示信息中明确标注为测试账号，避免用户误以为是生产账号 |

## 7. 验收标准

| 编号 | 验收条件 | 验证方法 |
|------|---------|---------|
| AC-1 | 登录页显示两个 Tab 标签："身份验证"和"账号登录" | 目视检查页面 |
| AC-2 | 默认激活"身份验证" Tab，表单与原有一致 | 目视检查 |
| AC-3 | 切换到"账号登录" Tab，显示账号和密码输入框 | 目视检查 |
| AC-4 | 输入 admin/123 登录成功，进入问诊门户 | 功能测试 |
| AC-5 | 输入错误账号或密码，提示"账号或密码错误" | 功能测试 |
| AC-6 | 使用姓名+生日验证仍能正常工作 | 功能测试 |
| AC-7 | 切换英文后，Tab标题、表单标签、按钮文本全部显示英文 | 国际化测试 |
| AC-8 | 登录成功后问诊门户功能正常（提交问题、查看问题列表、切换用户） | 功能测试 |
| AC-9 | 移动端布局正常（768px以下） | 响应式测试 |

## 8. 涉及文件清单

| 文件路径 | 变更类型 | 说明 |
|---------|---------|------|
| `web/qa-web/src/views/Consultation.vue` | 修改 | 主要修改：Tab切换UI、新增账号密码登录表单、国际化 |
| `web/qa-web/src/store/index.ts` | 修改 | Patient interface扩展、新增loginPatient方法、追加默认账号患者 |
| `web/qa-web/src/locales/zh.ts` | 修改 | 新增问诊登录相关中文翻译key |
| `web/qa-web/src/locales/en.ts` | 修改 | 新增问诊登录相关英文翻译key |