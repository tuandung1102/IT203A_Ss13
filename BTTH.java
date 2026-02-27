import java.util.*;

public class BTTH {

    static class Patient {
        private int id;
        private String name;
        private int age;
        private String gender; 
        private String disease;

        public Patient(int id, String name, int age, String gender, String disease) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.disease = disease;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getGender() { return gender; }
        public String getDisease() { return disease; }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setGender(String gender) { this.gender = gender; }
        public void setDisease(String disease) { this.disease = disease; }

        @Override
        public String toString() {
            return id + " | " + name + " | " + age + " | " + gender + " | " + disease;
        }
    }

    static class PatientManager {
        private List<Patient> list = new ArrayList<>();

        public void addPatient(Patient p) {
            list.add(p);
        }

        public boolean removePatient(int id) {
            return list.removeIf(p -> p.getId() == id);
        }

        public boolean updatePatient(int id, Patient newP) {
            for (Patient p : list) {
                if (p.getId() == id) {
                    p.setName(newP.getName());
                    p.setAge(newP.getAge());
                    p.setGender(newP.getGender());
                    p.setDisease(newP.getDisease());
                    return true;
                }
            }
            return false;
        }

        public void searchByName(String name) {
            for (Patient p : list) {
                if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                    System.out.println(p);
                }
            }
        }

        public void display() {
            for (Patient p : list) {
                System.out.println(p);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientManager pm = new PatientManager();

        while (true) {
            System.out.println("\n1. Them");
            System.out.println("2. Xoa");
            System.out.println("3. Cap nhat");
            System.out.println("4. Tim kiem");
            System.out.println("5. Hien thi");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int c = sc.nextInt();
            sc.nextLine();

            if (c == 0) break;

            switch (c) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Ten: ");
                    String name = sc.nextLine();
                    System.out.print("Tuoi: ");
                    int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Gioi tinh: ");
                    String gender = sc.nextLine();
                    System.out.print("Benh ly: ");
                    String disease = sc.nextLine();
                    pm.addPatient(new Patient(id, name, age, gender, disease));
                    break;

                case 2:
                    System.out.print("Nhap ID can xoa: ");
                    id = sc.nextInt();
                    System.out.println(pm.removePatient(id) ? "Da xoa" : "Khong tim thay");
                    break;

                case 3:
                    System.out.print("Nhap ID can cap nhat: ");
                    id = sc.nextInt(); sc.nextLine();
                    System.out.print("Ten moi: ");
                    name = sc.nextLine();
                    System.out.print("Tuoi moi: ");
                    age = sc.nextInt(); sc.nextLine();
                    System.out.print("Gioi tinh moi: ");
                    gender = sc.nextLine();
                    System.out.print("Benh ly moi: ");
                    disease = sc.nextLine();
                    System.out.println(pm.updatePatient(id, new Patient(id, name, age, gender, disease)) ? "Da cap nhat" : "Khong tim thay");
                    break;

                case 4:
                    System.out.print("Nhap ten can tim: ");
                    name = sc.nextLine();
                    pm.searchByName(name);
                    break;

                case 5:
                    pm.display();
                    break;
            }
        }
    }
}