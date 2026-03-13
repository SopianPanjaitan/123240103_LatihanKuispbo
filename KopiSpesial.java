public class KopiSpesial extends PesananKopi implements Refill {

    public KopiSpesial(double hargaDasar) throws DataPesananTidakValidException {
        super(hargaDasar);
        this.namaKopi = "Kopi Spesial";
    }

    @Override
    public double hitungTotalHarga() {
        return hargaDasar + 10000;
    }

    @Override
    public void cetakInfoRefill() {
        System.out.println("Gratis Refill Sekali KopiKita");
    }
}