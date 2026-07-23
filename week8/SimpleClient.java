import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * 简单的 TCP 客户端：连接 localhost:27931（RCRS Kernel 端口），
 * 发送一行文本后关闭连接。
 *
 * 注意：RCRS Kernel 使用 Protocol Buffers 通信，直接发文本不会被正确解析。
 * 本示例仅验证 TCP 连通性。
 */
public class SimpleClient {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 27931;

        System.out.println("Connecting to " + host + ":" + port + " ...");

        try (Socket socket = new Socket(host, port)) {

            System.out.println("Connected! Remote: " + socket.getRemoteSocketAddress());

            // 发送一条文本消息
            OutputStream out = socket.getOutputStream();
            String message = "Hello, RCRS Kernel!\n";
            out.write(message.getBytes(StandardCharsets.UTF_8));
            out.flush();
            System.out.println("Sent: " + message.trim());

        } catch (java.net.ConnectException e) {
            System.out.println("Connection refused — is the Kernel running?");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Client disconnected.");
    }
}
