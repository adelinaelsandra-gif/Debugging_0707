public class LatihanDebug_0_ADABUG {
    public static void main(String[] args) {
        int[] stokBuku = {5, 3, 0, 8};
        String judul = null;

        for (int i = 0; i <= stokBuku.length; i++) {
            System.out.println("Stok ke-" + i + ": " + stokBuku[i]);
        }

        boolean stokHabis = (stokBuku[0] == 0);
        if (stokHabis == true) {
            System.out.println("Stok habis");
        } else {
            System.out.println("Stok tersedia");
        }

        System.out.println(judul.length());  // BONUS: akan NullPointerException
    }
}