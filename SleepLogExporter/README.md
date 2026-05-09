# SleepLogExporter

## 1. 项目总体说明
- 本项目是个人自用的睡眠日志整理工具（非医疗诊断应用）。
- MVP 目标：授权、读取最近 1/7 天睡眠记录、列表展示、手动导出 JSON 到本地。
- 当前版本接入的是 Huawei Health Service Kit / 华为运动健康服务（具体 API 与权限名需要以当前华为官方文档为准）。

## 2. 技术参数
- 包名：`com.lilu.sleeplogexporter`
- minSdk：24
- targetSdk：35（当前模板值，若 Android 官方稳定版更新请同步）
- 语言：Java
- 构建：Gradle

## 3. 开发者后台（AppGallery Connect）手动配置
1. 创建项目。
2. 创建 Android 应用。
3. 包名填写：`com.lilu.sleeplogexporter`。
4. 配置签名证书 SHA-256。
5. 下载 `agconnect-services.json` 放到 `app/` 目录。
6. 开通 Health Service Kit。
7. 申请睡眠数据读取权限（以官方文档权限项为准）。
8. 配置 OAuth 登录相关参数。
9. 配置隐私政策地址（可先用占位 URL，发布前替换）。
10. 准备图标、截图、应用简介、上架说明。
11. 个人开发者场景下，运动健康服务数据开放策略可能受上架状态影响。
12. 未上架时可能无法正式读取完整健康数据。
13. 测试期可能存在白名单、权限审批、账号类型限制。

## 4. 调试步骤（真机）
1. Android Studio 打开 `SleepLogExporter` 目录。
2. 同步 Gradle。
3. 放置 `agconnect-services.json` 到 `app/agconnect-services.json`。
4. 配置 debug/release 签名。
5. 通过 `./gradlew signingReport` 获取 SHA-256。
6. 将 SHA-256 填写到开发者后台。
7. 连接真机并安装调试包。
8. 确认手机已安装并登录运动健康 App。
9. 确认运动健康 App 中已有睡眠记录。
10. 在本 App 点击“授权 / 检查授权”。
11. 点击“读取最近 1 天”测试。
12. 点击“读取最近 7 天”测试。
13. 点击“导出 JSON”。
14. 在界面查看导出路径。
15. 用 adb 或文件管理器复制 JSON 到 Windows（Libox 读取）。

## 5. 权限与隐私
- 当前 MVP 仅声明 `INTERNET`（用于账号/服务通信）。
- 导出采用应用专属外部目录，一般不需要额外存储危险权限。
- 隐私描述建议：
  - 仅读取用户本人授权睡眠记录；
  - 仅本地导出 JSON；
  - 不上传服务器、不共享第三方；
  - 不做医疗诊断或风险评估。

## 6. 常见问题排查
1. 登录失败：检查 HMS Core / 账号状态 / OAuth 配置。
2. 授权失败：检查 Health Service Kit 是否开通、scope 是否正确。
3. 读取为空：确认最近 1/7 天是否存在睡眠数据。
4. 健康 App 有数据但接口为空：检查权限审批、账号地区、服务可用性。
5. `agconnect-services.json` 错误：重新下载并确认放置位置。
6. 包名不一致：后台与本地 `applicationId` 必须一致。
7. SHA-256 不一致：确保与当前签名证书对应。
8. 未开通 Health Service Kit：后台服务开关必须开启。
9. 未申请睡眠读取权限：需要补齐对应数据权限。
10. 未上架导致不可用：部分数据能力可能需正式发布后开放。
11. 手机无运动健康 App：安装并登录。
12. 用户未在健康 App 授权：进入健康 App 检查授权状态。
13. 系统时区异常：检查时区导致日期范围偏移。
14. 导出文件找不到：查看界面路径，进入 `Android/data/<包名>/files/sleep_export/`。
15. Android 版本差异：高版本系统需通过文件管理器“应用专属目录”访问。

## 7. 待确认项
- Health Service Kit 最新 Gradle 依赖版本。
- 睡眠数据读取 API 名称与权限常量。
- 是否需额外权限声明（以官方文档为准）。

## 8. 自动导出扩展说明
- 预留 `AutoExportScheduler` 类。
- 下一步可使用 WorkManager：
  1) 计算到当日 23:00 的初始延迟；
  2) 配置每日周期任务；
  3) Worker 中执行授权检查、读取最近 1 天、导出固定文件名；
  4) 加入重试、失败告警、节电策略适配。
