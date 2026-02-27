import java.util.*;

class Patient {
    String id, fullName, diagnosis;
    int age;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return id + " | " + fullName + " | " + age + " | " + diagnosis;
    }
}

public class B5 {
    static List<Patient> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static Patient findById(String id) {
        for (Patient p : list)
            if (p.id.equals(id)) return p;
        return null;
    }

    static void add() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        if (findById(id) != null) {
            System.out.println("ID da ton tai");
            return;
        }
        System.out.print("Ten: ");
        String name = sc.nextLine();
        System.out.print("Tuoi: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Chan doan: ");
        String d = sc.nextLine();
        list.add(new Patient(id, name, age, d));
    }

    static void update() {
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();
        Patient p = findById(id);
        if (p == null) {
            System.out.println("Khong tim thay");
            return;
        }
        System.out.print("Chan doan moi: ");
        p.diagnosis = sc.nextLine();
    }

    static void remove() {
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();
        list.removeIf(p -> p.id.equals(id));
    }

    static void sortList() {
        list.sort((a, b) -> {
            if (b.age != a.age) return b.age - a.age;
            return a.fullName.compareToIgnoreCase(b.fullName);
        });
        for (Patient p : list) System.out.println(p);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Them  2.Cap nhat  3.Xoa  4.Sap xep  0.Thoat");
            System.out.print("Chon: ");
            int c = sc.nextInt(); sc.nextLine();
            if (c == 0) break;
            if (c == 1) add();
            if (c == 2) update();
            if (c == 3) remove();
            if (c == 4) sortList();
        }
    }
}