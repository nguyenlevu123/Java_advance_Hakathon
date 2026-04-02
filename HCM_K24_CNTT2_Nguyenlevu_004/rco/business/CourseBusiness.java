package rco.business;

import rco.entity.Course;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CourseBusiness {
    private List<Course> courses;

    public CourseBusiness() {
        courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void displayAll() {
        if (courses.isEmpty()) {
            System.out.println("Danh sach khoa hoc dang trong.");
            return;
        }

        System.out.printf("%-10s %-25s %-10s %-15s %-20s %-10s%n",
                "CourseId", "CourseName", "Credit", "TuitionFee", "Instructor", "Status");

        for (Course c : courses) {
            c.displayData();
        }
    }

    public void addCourse(Scanner scanner) {
        Course course = new Course();
        course.inputData(scanner);

        for (Course c : courses) {
            if (c.getCourseId().equalsIgnoreCase(course.getCourseId())) {
                System.out.println("ID da ton tai, khong the them.");
                return;
            }
        }

        courses.add(course);
        System.out.println("Them khoa hoc thanh cong.");
    }

    public void updateCourse(String id, Scanner scanner) {
        Course foundCourse = null;

        for (Course c : courses) {
            if (c.getCourseId().equalsIgnoreCase(id)) {
                foundCourse = c;
                break;
            }
        }

        if (foundCourse == null) {
            System.out.println("Khong tim thay khoa hoc co ID: " + id);
            return;
        }

        while (true) {
            System.out.print("Nhap ID moi: ");
            String newId = scanner.nextLine().trim();
            if (!newId.matches("^CO\\d{3}$")) {
                System.out.println("ID phai dung dinh dang VD: CO001");
                continue;
            }

            boolean isDuplicate = false;
            for (Course c : courses) {
                if (c != foundCourse && c.getCourseId().equalsIgnoreCase(newId)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.out.println("ID moi da ton tai.");
                continue;
            }

            foundCourse.setCourseId(newId);
            break;
        }

        while (true) {
            System.out.print("Nhap ten khoa hoc moi: ");
            String newName = scanner.nextLine().trim();
            if (newName.length() < 5) {
                System.out.println("Ten khoa hoc phai co it nhat 5 ky tu");
                continue;
            }
            foundCourse.setCourseName(newName);
            break;
        }

        while (true) {
            try {
                System.out.print("Nhap so tin chi moi: ");
                int newCredit = Integer.parseInt(scanner.nextLine());
                if (newCredit <= 0 || newCredit >= 10) {
                    System.out.println("Credit phai lon hon 0 va nho hon 10");
                    continue;
                }
                foundCourse.setCredit(newCredit);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen");
            }
        }

        while (true) {
            try {
                System.out.print("Nhap hoc phi moi: ");
                double newFee = Double.parseDouble(scanner.nextLine());
                if (newFee <= 0) {
                    System.out.println("Hoc phi phai lon hon 0");
                    continue;
                }
                foundCourse.setTuitionFee(newFee);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so");
            }
        }

        while (true) {
            System.out.print("Nhap giang vien moi: ");
            String newInstructor = scanner.nextLine().trim();
            if (newInstructor.isEmpty()) {
                System.out.println("Giang vien khong duoc de trong");
                continue;
            }
            foundCourse.setInstructor(newInstructor);
            break;
        }

        while (true) {
            System.out.print("Nhap trang thai moi (true/false): ");
            String input = scanner.nextLine().trim();
            if (!input.equalsIgnoreCase("true") && !input.equalsIgnoreCase("false")) {
                System.out.println("Chi duoc nhap true hoac false");
                continue;
            }
            foundCourse.setStatus(Boolean.parseBoolean(input));
            break;
        }

        System.out.println("Cap nhat khoa hoc thanh cong.");
    }

    public void deleteCourse(String id) {
        boolean removed = courses.removeIf(c -> c.getCourseId().equalsIgnoreCase(id));

        if (removed) {
            System.out.println("Xoa khoa hoc thanh cong.");
        } else {
            System.out.println("Khong tim thay khoa hoc co ID: " + id);
        }
    }

    public List<Course> searchByInstructor(String keyword) {
        return courses.stream()
                .filter(c -> c.getInstructor().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Course> getOpenCourses() {
        return courses.stream()
                .filter(Course::isStatus)
                .collect(Collectors.toList());
    }

    public void sortByFeeDesc() {
        courses.sort(Comparator.comparingDouble(Course::getTuitionFee).reversed());
        System.out.println("Da sap xep theo hoc phi giam dan.");
    }
}