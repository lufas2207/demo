import java.util.Scanner;

/**
 * <h1>Program Pemesanan Hotel</h1>
 * <p>
 * Kelas <b>HotelBooking</b> digunakan untuk melakukan proses pemesanan kamar hotel.
 * Program ini menghitung total biaya berdasarkan lama menginap dan harga per malam,
 * serta memberikan diskon 10% jika tamu menginap lebih dari 5 malam.
 * </p>
 *
 * <p><b>Fitur Refactoring yang Diterapkan:</b></p>
 * <ul>
 *   <li>Encapsulate Field</li>
 *   <li>Replace Magic Number with Symbolic Constant</li>
 *   <li>Extract Method</li>
 *   <li>Rename Method</li>
 *   <li>Inline Variable</li>
 *   <li>Move Method (main dipindah ke bawah class)</li>
 * </ul>
 *
 * @author Dwiyoga Rizki Pratama
 * @version 1.0
 */
public class HotelBooking {

    /** Nama tamu hotel */
    private String guestName;

    /** Jenis kamar (Standard, Deluxe, Suite) */
    private String roomType;

    /** Lama menginap dalam malam */
    private int stayDuration;

    /** Harga per malam */
    private double pricePerNight;

    /** Diskon 10% jika lama menginap melebihi batas */
    private static final double DISCOUNT_RATE = 0.1;

    /** Lama minimal untuk mendapatkan diskon */
    private static final int DISCOUNT_MIN_DAYS = 5;

    /**
     * Konstruktor untuk membuat objek pemesanan hotel baru.
     *
     * @param guestName nama tamu yang memesan
     * @param roomType jenis kamar yang dipesan
     * @param stayDuration lama menginap (dalam malam)
     * @param pricePerNight harga kamar per malam
     */
    public HotelBooking(String guestName, String roomType, int stayDuration, double pricePerNight) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.stayDuration = stayDuration;
        this.pricePerNight = pricePerNight;
    }

    /**
     * Menghitung total harga pemesanan.
     * Jika lama menginap lebih dari {@link #DISCOUNT_MIN_DAYS},
     * maka total harga akan dikurangi diskon sebesar {@link #DISCOUNT_RATE}.
     *
     * @return total harga yang harus dibayar setelah diskon (jika berlaku)
     */
    public double calculateTotal() {
        double total = stayDuration * pricePerNight;
        if (stayDuration > DISCOUNT_MIN_DAYS) {
            total -= total * DISCOUNT_RATE;
        }
        return total;
    }

    /**
     * Menampilkan detail informasi pemesanan hotel ke layar.
     * Termasuk nama tamu, jenis kamar, lama menginap, harga per malam,
     * dan total biaya setelah perhitungan diskon.
     */
    public void displayInfo() {
        System.out.println("\n===== DETAIL PEMESANAN HOTEL =====");
        System.out.println("Nama Tamu     : " + guestName);
        System.out.println("Jenis Kamar   : " + roomType);
        System.out.println("Lama Inap     : " + stayDuration + " malam");
        System.out.println("Harga/Malam   : Rp" + pricePerNight);
        System.out.println("Total Bayar   : Rp" + calculateTotal());
        System.out.println("==================================");
    }

    // ==========================
    // Getter & Setter
    // ==========================

    /**
     * Mengambil nama tamu.
     *
     * @return nama tamu
     */
    public String getGuestName() { return guestName; }

    /**
     * Mengatur nama tamu.
     *
     * @param guestName nama tamu baru
     */
    public void setGuestName(String guestName) { this.guestName = guestName; }

    /**
     * Mengambil jenis kamar.
     *
     * @return jenis kamar
     */
    public String getRoomType() { return roomType; }

    /**
     * Mengatur jenis kamar.
     *
     * @param roomType jenis kamar baru
     */
    public void setRoomType(String roomType) { this.roomType = roomType; }

    /**
     * Mengambil lama menginap.
     *
     * @return lama menginap dalam malam
     */
    public int getStayDuration() { return stayDuration; }

    /**
     * Mengatur lama menginap.
     *
     * @param stayDuration jumlah malam menginap
     */
    public void setStayDuration(int stayDuration) { this.stayDuration = stayDuration; }

    /**
     * Mengambil harga per malam.
     *
     * @return harga per malam
     */
    public double getPricePerNight() { return pricePerNight; }

    /**
     * Mengatur harga per malam.
     *
     * @param pricePerNight harga kamar per malam
     */
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }

    /**
     * Metode utama (main method) untuk menjalankan program.
     * <p>
     * Program akan meminta input dari pengguna, lalu menampilkan hasil
     * perhitungan pemesanan hotel menggunakan objek {@link HotelBooking}.
     * </p>
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Tamu: ");
        String name = input.nextLine();

        System.out.print("Masukkan Jenis Kamar (Standard/Deluxe/Suite): ");
        String room = input.nextLine();

        System.out.print("Masukkan Lama Menginap (malam): ");
        int nights = input.nextInt();

        System.out.print("Masukkan Harga per Malam: Rp");
        double price = input.nextDouble();

        // Inline Variable: langsung panggil tanpa simpan variabel sementara
        new HotelBooking(name, room, nights, price).displayInfo();

        input.close();
    }
}
