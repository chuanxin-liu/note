# Week9 — Server 启动顺序（读 start.sh）

```
1. processArgs          解析命令行参数（-m 地图 -c 配置 -t 队伍 ...）
2. 清理旧日志            rm -f $LOGDIR/*.log
3. kill.sh              杀掉旧进程
4. startKernel          ★ 先启动内核（kernel.StartKernel）
                         等待日志出现 "Listening for connections"
5. startSims            ★ 再启动模拟器（按顺序，每个都等 success）：
    ① misc     — 平民/杂项模拟器 (misc.MiscSimulator)
    ② traffic  — 交通模拟器 (traffic3.simulator.TrafficSimulator)
    ③ collapse — 建筑坍塌模拟器 (collapse.CollapseSimulator)
    ④ clear    — 路障清除模拟器 (clear.ClearSimulator)
    ⑤ civilian — 平民 agent (sample.SampleCivilian)
    （fire / ignition 被注释掉了）
6. startViewer          ★ 启动可视化查看器 (sample.SampleViewer)
7. startViewerEventLogger ★ 启动事件日志记录器 (SampleViewerEventLogger)
8. echo "Start your agents"  ★ 提示此时才由用户手动启动 Agent 队伍
9. waitFor "Kernel has shut down"  等待仿真结束
10. kill.sh             清理所有进程
```

