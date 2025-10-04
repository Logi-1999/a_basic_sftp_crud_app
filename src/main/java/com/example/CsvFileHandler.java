package com.example;

import com.jcraft.jsch.*;
import java.io.*;
import java.util.*;

public class CsvFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data.csv";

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
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter The Email: ");
        String email = scanner.nextLine();
        String csvContentFinal = "name,email\n" + name + "," + email + "\n";
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(csvContentFinal);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("CSV File Created Successfully.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            for (String availableRecords = reader.readLine(); availableRecords != null; availableRecords = reader
                    .readLine()) {
                System.out.println(availableRecords);
            }
        }
        channelSftp.disconnect();
        session.disconnect();
    }

    public void update() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter The Email: ");
        String email = scanner.nextLine();
        String csvContentFinal = "name,email\n" + name + "," + email + "\n";
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(csvContentFinal);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("CSV File Updated Successfully.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("CSV File Deleted Successfully.");
    }
}
