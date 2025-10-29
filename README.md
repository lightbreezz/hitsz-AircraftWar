# AircraftWar（飞机大战）——项目说明

简要：一个基于 Java Swing 的飞机射击游戏示例

## 运行环境
- 操作系统：Windows（语音播报功能依赖 Windows SAPI）
- Java：JDK 8 及以上
- IDE：IntelliJ IDEA（已在 IntelliJ IDEA 2025.2.3 下开发测试）

## 快速运行
1. 在 IntelliJ IDEA 中打开项目根目录（包含 `src`）。
2. 运行入口：`src/edu/hitsz/application/Main.java` 的 `main` 方法。
3. 资源文件已包含在项目中：图片位于 `images/`，音频位于 `videos/`。

## 操作说明（默认）
- 鼠标：控制英雄飞机移动。
- 空格键：暂停/恢复游戏。
- 其他交互详见界面提示。

## 主要特性与实现亮点
- 平滑输入：`HeroController` 使用四个布尔标志配合 16ms 定时器实现与帧率无关的连续移动，避免依赖系统按键重复事件导致的卡顿或抖动。
- 暂停机制：按空格切换全局暂停，暂停时清除按键状态并停止相关定时器，保证恢复后无残留输入。
- 音乐管理：`MusicPlayer` 使用线程安全的延迟单例，兼顾并发性能与正确性。
- 语音播报：`ScoreAnnouncer` 通过在独立线程使用 PowerShell 调用 Windows SAPI 实现 TTS（无需额外依赖），并具备超时保护以防阻塞主线程。

## 项目结构（简要）
- `src/edu/hitsz/application/`：主程序与控制器（如 `Main.java`、`HeroController.java`、`MusicPlayer.java`、`ScoreAnnouncer.java`）。
- `src/edu/hitsz/aircraft/`、`bullet/`、`prop/`、`factory/`、`strategy/`：游戏实体、子弹、道具、工厂与射击策略。
- `images/`：游戏图片资源。
- `videos/`：背景音乐与音效资源。
- `src/edu/hitsz/DAO/`：简单的记录/排行数据持久化。

## 开发与调试建议
- 使用 IntelliJ 直接运行 `Main`，在需要调试输入或资源问题时可在 `HeroController`、`Game` 类中设置断点。
- 在非 Windows 环境或禁止调用外部进程时，语音播报功能可能不可用，可临时禁用 `ScoreAnnouncer` 的调用。


