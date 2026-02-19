import java.util.ArrayList;
import java.util.Scanner;

public class Restaurantmain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Restaurant menu = new Restaurant();
		menu.tambahMenuMakanan("Pizza", 250000, 20);
		menu.tambahMenuMakanan("Spaghetti", 80000, 20);
		menu.tambahMenuMakanan("Tenderloin Steak", 60000, 30);
		menu.tambahMenuMakanan("Chicken Steak", 45000, 30);

		ArrayList<String> rincian = new ArrayList<>();
		ArrayList<Integer> qtyList = new ArrayList<>();
		ArrayList<Double> subtotalList = new ArrayList<>();
		double total = 0.0;

		while (true) {
			menu.tampilMenuMakanan();
			System.out.println("0. Keluar");
			System.out.print("Pilih nomor menu untuk pesan (0 keluar): ");
			int pilih;
			try {
				pilih = sc.nextInt();
			} catch (java.util.InputMismatchException e) {
				System.out.println("Input tidak valid.");
				sc.nextLine();
				continue;
			}
			if (pilih == 0) {
				System.out.println("Terima kasih. Sampai jumpa!");
				break;
			}
			int jumlahMenu = menu.getJumlahMenu();
			if (pilih < 1 || pilih > jumlahMenu) {
				System.out.println("Pilihan tidak valid.");
				continue;
			}
			System.out.print("Jumlah pesan: ");
			int qty;
			try {
				qty = sc.nextInt();
			} catch (java.util.InputMismatchException e) {
				System.out.println("Input tidak valid.");
				sc.nextLine();
				continue;
			}
			boolean berhasil = menu.pesanMenu(pilih - 1, qty);
			if (berhasil) {
				String nama = menu.getNamaMakanan(pilih - 1);
				double harga = menu.getHargaMakanan(pilih - 1);
				double sub = harga * qty;
				rincian.add(nama);
				qtyList.add(qty);
				subtotalList.add(sub);
				total += sub;
			}
		}

		// Tampilkan ringkasan pesanan dan total sebelum keluar
		if (!rincian.isEmpty()) {
			System.out.println("\n=== Rincian Pesanan ===");
			for (int i = 0; i < rincian.size(); i++) {
				System.out.println((i + 1) + ". " + rincian.get(i) + " x" + qtyList.get(i)
					+ " = Rp. " + subtotalList.get(i));
			}
			System.out.println("Total: Rp. " + total);
		}

		sc.close();
	}
}