1.`AgentLauncher.java:104-109` 中 `.stream().map(...).collect(...)` 这段代码做了什么？请逐行解释

// AgentLauncher.java:104-109
List<Thread> threadList = this.connectors.stream()       // 将 connectors 列表转为 Stream 流
    .map(connector -> new Thread(() -> {                  // 为每个 connector 创建一个线程，线程执 connect 方法 
      connector.connect(launcher, this.config, loader);   // 连接 connector
    })).collect(Collectors.toList());                     // 将线程列表转为 List 列表

2.为什么要给每个 Connector 启动一个独立线程？串行连接会有什么问题？
    - 串行连接：每个 connector 连接都需要等待前一个 connector 连接完成，这会导致连接时间增加。
    - 并行连接：每个 connector 连接都可以独立进行，这可以提高连接效率。
  
