package com.example;

import com.jcraft.jsch.*;
import java.io.*;
import java.util.Scanner;

public class XmlFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data.xml";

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
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        String xmlContent = "<?xml version=\"1.0\"?>\n"
                + "<user>\n"
                + "    <name>" + name + "</name>\n"
                + "    <email>" + email + "</email>\n"
                + "</user>";
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(xmlContent);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("XML file created.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (InputStream is = channelSftp.get(RemoteFolderPath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            System.out.println("XML content:");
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
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        String xmlContent = "<?xml version=\"1.0\"?>\n"
                + "<user>\n"
                + "    <name>" + name + "</name>\n"
                + "    <email>" + email + "</email>\n"
                + "</user>";
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream))) {
            writer.write(xmlContent);
        }
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("XML file updated.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("XML file deleted.");
    }
}
