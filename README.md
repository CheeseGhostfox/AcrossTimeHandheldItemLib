# AcrossTime Handheld Item Lib（越宙械基）

轻量化手持物品通用框架：为其他模组提供"精美模型 + 动画 + UI 渲染"的手持物品制作能力。
本模组本身**不包含任何具体游戏内容**；核心不包含枪械语义，枪械只是未来行为包之一。

- 平台：Minecraft 1.21.1 / NeoForge 21.1.233 / Java 21
- 许可证：自有代码 **Apache-2.0**；唯一运行时依赖 **SimpleBedrockModel 2.2.1（LGPL-3.0，jarJar 打包）**
- 命名：`athil`（mod id）、`com.athil`（包根）、中文名「越宙械基」
- 与 TACZ 无代码关联（TACZ 仅作设计参考，见 `tacz/` 目录，不入版本库）

## 三层架构

| 层级 | 包 | 职责 |
| --- | --- | --- |
| Tier 0 原语 | `com.athil.api` | 公开契约：`ATHILAPI`、`IHandheldItem`、`HandheldSpec`、`AnimationStateMachine` |
| Tier 1 框架服务 | `com.athil.impl` / `com.athil.client` | 资源管线、动画运行时、每实体状态机、第一/第三人称渲染、输入映射 |
| Tier 2 行为包 | `com.athil.behavior`（规划中） | 近战 / 发射器 / 枪械等预置包，核心不持有枪械语义 |

渲染栈分工：复用 SBM 的模型解析 / 顶点渲染 / 第一人称渲染器基座 / Sodium 兼容；
自研动画运行时、每实体状态机、操作者框架、多相机与 HUD（后两者在 M3 规划中）。

## 目录结构

```text
src/main/java/com/athil
├── api/            # Tier 0 原语（稳定面）
│   ├── item/       # IHandheldItem / HandheldSpec / ActionSpec / ActionTrigger / HandheldRegistry
│   ├── animation/  # AnimationStateMachine 契约
│   └── ATHILAPI.java
├── impl/           # Tier 1 服务实现（common 侧）
│   ├── registry/   # 注册实现（自动发现）
│   ├── resource/   # SBM 资源桥接 + 失败回退 + 快照
│   └── animation/  # SimpleAnimationStateMachine（自研运行时）
├── client/         # Tier 1 客户端实现
│   ├── render/     # ATHILItemRenderer（BEWLR + IFPGeoItemRenderer）/ ATHILAnimationInstance
│   ├── animation/  # HandheldAnimationManager / HandheldAnimationContext
│   └── input/      # 输入动作映射（攻击 / 使用 → per-item 动作 id）
└── AcrossTimeHandheldItemLib.java
src/samples/        # dev-only 验收示例（发布时 -Prelease 排除）
```

## 构建与运行

前置：JDK 21、`libs/` 内有 SBM / MAE jar（或先运行 `scripts/init-local-libs.ps1` 重建 `.m2repo`）。

```powershell
.\gradlew.bat build          # 构建门禁
.\gradlew.bat runClient      # 开发客户端（冒烟测试）
.\gradlew.bat runClient2     # 第二个 dev 客户端（用户名 Dev2，独立 run/client2 目录）
.\gradlew.bat runServer      # 开发服务端
.\gradlew.bat build -Prelease # 发布构建（排除 samples）
```

## 制作一个手持物品（消费方指南）

1. 让物品实现 `IHandheldItem`，返回一份 `HandheldSpec`：

```java
public class MyStaffItem extends Item implements IHandheldItem {
    private final HandheldSpec spec = HandheldSpec.builder()
        .model(ResourceLocation.fromNamespaceAndPath("mymod", "staff"))
        .texture(ResourceLocation.fromNamespaceAndPath("mymod", "textures/item/staff.png"))
        .animation("swing", ResourceLocation.fromNamespaceAndPath("mymod", "staff_anim"))
        .animation("inspect", ResourceLocation.fromNamespaceAndPath("mymod", "staff_anim"))
        .action(ActionSpec.of("swing", ActionTrigger.ATTACK, "swing", true, 0.08f))
        .action(ActionSpec.of("inspect", ActionTrigger.USE, "inspect", true, 0.15f))
        .build();
    @Override public HandheldSpec getHandheldSpec() { return spec; }
}
```

2. 放置资源：`assets/mymod/models/bedrock/staff.json`（基岩版几何）、
   `assets/mymod/animations/staff_anim.json`、`assets/mymod/textures/item/staff.png`。
3. 完成——模型注册、第一人称渲染、动作输入映射全部自动接线。

> 注意：SBM 解析动画旋转时会对 X / Y 分量取反（`mul(-1, -1, 1)`）。
> 写关键帧时正负号与直觉相反（例如想让棍顶朝镜头前方挥出，X 旋转要写正值）。

## M2 多人冒烟步骤

1. 启动专用服务端：`.\gradlew.bat runServer`（世界生成完成后进入游戏）。
2. 启动两个客户端：`.\gradlew.bat runClient`（Dev）与 `.\gradlew.bat runClient2`（Dev2）。
3. 两个客户端都连接 `localhost`，各拿一根紫黑棍（`/give @s athil_samples:sample_stick`）。
4. 一方左键挥击 / 右键检视，另一方在第三人称（对方视角）应能看到对应动画；动作结束后回到静态。

已知限制（M2）：中途加入 / 错过动作开始不补帧；远端动画按服务端 `startTick` 对齐，
局域网上基本无感；核心不引入 DataComponents（推迟到 M4）。

## 里程碑

- **M1 基座（完成）**：Gradle 骨架、`ATHILAPI` 注册面、SBM 资源服务、自研动画运行时、
  每实体状态机、第一/第三人称渲染、输入动作映射。验收：紫黑测试棍第一人称挥击 / 检视动画，
  第三人称 3D 模型。构建门禁与客户端启动冒烟已通过。
- **M2 状态与同步（完成）**：操作者引擎（`IItemOperator` / `OperatorData` / 计时器 / 进度）、
  同步键注册表（`SyncedDataKey`）与网络动作帧、第三人称动画对其他玩家可见（状态机驱动）。
  验收：棍子挥击 / 检视对他人可见，多人冒烟通过。
- **M3 渲染管线**：多相机管线（RenderTarget / CameraSource / CameraCompositor）、HUD 模板与绑定总线。
- **M4 行为包**：近战 / 发射器 / 枪械行为包、公开事件、文档。


