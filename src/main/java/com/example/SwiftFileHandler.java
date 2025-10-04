package com.example;

import com.jcraft.jsch.*;
import java.io.*;
import java.util.Scanner;

public class SwiftFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data.swift";

    private Session connect() throws Exception {
        JSch jsch = new JSch();
        Session session = jsch.getSession("logi", "host.docker.internal", 2222);
        session.setPassword("123456789");
        session.setConfig("StrictHostKeyChecking", "no");
        session.connect();
        return session;
    }

    public void create() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a SWIFT message (end with a single '.' line):");
        StringBuilder swiftContent = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.equals(".")) break;
            swiftContent.append(line).append("\n");
        }
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(swiftContent.toString());
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Swift file created Successfully.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath);
     BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
    System.out.println("Swift content:");
    String line = reader.readLine();
    while (line != null) {
        System.out.println(line);
        line = reader.readLine();
    }
}
       channelSftp.disconnect();
        session.disconnect();
    }

    public void update() throws Exception {
                Scanner scanner = new Scanner(System.in);
        System.out.println("Enter SWIFT message (end with a single '.' line):");
        StringBuilder swiftContent = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.equals(".")) break;
            swiftContent.append(line).append("\n");
        }
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(swiftContent.toString());
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Swift File Updated Successfully.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Swift File Deleted.");
    }
}

