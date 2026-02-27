import java.util.*;

class Medicine {
    String drugId, drugName;
    double unitPrice;
    int quantity;

    public Medicine(String drugId, String drugName, double unitPrice, int quantity) {
        this.drugId = drugId;
        this.drugName = drugName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    double getTotal() {
        return unitPrice * quantity;
    }
}

public class B6 {
    static List<Medicine> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static Medicine findById(String id) {
        for (Medicine m : cart)
            if (m.drugId.equalsIgnoreCase(id)) return m;
        return null;
    }

    static void addMedicine() {
        System.out.print("Ma thuoc: ");
        String id = sc.nextLine();
        Medicine m = findById(id);

        System.out.print("Ten thuoc: ");
        String name = sc.nextLine();
        System.out.print("Don gia: ");
        double price = sc.nextDouble();
        System.out.print("So luong: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (m != null) {
            m.quantity += qty;
        } else {
            cart.add(new Medicine(id, name, price, qty));
        }
    }

    static void updateQuantity() {
        System.out.print("Nhap ma thuoc: ");
        String id = sc.nextLine();
        Medicine m = findById(id);
        if (m == null) return;

        System.out.print("So luong moi: ");
        int q = sc.nextInt(); sc.nextLine();
        if (q == 0) cart.remove(m);
        else m.quantity = q;
    }

    static void removeMedicine() {
        System.out.print("Nhap ma thuoc: ");
        String id = sc.nextLine();
        cart.removeIf(m -> m.drugId.equalsIgnoreCase(id));
    }

    static void printInvoice() {
        double sum = 0;
        System.out.println("ID\tTen\tGia\tSL\tThanh tien");
        for (Medicine m : cart) {
            double t = m.getTotal();
            sum += t;
            System.out.println(m.drugId + "\t" + m.drugName + "\t" + m.unitPrice + "\t" + m.quantity + "\t" + t);
        }
        System.out.println("Tong tien: " + sum);
        cart.clear();
    }

    static void cheapMedicines() {
        for (Medicine m : cart)
            if (m.unitPrice < 50000)
                System.out.println(m.drugId + " | " + m.drugName + " | " + m.unitPrice);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Them 2.Sua SL 3.Xoa 4.In hoa don 5.Thuoc re 0.Thoat");
            System.out.print("Chon: ");
            int c = sc.nextInt(); sc.nextLine();
            if (c == 0) break;
            if (c == 1) addMedicine();
            if (c == 2) updateQuantity();
            if (c == 3) removeMedicine();
            if (c == 4) printInvoice();
            if (c == 5) cheapMedicines();
        }
    }
}