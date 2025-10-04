package com.example;

import com.jcraft.jsch.*;
import java.io.*;
import java.util.Scanner;

public class FixedLengthFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data_fixed.txt";

    private Session connect() throws Exception {
        JSch jsch = new JSch();
        Session session = jsch.getSession("logi", "host.docker.internal", 2222);
        session.setPassword("123456789");
        session.setConfig("StrictHostKeyChecking", "no");
        session.connect();
        return session;
    }

    private String lengthRestriction(String s, int n) {
        return String.format("%1$-" + n + "s", s);
    }

    public void create() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Name (maximum 10 characters): ");
        String name = scanner.nextLine();
        if (name.length() > 10) {
            System.err.println("Error: Name exceeds max length of 10 characters.");
            return;
        }
        System.out.print("Enter The Email (maximum 20 characters): ");
        String email = scanner.nextLine();
        if (email.length() > 20) {
            System.err.println("Error: Email exceeds max length of 20 characters.");
            return;
        }
        String fixedLengthLine = lengthRestriction(name, 10) + lengthRestriction(email, 20) + "\n";
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write("Name             Email               \n");
            writer.write(fixedLengthLine);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("File With Fixed Length Of Character Was Created.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            System.out.println("File Contents With Fixed Length: ");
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
        System.out.print("Enter The Name (maximum 10 characters): ");
        String name = scanner.nextLine();
        if (name.length() > 10) {
            System.err.println("Error: Name exceeds max length of 10 characters.");
            return;
        }
        System.out.print("Enter The Email (maximum 20 characters): ");
        String email = scanner.nextLine();
        if (email.length() > 20) {
            System.err.println("Error: Email exceeds max length of 20 characters.");
            return;
        }
        String fixedLengthLine = lengthRestriction(name, 10) + lengthRestriction(email, 20) + "\n";
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write("Name             Email               \n");
            writer.write(fixedLengthLine);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Fixed Length File Updated.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Fixed length file deleted.");
    }
}
