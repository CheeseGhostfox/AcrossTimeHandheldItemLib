# Across Time Handheld Item Lib (越宙械基)

[![License](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.2-green.svg)]()
[![NeoForge](https://img.shields.io/badge/NeoForge-26.2.0.59-orange.svg)]()

**Across Time Handheld Item Lib** 是一款专为 **Minecraft 26.2 NeoForge** 设计的高自由度、基础设施级手持物品框架库 (Library Mod)。

本模组旨在为广大模组作者提供一套媲美 TACZ (TaC Zero) 的高性能 3D 模型渲染管线、第一人称与第三人称动画状态机、双模式瞄准系统（全局 FOV & PIP 画中画）、动态扫掠空间碰撞判定 (Swept-OBB) 及丰富的预设物品功能模板。

> ⚠️ **注意**：本模组本身不包含除测试示例外的任何实际游戏物品与枪械语义，仅作为通用手持物品基础设施供其他模组调用。

---

## 核心特性

1. **渲染与动画核心 (Render & Animation Engine)**
   - **ViewModel 管线**: 处理第一人称手臂与物品的模型联动、Camera Offset 与 Bobbing 手臂摇晃。
   - **动画状态机与事件**: 支持动画关键帧事件触发（如判定框激活、音效播放、粒子生成、装填步骤）。
   - **双模式瞄准系统**: 支持 **全局 FOV 平滑缩放** 与 **双重渲染 / 镜内画中画 (PIP / Stencil Scope)** 瞄准模式。

2. **四大功能预设模板 (Presets & APIs)**
   - **工具类模板 (`BaseToolHandheldItem`)**: 参数化挖掘等级、挖掘速度、耐久度、检视动作及预置能力扩展（剥皮、耕地、铲路）。
   - **近战武器类模板 (`BaseMeleeHandheldItem`)**: 多段连击链、前后摇取消与保护、**基于动画骨骼轨迹的动态 Swept-OBB 空间碰撞判定**。
   - **发射器类模板 (`BaseLauncherHandheldItem`)**: 多段式开火/拉栓/装填动画，多种弹道（光速射线/抛物实体/散弹），**三种供弹容器**（计数型、沉浸式混压混装型、数值容量型）。
   - **自由扩展通用模板 (`CustomHandheldItem`)**: 彻底解耦，可任意组装并调用所有底座能力。

---

## 开源协议与贡献

- **开源协议**: 本项目完全基于 **[Apache-2.0 License](LICENSE)** 开源。
- **目标环境**: Minecraft 26.2 / NeoForge 26.2.0.59 / Java 25 / Gradle 9.2.1

---

## 构建与运行

```powershell
# 编译项目
.\gradlew.bat compileJava

# 构建 Mod Jar 包
.\gradlew.bat build

# 运行开发客户端测试
.\gradlew.bat runClient
```
