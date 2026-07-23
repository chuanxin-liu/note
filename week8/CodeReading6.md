1. Agent 和 Server 之间用的是什么协议？数据是什么格式？
- Agent 和 Server 之间用的是 HTTP 协议，数据是 JSON 格式。
- Agent 和 Server 之间的通信是异步的，Agent 会将数据发送到 Server，Server 会将数据返回给 Agent。

2.数据为什么要序列化？直接传 Java 对象行不行？
- 数据序列化是为了将数据转换为可传输的格式，例如 JSON 格式。
- 直接传 Java 对象行不行，因为 Java 对象是引用类型，不能直接通过 HTTP 传输。
- 序列化后，数据可以被 Server 解析并使用。