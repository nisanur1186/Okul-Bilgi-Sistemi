import java.util.InputMismatchException;
import java.util.Scanner;

interface Notlandirilabilir {
    double ortalamaHesapla(double vize, double finalNotu);
}

abstract class Kisi implements Notlandirilabilir {
    private String ad;
    private int yas;

    public Kisi(String ad, int yas) {
        this.ad = ad;
        this.yas = yas;
    }

    public String getAd() {
        return ad;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas, int minYas, int maxYas) {
        if (yas >= minYas && yas <= maxYas) {
            this.yas = yas;
        } else {
            System.out.println("Hatalı yaş! (" + minYas + " - " + maxYas + " arası olmalıdır.)");
        }
    }

    public double ortalamaHesapla(double vize) {
        return vize;
    }

    @Override
    public double ortalamaHesapla(double vize, double finalNotu) {
        return vize * 0.4 + finalNotu * 0.6;
    }

    public abstract void bilgiYazdir();
}

class Ogrenci extends Kisi {
    private String bolum;
    private double vizeNotu;
    private double finalNotu;

    public Ogrenci(String ad, int yas, String bolum, double vizeNotu, double finalNotu) {
        super(ad, yas);
        this.bolum = bolum;
        setVizeNotu(vizeNotu);
        setFinalNotu(finalNotu);
    }

    public double getVizeNotu() {
        return vizeNotu;
    }

    public double getFinalNotu() {
        return finalNotu;
    }

    public void setVizeNotu(double vizeNotu) {
        if (vizeNotu >= 0 && vizeNotu <= 100) {
            this.vizeNotu = vizeNotu;
        } else {
            System.out.println("Hatalı not! Vize notu 0-100 arasında olmalıdır.");
        }
    }

    public void setFinalNotu(double finalNotu) {
        if (finalNotu >= 0 && finalNotu <= 100) {
            this.finalNotu = finalNotu;
        } else {
            System.out.println("Hatalı not! Final notu 0-100 arasında olmalıdır.");
        }
    }

    @Override
    public void bilgiYazdir() {
        double ort = ortalamaHesapla(vizeNotu, finalNotu);
        System.out.println("Ogrenci: " + getAd() + " | Yas: " + getYas() +
                " | Bolum: " + bolum + " | Ort: " + ort);
    }
}

class Ogretmen extends Kisi {
    private String brans;

    public Ogretmen(String ad, int yas, String brans) {
        super(ad, yas);
        this.brans = brans;
    }

    @Override
    public void bilgiYazdir() {
        System.out.println("Öğretmen: " + getAd() + " | Yaş: " + getYas() + " | Branş: " + brans);
    }
}

class Ders {
    private String dersAdi;
    private int haftalikSaat;

    public Ders(String dersAdi, int haftalikSaat) {
        this.dersAdi = dersAdi;
        this.haftalikSaat = haftalikSaat;
    }

    public void sureBilgisiYazdir() {
        int tamGun = haftalikSaat / 24;
        int kalanSaat = haftalikSaat % 24;
        System.out.println(dersAdi + " -> " + tamGun + " tam gün, " + kalanSaat + " kalan saat");
    }

    public boolean gectiMi(double ortalama, double vize, double finalNotu) {
        boolean notlarGecerli = (vize >= 0 && vize <= 100) && (finalNotu >= 0 && finalNotu <= 100);
        return notlarGecerli && (ortalama >= 55);
    }
}

public class OkulBilgiSistemi {

    public static int yasAl(Scanner sc, String unvan, int minYas, int maxYas) {
        int yas;
        do {
            System.out.print(unvan + " yaşı girin (" + minYas + "-" + maxYas + "): ");
            yas = sc.nextInt();
            if (yas < minYas || yas > maxYas) {
                System.out.println("Hata! " + unvan + " yaşı " + minYas + " ile " + maxYas + " arasında olmalıdır.");
            }
        } while (yas < minYas || yas > maxYas);
        return yas;
    }

    public static double notAl(Scanner sc, String sinavAdi) {
        double not;
        do {
            System.out.print(sinavAdi + " notu girin (0-100): ");
            not = sc.nextDouble();
            if (not < 0 || not > 100) {
                System.out.println("Hata! Not 0 ile 100 arasında olmalıdır.");
            }
        } while (not < 0 || not > 100);
        return not;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Ogrenci ogr1 = new Ogrenci("Ali Kaya", 20, "Bilgisayar Muh.", 60, 65);   // Ort: 63.0
        Ogrenci ogr2 = new Ogrenci("Elif Demir", 22, "Yazilim Muh.", 50, 40);  // Ort: 44.0
        Ogretmen hoca1 = new Ogretmen("Dr. Mehmet Ak", 45, "Nesne Yonelimli Prog.");

        Ogrenci seciliOgrenci = ogr1;

        Ders ders1 = new Ders("NTP-I", 6);

        while (true) {
            System.out.println("\n--- OKUL BİLGİ SİSTEMİ ---");
            System.out.println("1) Kişileri Listele");
            System.out.println("2) Seçili Öğrenci ve Geçen/Kalan Öğrenciler");
            System.out.println("3) Yaş Doğrulama Testi (Öğrenci 17-80 / Öğretmen 22-75)");
            System.out.println("4) 0-100 Not Gir ve Ortalama/Geçme Hesapla");
            System.out.println("5) Ders Süre Analizi (/ ve %)");
            System.out.println("0) Çıkış");
            System.out.print("\n");
            System.out.print("Seçiminiz: ");

            int secim;
            try {
                secim = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Lütfen geçerli bir sayı girin.");
                sc.next();
                continue;
            }

            if (secim == 0) {
                System.out.println("Programdan çıkılıyor...");
                break;
            }

            switch (secim) {
                case 1:
                    Kisi[] kisiler = {ogr1, ogr2, hoca1};
                    for (int i = 0; i < kisiler.length; i++) {
                        kisiler[i].bilgiYazdir();
                    }
                    break;

                case 2:
                    double seciliOrt = seciliOgrenci.ortalamaHesapla(seciliOgrenci.getVizeNotu(), seciliOgrenci.getFinalNotu());
                    System.out.println("Seçili Öğrenci: " + seciliOgrenci.getAd() + " | Ortalama: " + seciliOrt);

                    Ogrenci[] ogrenciler = {ogr1, ogr2};
                    for (int i = 0; i < ogrenciler.length; i++) {
                        Ogrenci o = ogrenciler[i];
                        double ort = o.ortalamaHesapla(o.getVizeNotu(), o.getFinalNotu());
                        String durum = ders1.gectiMi(ort, o.getVizeNotu(), o.getFinalNotu()) ? "GEÇTİ" : "KALDI";
                        System.out.println("-> " + o.getAd() + " | Ort: " + ort + " | Durum: " + durum);
                    }
                    break;

                case 3:
                    int yeniOgrYas = yasAl(sc, "Ögrenci", 17, 80);
                    ogr1.setYas(yeniOgrYas, 17, 80);

                    int yeniHocaYas = yasAl(sc, "Ögretmen", 22, 75);
                    hoca1.setYas(yeniHocaYas, 22, 75);
                    System.out.println("Güncel yaşlar -> Ögrenci: " + ogr1.getYas() + ", Ögretmen: " + hoca1.getYas());
                    break;

                case 4:
                    double vize = notAl(sc, "Vize");
                    double finalNot = notAl(sc, "Final");
                    seciliOgrenci.setVizeNotu(vize);
                    seciliOgrenci.setFinalNotu(finalNot);

                    double yeniOrt = seciliOgrenci.ortalamaHesapla(vize, finalNot);
                    System.out.println("Hesaplanan Ortalama: " + yeniOrt);
                    if (ders1.gectiMi(yeniOrt, vize, finalNot)) {
                        System.out.println("Durum: GEÇTİ");
                    } else {
                        System.out.println("Durum: KALDI");
                    }
                    break;

                case 5:
                    ders1.sureBilgisiYazdir();
                    break;

                default:
                    System.out.println("Geçersiz menü seçimi!");
                    break;
            }
        }

        sc.close();
    }
}