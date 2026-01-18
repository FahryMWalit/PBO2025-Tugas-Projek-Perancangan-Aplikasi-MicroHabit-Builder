import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HabitManager manager = new HabitManager();
        int pilihan = -1;

        do {
            System.out.println("\n=== MICROHABIT BUILDER ===");
            System.out.println("1. Tambah Kebiasaan");
            System.out.println("2. Lihat Daftar Kebiasaan");
            System.out.println("3. Update Progres Kebiasaan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Kebiasaan: ");
                    String nama = input.nextLine();

                    System.out.print("Deskripsi: ");
                    String desk = input.nextLine();

                    System.out.print("Target Harian: ");
                    int target;
                    try {
                        target = Integer.parseInt(input.nextLine());
                        if (target <= 0) {
                            System.out.println("Target harus lebih dari 0!");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Target harus berupa angka!");
                        break;
                    }

                    manager.tambahHabit(new Habit(nama, desk, target));
                    System.out.println("Kebiasaan berhasil ditambahkan!");
                    break;

                case 2:
                    manager.tampilkanHabit();
                    break;

                case 3:
                    manager.tampilkanHabit();
                    if (manager.isEmpty()) {
                        break;
                    }

                    System.out.print("Pilih nomor kebiasaan: ");
                    int index;
                    try {
                        index = Integer.parseInt(input.nextLine()) - 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Input harus berupa angka!");
                        break;
                    }

                    Habit h = manager.getHabit(index);
                    if (h != null) {
                        h.tambahProgres();
                        System.out.println("Progres diperbarui!");
                    } else {
                        System.out.println("Nomor kebiasaan tidak valid.");
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan MicroHabit Builder!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}
