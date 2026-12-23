package com.kami.netprobe;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.List;
import org.junit.jupiter.api.Test;

class PortScannerTest {

    @Test
    void detectsOpenLocalPort() throws IOException {
        try (ServerSocket server = new ServerSocket(0)) {
            int port = server.getLocalPort();
            assertTrue(PortScanner.isPortOpen("127.0.0.1", port, 500));

            List<Integer> open = PortScanner.scanRange("127.0.0.1", port, port, 500);
            assertEquals(List.of(port), open);
        }
    }

    @Test
    void rejectsInvalidPortRange() {
        assertThrows(IllegalArgumentException.class,
            () -> PortScanner.scanRange("127.0.0.1", 0, 80, 200));
        assertThrows(IllegalArgumentException.class,
            () -> PortScanner.scanRange("127.0.0.1", 100, 50, 200));
        assertThrows(IllegalArgumentException.class,
            () -> PortScanner.scanRange("127.0.0.1", 1, 70000, 200));
    }
}
