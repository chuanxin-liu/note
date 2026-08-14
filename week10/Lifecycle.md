# Week10 — Agent 生命周期

## 一句话流程

> 程序启动 → 连接服务器 → 初始化 → 每回合思考决策，直到仿真结束。

## 完整调用链

```
Main.main()
  → AgentLauncher.init()     解析配置、加载队伍代码、注册 6 种 Connector
  → start()                  开 6 个线程并行连接服务器
      → Connector.connect()  建立 TCP 连接
      → postConnect()        连接成功：初始化世界信息（只做一次）
      → 每回合 processSense() → think()   接收世界变化 → 做决策
```

## 6 种 Connector

| Connector | 角色 |
|-----------|------|
| ConnectorPoliceForce | 警察队 |
| ConnectorFireBrigade | 消防队 |
| ConnectorAmbulanceTeam | 救护队 |
| ConnectorPoliceOffice | 警察局 |
| ConnectorFireStation | 消防站 |
| ConnectorAmbulanceCentre | 救护中心 |

前三个是**队**（地上跑的），后三个是**中心**（指挥用的）。

## postConnect() vs think()

- `postConnect()` 先执行，**只做一次**：连接成功后初始化世界信息
- `think()` 后执行，**每回合都做**：仿真开始后持续做决策

因为要先「连上 + 初始化」才能「思考」。

## think() 抛异常会怎样？

不会崩。框架用 `try-catch` 包住了，只打印错误，下个回合继续正常跑。
