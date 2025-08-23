package tapaz;

public class Main {
    public static void main(String[] args) {
        City baku = new City();
        baku.setName("Baku");

        City sumqayit = new City();
        baku.setName("Sumqayit");

        Product bmw = new Product();
        bmw.setDescription("BMW X6 M50i Night Carbon Packet\n" +
                "2023-Ci İldə Xüsusi Sifariş Olunub Rəsmi Dillerə!\n" +
                "Ⓜ\uFE0Fsport packet\n" +
                "\u2028✅Bez Kraska\n" +
                "BMW IMPROTEX Motorsdan alinib\n" +
                "Azerbaycana sifariwle gelib.\n" +
                "Qarantiya 4 İl ve ya 200.000 km\n" +
                "Night Vision- (Gecə Görüntüsü)\n" +
                "Swarovski Sürətlər Qutusu\n" +
                "360* 3D kamera\n" +
                "Carbon Salon\n" +
                "Arxa Təkər Dönən\n" +
                "Rəngi - Nardo Gray\n" +
                "Ən Full Komplektasiya\n" +
                "\u20282 açari var\n" +
                "Avtomobilin tekerleri yenidi - “Continental” \u2028\n" +
                "Xüsusi Sifariş ilə-“Bower/Wilkins” audio akustik sistem \u2028\n" +
                "Tavanda Audio Akustik Sistem\n" +
                "Koja-BMW individual\n" +
                "\u2028Start/stop\n" +
                "\u2028Tv-funksiya \u2028\n" +
                "Rulun gizdiricisi \u2028\n" +
                "“Head Up” displey\n" +
                "\u2028M- Sport tormozlar \u2028\n" +
                "Qapilarda pilesos ve el izi ile acilib baglanma funksiyasi\n" +
                "\u2028\u2028Ponorama lyuk-(SKY LOUNGE) iwiglanma \u2028\n" +
                "Yan perdeler \u2028\n" +
                "Oturacaqlarin Qızdiricisi ve soyudulmasi\n" +
                "\u2028Ön oturacaqlar elektrik idare olunmasi \u2028Memory Packet sistemi(oturacaqlarda)\n" +
                "\u2028Uzaq(dalni)iwiglarin avtomatik yanmasi ve qabagda maşin geldikdə sönmesi\n" +
                "\u2028Driving Assistant(qabaqda toqquşma haqda xəbərdarliq)\n" +
                "\u2028Avto Parkovka sistemi -Park Assistant(360*derece kamera) \u2028\n" +
                "Ambient Light-iwiglandirma\n" +
                "\u2028BMW Laser Light \u2028\n" +
                "\u2028Apple Carplay sistemi\n" +
                "Dam - “Alcantara”ortuyu ve bir cox funksiyalar movcuddur!\n" +
                "Arxa Oturacaqların İsidilməsi");

        bmw.setNumber("9114889");
        bmw.setDate("Yeniləndi: 25.02.2025");
        bmw.setViewCount(8864);
        bmw.setCity(baku);
        bmw.setPhotos(new String[] {"https://turbo.azstatic.com/uploads/full/2025%2F01%2F15%2F12%2F31%2F17%2Fd454690b-35e9-4e8a-b297-3e6bff0ed2e9%2F67900_VsfyEqu9G0cxtdUTwCN1tQ.jpg"});
        bmw.setPrice(97500d);
        bmw.setCurrency("AZN");
        bmw.setBrand("BMW");
        bmw.setUsername("Avtosalon \"500 Cars\"");
        bmw.setUserPhoneNumber("+994");
        bmw.setUserAddress("Bakı ş., Xətai r., Babək pr. 22/22");
        bmw.setPremium(true);
        Category sportCar = new Category();
        sportCar.setName("Neqliyyat");
        sportCar.setSubCategory("Avtomobil");
        bmw.setCategory(sportCar);
        bmw.setProductType("Mashin");


        Product sony = new Product();
        sony.setDescription("Salam, çooox ideal, yeni kimi vəziyyətdədir. Mən bu işin uzmanı deyilem, yeni il səfərimdə Macarıstandan almışdım. 1 ile yaxındır ki, mendedir. Həvəskar olaraq alıb istifadə etmişəm. Nə lensində, nə özündə bir cızıq belə yoxdur. 2 batareyası, 128 gb sürətli kartı, adapter-i, qutusu, kəməri, kitabçası bir sözlə hər şeyi üzərində veriləcək. 2 komlekt lens və frame qoruyucusu var. Qiymətdə ağlabatan endirim olar, ilk öncə yenisinin və işlənmişinin burdakı qiymətlərinə baxın, sonra qiymət təklifini edin z.o. Nəzərə alın ki, bu ailə üçün, həvəskarı olduğum üçün alınıb. Tam yeni kimidir");
        sony.setNumber("36797503");
        sony.setDate("Bugün, 01:53");
        sony.setViewCount(7674);
        sony.setCity(baku);
        sony.setPhotos(new String[] {"https://turbo.azstatic.com/uploads/full/2025%2F01%2F15%2F12%2F31%2F17%2Fd454690b-35e9-4e8a-b297-3e6bff0ed2e9%2F67900_VsfyEqu9G0cxtdUTwCN1tQ.jpg"});
        sony.setPrice(1599d);
        sony.setCurrency("AZN");
        sony.setBrand("Sony");
        sony.setUsername("Mark House");
        sony.setUserPhoneNumber("+994");
        sony.setPremium(true);
        Category elektronikaFoto = new Category();
        elektronikaFoto.setName("Elektronika");
        elektronikaFoto.setSubCategory("Fototexnika");
        sony.setCategory(elektronikaFoto);
        sony.setProductType("foto aparat");


        Product canon = new Product();
        canon.setDescription("Salam, çooox ideal, yeni kimi vəziyyətdədir. Mən bu işin uzmanı deyilem, yeni il səfərimdə Macarıstandan almışdım. 1 ile yaxındır ki, mendedir. Həvəskar olaraq alıb istifadə etmişəm. Nə lensində, nə özündə bir cızıq belə yoxdur. 2 batareyası, 128 gb sürətli kartı, adapter-i, qutusu, kəməri, kitabçası bir sözlə hər şeyi üzərində veriləcək. 2 komlekt lens və frame qoruyucusu var. Qiymətdə ağlabatan endirim olar, ilk öncə yenisinin və işlənmişinin burdakı qiymətlərinə baxın, sonra qiymət təklifini edin z.o. Nəzərə alın ki, bu ailə üçün, həvəskarı olduğum üçün alınıb. Tam yeni kimidir");
        canon.setNumber("36797503");
        canon.setDate("Bugün, 01:53");
        canon.setViewCount(202);
        canon.setCity(baku);
        canon.setPhotos(new String[] {"https://turbo.azstatic.com/uploads/full/2025%2F01%2F15%2F12%2F31%2F17%2Fd454690b-35e9-4e8a-b297-3e6bff0ed2e9%2F67900_VsfyEqu9G0cxtdUTwCN1tQ.jpg"});
        canon.setPrice(1699d);
        canon.setCurrency("AZN");
        canon.setBrand("Canon");
        canon.setUsername("Mark House");
        canon.setUserPhoneNumber("+994");
        canon.setPremium(true);
        canon.setCategory(elektronikaFoto);
        canon.setProductType("Linza");
    }
}
