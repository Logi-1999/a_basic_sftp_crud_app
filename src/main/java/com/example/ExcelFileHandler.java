package com.example;

import com.jcraft.jsch.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.Scanner;

public class ExcelFileHandler implements CrudOperations {

    private static final String RemoteFolderPath = "/upload/data.xlsx";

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
        System.out.print("Enter The Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter The Email: ");
        String email = scanner.nextLine();
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Users");
        Row rowHeader = sheet.createRow(0);
        rowHeader.createCell(0).setCellValue("Name");
        rowHeader.createCell(1).setCellValue("Email");
        Row rowData = sheet.createRow(1);
        rowData.createCell(0).setCellValue(name);
        rowData.createCell(1).setCellValue(email);
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath)) {
            workbook.write(outputStream);
        }
        workbook.close();
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Excel File Created Successfully.");
    }

    public void read() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (InputStream inputStream = channelSftp.get(RemoteFolderPath);
                Workbook workbook = new XSSFWorkbook(inputStream)) {
            Sheet sheet = workbook.getSheetAt(0);
            System.out.println("The Available Excel Contents:");
            int rowCount = sheet.getLastRowNum();
            for (int i = 0; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    System.out.println();
                    continue;
                }
                int lastCellNum = row.getLastCellNum();
                for (int j = 0; j < lastCellNum; j++) {
                    Cell cell = row.getCell(j);
                    if (cell == null) {
                        System.out.print("\t");
                    } else {
                        System.out.print(cell.toString() + "\t");
                    }
                }
                System.out.println();
            }
        }
        channelSftp.disconnect();
        session.disconnect();
    }

    public void update() throws Exception {
          Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter The Email: ");
        String email = scanner.nextLine();
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Users");
        Row rowHeader = sheet.createRow(0);
        rowHeader.createCell(0).setCellValue("Name");
        rowHeader.createCell(1).setCellValue("Email");
        Row rowData = sheet.createRow(1);
        rowData.createCell(0).setCellValue(name);
        rowData.createCell(1).setCellValue(email);
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        try (OutputStream outputStream = channelSftp.put(RemoteFolderPath)) {
            workbook.write(outputStream);
        }
        workbook.close();
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Excel File Updated Successfully.");
    }

    public void delete() throws Exception {
        Session session = connect();
        ChannelSftp channelSftp = (ChannelSftp) session.openChannel("sftp");
        channelSftp.connect();
        channelSftp.rm(RemoteFolderPath);
        channelSftp.disconnect();
        session.disconnect();
        System.out.println("Excel File Deleted Successfully.");
    }
}
