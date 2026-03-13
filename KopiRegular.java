public class KopiRegular extends PesananKopi {

    public KopiRegular(double hargaDasar) throws DataPesananTidakValidException {
        super(hargaDasar);
        this.namaKopi = "Kopi Regular";
    }

    @Override
    public double hitungTotalHarga() {
        return hargaDasar;
    }
}