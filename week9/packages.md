# Week9 — `adf/` 包结构及作用

## `adf.core` — 框架核心

| 包 | 作用 |
|----|------|
| `adf.core.agent` | Agent 运行时：信息、动作、通信、模块管理、预计算 |
| `adf.core.agent.info` | AgentInfo/WorldInfo/ScenarioInfo — 提供感知与世界信息 |
| `adf.core.agent.action` | 底层动作类：ActionMove/ActionClear/ActionRest/ActionRescue 等 |
| `adf.core.agent.communication` | MessageManager + 标准消息定义 |
| `adf.core.agent.module` | ModuleManager — 模块注册与查找 |
| `adf.core.agent.precompute` | PrecomputeData — 预计算数据 |
| `adf.core.agent.platoon` | Platoon/PlatoonPolice/Fire/Ambulance — 队级 agent 基类 |
| `adf.core.agent.office` | Office/OfficePolice/Fire/Ambulance — 中心 agent 基类 |
| `adf.core.component` | 组件接口定义（框架的抽象契约） |
| `adf.core.component.tactics` | 策略接口：TacticsPoliceForce 等 8 个 tactics 抽象类 |
| `adf.core.component.module.complex` | 复杂模块接口：RoadDetector/Search/TargetAllocator 等 |
| `adf.core.component.module.algorithm` | 算法模块接口：PathPlanning/Clustering |
| `adf.core.component.extaction` | 扩展动作接口：ExtAction |
| `adf.core.component.communication` | 通信组件接口：ChannelSubscriber/MessageCoordinator |
| `adf.core.component.centralized` | 集中式接口：CommandExecutor/CommandPicker |
| `adf.core.component.AbstractLoader` | 加载器抽象类 — 队伍代码入口 |
| `adf.core.launcher` | 启动器：AgentLauncher/ConfigInitializer/ConfigKey |
| `adf.core.launcher.connect` | 6 种 Connector — 连接服务器注册各类 agent |
| `adf.core.launcher.option` | 命令行参数解析：Option* 系列 |
| `adf.core.launcher.dummy` | Dummy tactics（占位策略） |
| `adf.core.debug` | 调试工具：DefaultLogger/WorldViewer |

## `adf.impl` — 默认实现

| 包 | 作用 |
|----|------|
| `adf.impl.tactics` | DefaultTactics* — 默认策略实现 |
| `adf.impl.module.complex` | DefaultRoadDetector/DefaultSearch/Default*Detector 等 |
| `adf.impl.module.algorithm` | DijkstraPathPlanning/AStarPathPlanning/KMeansClustering/FireClustering |
| `adf.impl.module.comm` | DefaultChannelSubscriber/DefaultMessageCoordinator |
| `adf.impl.extaction` | DefaultExtActionMove/Clear/Transport/FireFighting 等 |
| `adf.impl.centralized` | DefaultCommandExecutor*/DefaultCommandPicker* |
| `adf.impl.DefaultLoader` | 默认 Loader 实现 |

## `adf.Main` — 程序入口

| 类 | 作用 |
|----|------|
| `adf.Main` | main() 入口，创建 AgentLauncher 启动整个框架 |
