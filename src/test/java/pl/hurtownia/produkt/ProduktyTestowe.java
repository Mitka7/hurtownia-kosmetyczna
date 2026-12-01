package pl.hurtownia.produkt;

import java.math.BigDecimal;

/**
 * Tworzy produkty do testów, żeby nie powtarzać tego kodu w każdej klasie testowej.
 * @author nvirek
 */
public final class ProduktyTestowe {

    private ProduktyTestowe() {
    }

    /**
     * @return aktywny produkt z kategorii TWARZ
     */
    public static Produkt utworzProdukt(String kod, String cena, int stan) {
        Produkt produkt = new Produkt();
        produkt.setKod(kod);
        produkt.setNazwa("Produkt " + kod);
        produkt.setKategoria(Kategoria.TWARZ);
        produkt.setCena(new BigDecimal(cena));
        produkt.setStan(stan);
        return produkt;
    }
}
