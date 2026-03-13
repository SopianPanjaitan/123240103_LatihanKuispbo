public abstract class PesananKopi {

    protected String namaKopi;
    protected double hargaDasar;

    public PesananKopi(double hargaDasar) throws DataPesananTidakValidException {

        if (hargaDasar <= 0) {
            throw new DataPesananTidakValidException("Harga dasar harus lebih dari 0!");
        }

        this.hargaDasar = hargaDasar;
    }

    public String getNamaKopi() {
        return namaKopi;
    }

    public abstract double hitungTotalHarga();
}