package rco.entity;

import java.util.Scanner;

public class Course {
    private String courseId;
    private String courseName;
    private int credit;
    private double tuitionFee;
    private String instructor;
    private boolean status; // true: dang mo, false: da dong

    public Course() {
    }

    public Course(String courseId, String courseName, int credit, double tuitionFee, String instructor, boolean status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.status = status;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ID: ");
            String input = scanner.nextLine().trim();
            if (!input.matches("^CO\\d{3}$")) {
                System.out.println("ID phai dung dinh dang VD: CO001");
                continue;
            }
            this.courseId = input;
            break;
        }

        while (true) {
            System.out.print("Nhap ten khoa hoc: ");
            String input = scanner.nextLine().trim();
            if (input.length() < 5) {
                System.out.println("Ten khoa hoc phai co it nhat 5 ky tu");
                continue;
            }
            this.courseName = input;
            break;
        }

        while (true) {
            try {
                System.out.print("Nhap so tin chi: ");
                int input = Integer.parseInt(scanner.nextLine());
                if (input <= 0 || input >= 10) {
                    System.out.println("Credit phai lon hon 0 va nho hon 10");
                    continue;
                }
                this.credit = input;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen");
            }
        }

        while (true) {
            try {
                System.out.print("Nhap hoc phi: ");
                double input = Double.parseDouble(scanner.nextLine());
                if (input <= 0) {
                    System.out.println("Hoc phi phai lon hon 0");
                    continue;
                }
                this.tuitionFee = input;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so");
            }
        }

        while (true) {
            System.out.print("Nhap giang vien phu trach: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Giang vien phu trach khong duoc de trong");
                continue;
            }
            this.instructor = input;
            break;
        }

        while (true) {
            System.out.print("Nhap trang thai (true/false): ");
            String input = scanner.nextLine().trim();
            if (!input.equalsIgnoreCase("true") && !input.equalsIgnoreCase("false")) {
                System.out.println("Chi duoc nhap true hoac false");
                continue;
            }
            this.status = Boolean.parseBoolean(input);
            break;
        }
    }

    public void displayData() {
        System.out.printf("%-10s %-25s %-10d %-15.2f %-20s %-10s%n",
                courseId,
                courseName,
                credit,
                tuitionFee,
                instructor,
                status ? "Dang mo" : "Da dong");
    }
}