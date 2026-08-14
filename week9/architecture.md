

┌──────────────────────────────────────────────────────────┐
│ 第1层 Tactics 策略层  (adf.core.component.tactics)         │
│   TacticsPoliceForce / FireBrigade / AmbulanceTeam        │
│   TacticsPoliceOffice / FireStation / AmbulanceCentre     │
│   → 定义每类 agent 的顶层行为策略（think 主循环）            │
├──────────────────────────────────────────────────────────┤
│ 第2层 Module 模块层  (adf.core.component.module)           │
│   complex 复杂模块: RoadDetector / Search / HumanDetector  │
│                     TargetAllocator / TargetDetector ...   │
│   algorithm 算法模块: PathPlanning / Clustering            │
│   → 处理具体子任务 + 基础算法                               │
├──────────────────────────────────────────────────────────┤
│ 第3层 Action 动作层  (extaction + agent.action)            │
│   ExtAction: Move / Clear / Transport / FireFighting ...   │
│   Action:    ActionMove / ActionClear / ActionRest ...     │
│   → 执行具体动作，返回每步要发的 Action                      │
├──────────────────────────────────────────────────────────┤
│ 第4层 Infrastructure 基础设施层 (agent + launcher + impl)  │
│   info: AgentInfo / WorldInfo / ScenarioInfo               │
│   communication: MessageManager / ChannelSubscriber        │
│   module: ModuleManager                                    │
│   launcher: AgentLauncher / Connector* / Option*           │
│   impl: DefaultTactics* / DefaultModule* / DefaultExtAction*│
│   → 运行时支撑、信息、通信、模块管理、启动连接、默认实现        │
└──────────────────────────────────────────────────────────┘
