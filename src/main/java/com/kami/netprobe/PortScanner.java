package com.kami.netprobe;
import java.io.IOException;
import java.net.Socket;
import java.net.InetSocketAddress;
public class PortScanner{
    public static boolean isPortOpen(String host, int port, int timeoutMs){
        try(Socket socket = new Socket()){
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        }catch(IOException e){
            return false;
        }
    }
    public static  void main(String[] args){
        String host = args.length > 0 ? args[0] : "127.0.0.1";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 80;
        boolean open = isPortOpen(host,port,500);
        System.out.println(host+":"+port+"->"+(open?"OPEN":"CLOSED"));
    }
}
