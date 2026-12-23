package com.kami.netprobe;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class PortScanner {

    public static boolean isPortOpen(String host, int port, int timeoutMs) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static List<Integer> scanRange(String host, int startPort, int endPort, int timeoutMs) {
        if (startPort < 1 || endPort > 65535 || startPort > endPort) {
            throw new IllegalArgumentException(
                "Invalid port range: " + startPort + "-" + endPort + " (must be 1..65535)"
            );
        }

        List<Integer> openPorts = new ArrayList<>();
        for (int port = startPort; port <= endPort; port++) {
            if (isPortOpen(host, port, timeoutMs)) {
                openPorts.add(port);
            }
        }
        return openPorts;
    }

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "127.0.0.1";
        int startPort = args.length > 1 ? Integer.parseInt(args[1]) : 1;
        int endPort = args.length > 2 ? Integer.parseInt(args[2]) : 1024;

        System.out.println("Scanning " + host + " ports " + startPort + "-" + endPort + "...");
        List<Integer> openPorts = scanRange(host, startPort, endPort, 200);

        if (openPorts.isEmpty()) {
            System.out.println("No open ports found.");
        } else {
            System.out.println("Open ports: " + openPorts);
        }
    }
}
