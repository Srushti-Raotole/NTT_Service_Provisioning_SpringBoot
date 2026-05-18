package com.example.NTT_SERVICE_PROVISIONING.Config;


import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Properties;

public class SSHConnection {

    private static final String SSH_USERNAME = "vegyan";
    private static final String SSH_PASSWORD = "k0&j3n)c";
    private static final String SSH_IP = "10.10.5.4";

//    private static final String SSH_USERNAME = "root2";
//    private static final String SSH_PASSWORD = "Vegayan@2023";
//    private static final String SSH_IP = "192.168.0.56";


    private static final int SSH_PORT = 22;

    private Session session;

    public SSHConnection() {
    }

    // Open SSH session
    public void open() throws JSchException {
        JSch jsch = new JSch();
        session = jsch.getSession(SSH_USERNAME, SSH_IP, SSH_PORT);
        session.setPassword(SSH_PASSWORD);

        Properties config = new Properties();
        config.put("StrictHostKeyChecking", "no");
        session.setConfig(config);

        System.out.println("Connecting SSH to " + SSH_IP + " ...");
        session.connect(30000);
        System.out.println("Connected.");
    }



    public String runCommand(String command) throws Exception {

        if (session == null || !session.isConnected()) {
            throw new RuntimeException("SSH session is not connected. Call open() first.");
        }

        ChannelExec channel = (ChannelExec) session.openChannel("exec");
        channel.setCommand(command);
        channel.setInputStream(null);

        InputStream in = channel.getInputStream();
        InputStream err = channel.getErrStream();
        channel.connect();

        StringBuilder output = new StringBuilder();
        byte[] buffer = new byte[1024];

        while (true) {

            while (in.available() > 0) {
                int i = in.read(buffer, 0, buffer.length);
                if (i < 0) break;
                output.append(new String(buffer, 0, i));
            }

            while (err.available() > 0) {
                int i = err.read(buffer, 0, buffer.length);
                if (i < 0) break;
                output.append(new String(buffer, 0, i));
            }

            if (channel.isClosed() && in.available() == 0 && err.available() == 0) {
                break;
            }

            Thread.sleep(1000);
        }

        int exitStatus = channel.getExitStatus();
        System.out.println("Exit Status: " + exitStatus);

        channel.disconnect();
        return output.toString();
    }

    // Close SSH session
    public void close() {
        if (session != null && session.isConnected()) {
            session.disconnect();
            System.out.println("SSH session closed.");
        }
    }

    // Helper method to run command quickly
    public static String execute(String command) {
        System.out.println("command:"+command);
        SSHConnection ssh = new SSHConnection();
        try {
            ssh.open();
            String result = ssh.runCommand(command);
//            System.out.println("result:"+result);
            ssh.close();
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}
