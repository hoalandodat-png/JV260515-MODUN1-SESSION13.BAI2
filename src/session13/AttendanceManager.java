package session13;

import java.util.ArrayList;
import java.util.Scanner;

class Student {

    private int id;
    private String name;

    public Student() {
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Id=" + id + ", Ten=" + name;
    }


}

interface Manage<T> {

    void add(T item);

    void update(int index, T item);

    void delete(int index);

    void display();
}

public class AttendanceManager implements Manage<Student> {

    private ArrayList<Student> stList;

    public AttendanceManager() {
        this.stList = new ArrayList<>();
    }

    @Override
    public void add(Student item) {
        stList.add(item);
        System.out.println("Sinh vien da duoc them thanh cong");
    }

    @Override
    public void update(int id, Student item) {
        int index = findIndexById(id);
        if (index != -1) {
            stList.set(index, item);
            System.out.println("Sinh vien da duoc sua thanh cong");

        } else {
            System.out.println("Khong tim thay sinh vien: " + id);

        }
    }

    @Override
    public void delete(int id) {
        int index = findIndexById(id);
        if (index != -1) {
            stList.remove(index);
            System.out.println("Da xoa thanh cong sinh vien!");

        } else {
            System.out.println("Khong tim thay sinh vien co ID: " + id);
        }
    }

    @Override
    public void display() {
        for (int i = 0; i < stList.size(); i++) {
            System.out.println((i + 1) + "." + stList.get(i));

        }
    }

    public int findIndexById(int id) {
        for (int i = 0; i < stList.size(); i++) {
            if (stList.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();
        int choice;
        do {
            System.out.println("**********MENU QUAN LY DIEM DANH**********");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Hien thi danh sach sinh vien");
            System.out.println("5. Thoat");
            System.out.println("Lua chon cua sinh vien: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    int id;
                    String name;
                    System.out.println("Nhap id sinh vien: ");
                    id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhap ten sinh vien");
                    name = sc.nextLine();
                    Student newSt = new Student(id, name);
                    manager.add(newSt);
                    break;
                case 2:
                    int idupdate;
                    String nameupdate;
                    manager.display();
                    System.out.println("Nhap id sinh vien can sua: ");
                    idupdate = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhap ten moi sinh vien");
                    nameupdate = sc.nextLine();
                    Student udSt = new Student(idupdate, nameupdate);
                    manager.update(idupdate, udSt);
                    break;
                case 3:
                    manager.display();
                    System.out.println("Nhap id sinh vien can xoa");
                    int iddelete = Integer.parseInt(sc.nextLine());
                    manager.delete(iddelete);
                    break;
                case 4:

                    System.out.println("Danh sach sinh vien: ");
                    manager.display();

                    break;
                case 5:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.err.println("Lua chon khong hop le.Chon lai");

            }
        } while (choice != 5);
        sc.close();
    }
}
