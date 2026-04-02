package rco.presentation;

import rco.business.CourseBusiness;
import rco.entity.Course;

import java.util.List;
import java.util.Scanner;

public class CourseManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CourseBusiness management = new CourseBusiness();

        while (true) {
            System.out.println("\n**************** QUAN LY KHOA HOC ****************");
            System.out.println("1. Hien thi danh sach toan bo khoa hoc");
            System.out.println("2. Them moi khoa hoc");
            System.out.println("3. Cap nhat thong tin theo ma");
            System.out.println("4. Xoa khoa hoc theo ma");
            System.out.println("5. Tim kiem khoa hoc theo ten giang vien");
            System.out.println("6. Loc cac khoa hoc dang mo");
            System.out.println("7. Sap xep khoa hoc theo hoc phi giam dan");
            System.out.println("8. Thoat");
            System.out.print("Chon: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui long nhap so tu 1 den 8");
                continue;
            }

            switch (choice) {
                case 1:
                    management.displayAll();
                    break;

                case 2:
                    while (true) {
                        management.addCourse(scanner);
                        System.out.print("Ban co muon them nua khong? (y/n): ");
                        String cont = scanner.nextLine();
                        if (!cont.equalsIgnoreCase("y")) {
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhap ID khoa hoc can cap nhat: ");
                    String idUpdate = scanner.nextLine();
                    management.updateCourse(idUpdate, scanner);
                    break;

                case 4:
                    System.out.print("Nhap ID khoa hoc can xoa: ");
                    String idDelete = scanner.nextLine();
                    management.deleteCourse(idDelete);
                    break;

                case 5:
                    System.out.print("Nhap ten giang vien can tim: ");
                    String keyword = scanner.nextLine();
                    List<Course> result = management.searchByInstructor(keyword);

                    if (result.isEmpty()) {
                        System.out.println("Khong tim thay khoa hoc nao.");
                    } else {
                        System.out.printf("%-10s %-25s %-10s %-15s %-20s %-10s%n",
                                "CourseId", "CourseName", "Credit", "TuitionFee", "Instructor", "Status");
                        for (Course c : result) {
                            c.displayData();
                        }
                    }
                    break;

                case 6:
                    List<Course> openCourses = management.getOpenCourses();

                    if (openCourses.isEmpty()) {
                        System.out.println("Khong co khoa hoc dang mo.");
                    } else {
                        System.out.printf("%-10s %-25s %-10s %-15s %-20s %-10s%n",
                                "CourseId", "CourseName", "Credit", "TuitionFee", "Instructor", "Status");
                        for (Course c : openCourses) {
                            c.displayData();
                        }
                    }
                    break;

                case 7:
                    management.sortByFeeDesc();
                    management.displayAll();
                    break;

                case 8:
                    System.out.println("Thoat chuong trinh.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Vui long chon tu 1 den 8");
            }
        }
    }
}