package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcraft.jsch.*;

import java.io.*;
import java.util.*;

public class JsonFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data.json";

    private Session connect() throws Exception {
        JSch jsch = new JSch();
        Session session = jsch.getSession("logi", "host.docker.internal", 2222);
        session.setPassword("123456789");
        session.setConfig("StrictHostKeyChecking", "no");
        session.connect();
        return session;
    }

    public void create() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        Map<String, Object> data = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Name: ");
        data.put("name", scanner.nextLine());
        System.out.print("Enter The Email: ");
        data.put("email", scanner.nextLine());
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath)) {
            new ObjectMapper().writeValue(outputStream, data);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("JSON File Created Successfully.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        Map<?, ?> data;
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            StringBuilder jsonContent = new StringBuilder();
            String line = reader.readLine();
            while (line != null) {
                jsonContent.append(line);
                line = reader.readLine();
            }
            data = new ObjectMapper().readValue(jsonContent.toString(), Map.class);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Read JSON: " + data);
    }
    public void update() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        Map<String, Object> data;
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath)) {
            data = new ObjectMapper().readValue(inputStream, Map.class);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter A New Name Or Any Character: ");
        String name = scanner.nextLine();
        if (!name.isEmpty())
            data.put("name", name);
        System.out.print("Enter New Email Or Any Character: ");
        String email = scanner.nextLine();
        if (!email.isEmpty())
            data.put("email", email);
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath)) {
            new ObjectMapper().writeValue(outputStream, data);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("JSON File Updated.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("JSON File Deleted.");
    }
}
