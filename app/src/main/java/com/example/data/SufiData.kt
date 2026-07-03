package com.example.data

/**
 * Data model for a Sufi spiritual topic.
 */
data class MaterialItem(
    val id: String,
    val title: String,
    val category: String, // e.g. "Nama Allah", "Nafas", "Huruf Hijaiyah", "Himpunan Bismillah", "Angka Rahasia"
    val description: String,
    val iconType: IconType,
    val syariat: String,
    val tarekat: String,
    val hakikat: String,
    val makrifat: String,
    val relatedDhikrName: String? = null,
    val dhikrArabic: String? = null,
    val dhikrLatin: String? = null,
    val dhikrTranslation: String? = null,
    val dhikrInstruction: String? = null,
    val audioDuration: String = "03:45"
)

enum class IconType {
    ALLAH_CALLIGRAPHY,
    ALIF_CHAR,
    BREATH_LUNGS,
    NAVEL_CENTER,
    BISMILLAH_POINT,
    MUQOTTAAH_CODE,
    NUMBER_FOUR,
    NUMBER_SEVEN
}

/**
 * Spiritual dictionary term model for Kamus Rahasia.
 */
data class DictionaryTerm(
    val term: String,
    val origin: String, // Arabic translation or spiritual source
    val definition: String,
    val briefEx: String,
    val sourceBook: String,
    val category: String = "Tasawuf"
)

object SufiData {
    val categories = listOf("Semua", "Nama Allah", "Huruf Hijaiyah", "Nafas", "Rahasia Angka")

    val materials = listOf(
        MaterialItem(
            id = "nama_allah",
            title = "Rahasia Nama Allah",
            category = "Nama Allah",
            description = "Menyelami makna Ismu Dzat dan rahasia nama Allahu melalui pengupasan huruf.",
            iconType = IconType.ALLAH_CALLIGRAPHY,
            syariat = """
                Dalam pandangan Syariat, "Allah" adalah Ism Dzat (Nama bagi Dzat) yang Maha Agung, nama khusus bagi Sang Pencipta alam semesta. 
                
                Keunikan nama ini adalah tidak memiliki bentuk jamak dan tidak memiliki gender. Ia merangkum seluruh 99 Asmaul Husna. Ketika engkau menyebut "Ar-Rahman", engkau hanya memanggil Sifat Kasih-Nya. Namun jika engkau menyebut "Allah", engkau memanggil Dzat-Nya beserta seluruh Sifat, Af'al, dan Asma-Nya.
                
                Hukum: Wajib bagi setiap mukallaf untuk meyakini bahwa nama ini adalah milik Zat yang Wajibul Wujud (Wajib adanya).
            """.trimIndent(),
            tarekat = """
                Dalam jalan Tarekat, nama "Allah" digunakan sebagai dhomir zikir untuk membersihkan karat-karat di dalam hati (Qalb).
                
                Para Mursyid mengajarkan dzikir "Allah... Allah..." dengan menghujamkan nama tersebut ke dalam jantung (Lathifatul Qolbi) secara konstan.
                
                Berdasarkan Kitab Manba’u Ushuli Hikmah, huruf-huruf dalam lafadz Allah memiliki resonansi getaran batin yang mampu menghancurkan belenggu nafsu:
                • Huruf Alif menarik energi dari Arasy ke dalam diri.
                • Huruf Lam menyebarkan cahaya ketuhanan ke seluruh ruh.
                • Huruf Ha mengunci cahaya tersebut di dalam batin.
            """.trimIndent(),
            hakikat = """
                Di lapis Hakikat, kita mempelajari keajaiban lafadz Allah yang dijelaskan dalam Kitab Asrarul Arifin (Hamzah Fansuri) dan Kitab Hakikat Insan. Nama Allah adalah satu-satunya nama yang jika dipotong hurufnya, maknanya tetap kembali kepada-Nya (Tajrid):
                
                • ALLAH: Jika dibuang huruf Alif-nya, menjadi LILLAH, artinya "Bagi Allah" (Segala sesuatu milik-Nya).
                • LILLAH: Jika dibuang huruf Lam awal-nya, menjadi LAHU, artinya "Untuk-Nya" (Segala tujuan hanya kepada-Nya).
                • LAHU: Jika dibuang huruf Lam akhir-nya, menjadi HU, artinya "DIA" (Dzat yang Maha Gaib).
                
                Rahasia HU: Huruf HA dengan harakat dhommah (Hu) adalah inti dari segala nafas. Setiap hembusan nafas manusia sejatinya berbunyi "Hu" (saat masuk) dan "Ah" atau "Hu" (saat keluar) tanpa kita sadari.
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, sebagaimana diajarkan oleh Datu Abulung dalam Kitab Ainul Yaqin dan Syekh Siti Jenar, nama Allah dipahami melalui penyatuan Alif dan Ha:
                
                • Alif: Melambangkan Martabat Ahadiyyah (Zat yang Mutlak). Alif berdiri tegak, tidak butuh sandaran pada huruf lain, melambangkan Allah yang berdiri sendiri (Qiyamuhu Binafsihi).
                • Ha: Melambangkan Martabat Huwiyyah (Kegaiban yang Mutlak).
                
                Insan Kamil adalah "Alif"-nya Tuhan. Tuhan itu Ghaib, tidak berwarna, tidak berwujud. Maka Dia menciptakan Insan Kamil sebagai "Cermin" agar Dia bisa melihat Sifat-Sifat-Nya di sana. Ketika seorang hamba mencapai maqam ini, ia menyadari bahwa "Alif" yang ada pada dirinya (Ruh-nya) adalah pancaran langsung dari Zat Allah. "Barangsiapa mengenal dirinya, maka ia mengenal Tuhannya."
            """.trimIndent(),
            relatedDhikrName = "Dzikir Sultanul Qalb",
            dhikrArabic = "اَللهُ - هُوَ",
            dhikrLatin = "ALLAH - HU",
            dhikrTranslation = "Allah (Tarik) - Dia (Hembus)",
            dhikrInstruction = "Duduklah dengan tenang, pejamkan mata. Bayangkan huruf ALLAH tertulis dengan cahaya emas di jantungmu. Saat menghirup nafas, ucapkan dalam batin: 'ALLAH' (tarik ke arah jantung). Saat mengeluarkan nafas, ucapkan dalam batin: 'HU' (lepaskan segala keakuan diri). Lakukan dengan penuh mahabbah (cinta).",
            audioDuration = "05:12"
        ),
        MaterialItem(
            id = "rahasia_alif",
            title = "Rahasia Huruf Alif",
            category = "Huruf Hijaiyah",
            description = "Menyelami Alif sebagai Ibu dari segala huruf, cermin bagi Ruh dan tegaknya Shalat Daim.",
            iconType = IconType.ALIF_CHAR,
            syariat = """
                Dalam Lapis Syariat, Alif dipahami sebagai Al-Qiyam (Tegak Lurusnya Jasad). Secara lahiriah, huruf Alif adalah garis lurus yang tegak ke atas.
                
                Hakikat Bentuk: Di antara seluruh makhluk hidup, hanya manusia yang diciptakan Allah dengan postur tubuh yang tegak lurus (Ahsanu Taqwim). Hewan merunduk ke bumi, tumbuhan terpaku, namun manusia berdiri tegak seperti huruf Alif.
                
                Ketegakan ini melambangkan tugas manusia sebagai Khalifah (wakil Tuhan) di bumi. Alif tidak condong ke kiri (duniawi semata) dan tidak condong ke kanan (ukhrawi semata), melainkan tegak lurus menuju Allah.
                "Sungguh, Kami telah menciptakan manusia dalam bentuk yang sebaik-baiknya." (QS. At-Tin: 4).
            """.trimIndent(),
            tarekat = """
                Dalam Lapis Tarekat, Alif melambangkan Alif al-Istiqlal (Kemandirian Ruhani) dan keteguhan hati.
                
                Sifat Alif: Huruf Alif adalah satu-satunya huruf yang tidak bisa disambung oleh huruf sesudahnya, namun ia bisa menyambung huruf sebelumnya.
                
                Makna bagi Pejalan: Insan Kamil adalah ia yang hatinya hanya "menyambung" kepada Allah (sebelumnya) dan tidak "tergantung" pada makhluk (sesudahnya). Ia berdiri dengan Istiqlal (mandiri) karena ia merasa cukup dengan Allah (Hasbiyallah). 
                
                Dalam tarekat, Alif disebut juga Alif Mutakallimun Wahid (Alif yang melambangkan "Aku" yang Tunggal).
            """.trimIndent(),
            hakikat = """
                Di Lapis Hakikat, merujuk pada Kitab Martabat Tujuh dan Asrarul Arifin, Alif adalah simbol pertama dari Tajalli (Penampakan) Allah sebagai Nur Muhammad.
                
                Asal Segala Huruf: Jika engkau perhatikan, semua huruf (Ba, Ta, Jim, dll) sejatinya adalah "tekukan" dari Alif. Huruf Ba adalah Alif yang dilipat mendatar. Huruf Dal adalah Alif yang dilipat tengahnya.
                
                Begitu pula alam semesta. Gunung, laut, malaikat, dan langit hanyalah "tekukan-tekukan" atau cabang dari Nur Muhammad (Alif). Insan Kamil adalah manusia yang berhasil mengembalikan seluruh "tekukan" dirinya menjadi lurus kembali menjadi Alif (kembali ke fitrah asal).
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, Alif adalah Alif Mutakallimun Wahid (Rahasia Zat).
                Alif di sini adalah "Alat" bagi Allah untuk memperkenalkan diri-Nya. Tanpa Alif, nama Allah tidak bisa dibaca. 
                
                Dalam keadaan Shalat Daim, Alif batinmu senantiasa tegak menghadap Allah. Shalat Daim bukanlah ruku' dan sujud 24 jam lahiriah, melainkan berdirinya Alif Hayat (Ruh) di dalam batinmu yang senantiasa sujud kepada Zat yang Maha Suci meskipun jasadmu sedang bekerja di pasar atau di kantor.
                
                "Janganlah engkau meninggalkan shalat syariat dengan alasan sudah shalat daim. Shalat Daim adalah 'Isi', dan Shalat Syariat adalah 'Wadah'. Tanpa wadah, isi akan tumpah. Tanpa isi, wadah akan kosong hampa."
            """.trimIndent(),
            relatedDhikrName = "Dzikir Alif Tunggal",
            dhikrArabic = "اَلِفْ - لَا اِلٰهَ اِلَّا اَنَا",
            dhikrLatin = "ALIF - LA ILAHA ILLA ANA",
            dhikrTranslation = "Alif - Tiada Tuhan Selain Aku",
            dhikrInstruction = "Duduk tegak lurus, bayangkan tulang punggungmu adalah huruf Alif yang menyambung dari bumi hingga ke Arasy. Bayangkan di dalam jantungmu tertulis huruf Alif yang bersinar terang benderang. Sambil menarik nafas dalam-dalam, ucapkan dalam batin: 'Alif... La ilaha illa Ana...' (Rasakan ketegakan Zat Allah dalam dirimu).",
            audioDuration = "04:30"
        ),
        MaterialItem(
            id = "rahasia_nafas",
            title = "Rahasia Nafas (Empat Tingkatan)",
            category = "Nafas",
            description = "Mengenal empat tali nyawa (Nafas, Anfas, Tanfas, Nupus) sebagai gerbang kehidupan dan kematian.",
            iconType = IconType.BREATH_LUNGS,
            syariat = """
                Nafas bukan sekadar pertukaran udara mekanis, melainkan "Gerbang Kehidupan" yang menghubungkan jasad dengan ruh. 
                
                Dalam Lapis Syariat, NAFAS adalah angin lahiriah yang keluar masuk melalui hidung dan mulut. Ia adalah syariatnya tubuh yang menggerakkan paru-paru dan menjaga jasad kasar agar tetap hidup di Alam Syahadah (materi).
                
                Jika nafas ini berhenti, jasad akan mati secara medis dan hubungan dengan alam nyata terputus. Kaum Syariat diperintahkan menjaga nafasnya agar selalu diiringi zikir lisan (La ilaha illallah) agar tidak ada satu helaan pun yang sia-sia.
            """.trimIndent(),
            tarekat = """
                Dalam Lapis Tarekat, kita mengenal ANFAS, yaitu nafas batin atau sirkulasi halus yang berdiam di dalam dada (Qalb) dan menghubungkan pernapasan fisik dengan detak jantung. Ia tidak berembus lewat hidung, melainkan berdenyut bersama detak jantung.
                
                Anfas adalah tempat bersemayamnya niat. Jika Anfas seseorang dipenuhi mengingat dunia, maka batinnya "mati" meski jasadnya bernafas. Para pejalan tarekat mendawamkan zikir "Allah... Allah..." di dalam Anfas-nya untuk menyucikan hati dari bisikan selain Allah.
            """.trimIndent(),
            hakikat = """
                Dalam Lapis Hakikat, kita mengenal TANFAS, yaitu kekuatan energi hidup yang meresap di dalam pori-pori kulit, urat syaraf, dan menyelimuti seluruh jasad manusia. Tanfas adalah "Nafasnya Ruh" yang menghidupkan rasa pada kulit dan kekuatan pada tulang.
                
                Dalam tradisi Nusantara, Tanfas dipandang sebagai benteng batin spiritual (Kaago-ago). Jika Tanfas seseorang telah hidup dengan zikir, ia diselimuti cahaya perlindungan ilahi. Zikir di tingkat Tanfas berbunyi "HU... HU..." (Dia) yang mengisi setiap ruang kosong di dalam sel tubuh.
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, kita mencapai NUFUS, yaitu inti rahasia nafas (Sirr) yang berdiam di kedalaman batin yang paling dalam. Nufus tidak keluar, tidak masuk, tidak diam, dan tidak bergerak. Ia adalah murni pancaran Nur Muhammad yang menyatu langsung dengan Zat Allah.
                
                Nufus adalah "Titik Manikam" yang kekal (Baqa'). Saat jasad hancur, Anfas berhenti, dan Tanfas lenyap, Nufus tetap ada. Orang yang mengenal Nufus-nya akan mengalami "Mati sebelum Mati" (Mutu qabla an tamutu). Ia tidak merasa dirinya yang bernafas, melainkan menyadari bahwa "Dia-lah yang sedang bernafas di dalam diriku."
                
                Zikir Nufus adalah zikir tanpa suara dan huruf, yaitu Syuhud (penyaksian batin yang tenggelam dalam keagungan Zat).
            """.trimIndent(),
            relatedDhikrName = "Penyelarasan Empat Nafas",
            dhikrArabic = "هُو - مَنْ - اَنَا",
            dhikrLatin = "HU - MAN - ANA",
            dhikrTranslation = "Dia - Siapa - Aku",
            dhikrInstruction = "Tarik nafas dengan zikir batin 'HU' (Zat Allah). Tahan sejenak dengan zikir 'MAN' (Siapakah Aku yang bernafas ini?). Hembuskan dengan zikir 'ANA' (Aku adalah bayangan-Mu). Rasakan penyatuan empat nafas: Nafas di hidung, Anfas di dada, Tanfas di kulit, dan Nufus di batin terdalam.",
            audioDuration = "03:45"
        ),
        MaterialItem(
            id = "angka_rahasia",
            title = "Rahasia Serba Empat & Tujuh",
            category = "Rahasia Angka",
            description = "Mengupas manifestasi kesempurnaan tajalli Tuhan di alam semesta dan tubuh manusia.",
            iconType = IconType.NUMBER_FOUR,
            syariat = """
                Angka "Empat" (4) adalah pasak stabilitas, sedangkan angka "Tujuh" (7) adalah kesempurnaan perputaran tajalli Tuhan.
                
                Dalam Lapis Syariat:
                • Serba Empat: Batas kestabilan. Allah menciptakan dunia dengan 4 unsur utama (Tanah, Air, Api, Angin), dijaga oleh 4 Malaikat Muqarrabun (Jibril, Mikail, Israfil, Izrail), 4 Kitab Utama (Zabur, Taurat, Injil, Al-Qur'an), 4 Khulafaur Rasyidin, 4 Pilar Ka'bah, dan 4 Madzhab Fikih.
                • Serba Tujuh: Lambang kelengkapan ibadah. Penciptaan 7 lapis langit dan 7 lapis bumi, 7 hari dalam seminggu, Surah Al-Fatihah terdiri dari 7 ayat (Sab'ul Matsani), 7 kali Tawaf dan Sa'i saat Haji, dan sujud dilakukan dengan 7 anggota badan (Dahi, 2 tangan, 2 lutut, 2 ujung kaki).
            """.trimIndent(),
            tarekat = """
                Dalam Lapis Tarekat, angka 4 dan 7 mewakili tahapan pembersihan nafsu (Riyadhah):
                
                • Empat Tingkat Nafsu Dasar:
                  1. Ammarah (menolak kebaikan - unsur Api).
                  2. Lawwamah (mulai menyesali dosa - unsur Angin).
                  3. Mulhimah (menerima ilham kebaikan - unsur Air).
                  4. Muthmainnah (tenang dalam dzikrullah - unsur Tanah).
                • Tujuh Tangga Nafsu (Nafsu as-Sab'ah): 
                  Salik harus mendaki 7 tangga nafsu untuk mencapai kedekatan (Qurbah): Ammarah, Lawwamah, Mulhimah, Muthmainnah, Radhiyah (ridha pada Allah), Mardhiyah (diridhai Allah), dan Kamilah (nafsu sempurna para nabi/wali).
                  
                Terdapat pula 4 jenis kematian batin: Mautul Abyad (Mati Putih - menahan lapar), Mautul Aswad (Mati Hitam - bersabar atas hinaan), Mautul Ahmar (Mati Merah - melawan nafsu amarah), dan Mautul Akhdar (Mati Hijau - hidup dalam kesederhanaan).
            """.trimIndent(),
            hakikat = """
                Di Lapis Hakikat, angka 4 dan 7 memetakan anatomi penciptaan:
                
                • Empat Unsur dalam Tubuh:
                  1. Tanah: Kulit, daging, tulang, bulu.
                  2. Air: Darah, lemak, keringat, air liur.
                  3. Angin: Nafas, Tanfas, Anfas, Nupus.
                  4. Api: Penglihatan, pendengaran, penciuman, perasa (suhu tubuh).
                • Empat Huruf Utama: Nama ALLAH (Alif, Lam, Lam, Ha) melambangkan 4 Martabat. Nama MUHAMMAD (Mim, Ha, Mim, Dal) melambangkan 4 bagian tubuh (Mim awal = Kepala, Ha = Dada, Mim tsani = Perut, Dal = Kaki).
                • Tujuh Sifat Ma'ani: Penggerak alam semesta, yaitu Hayat (Hidup), Ilmu (Tahu), Qudrat (Kuasa), Iradat (Kehendak), Sama' (Mendengar), Bashar (Melihat), dan Kalam (Berkata).
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, rahasia ini menjadi cermin kesatuan Mikrokosmos dan Makrokosmos:
                
                • Empat Penjuru Batin: Jika alam memiliki 4 mata angin, manusia memiliki 4 penjuru batin: Shadr (Dada), Qalb (Hati), Fuad (Jantung), dan Lubb (Inti Rahasia).
                • Martabat Tujuh (Hierarki Tajalli): Alam semesta tercipta dari 7 tahapan penampakan diri Tuhan: Ahadiyyah, Wahdah, Wahdiyyah, Alam Arwah, Alam Mitsal, Alam Ajsam, dan Alam Insan.
                • Tujuh Lapis Ruh & Lubang Kepala: Manusia memiliki 7 pintu indera di kepala (2 mata, 2 telinga, 2 lubang hidung, 1 mulut). Jika dijaga dari maksiat, maka 7 pintu surga terbuka baginya.
                
                "Tujuh petala langit di atasmu, tujuh petala bumi di bawahmu. Namun tahukah engkau wahai insan? Tujuh martabat itu terhimpun dalam satu titik di dalam hatimu. Engkau adalah kitab yang nyata, namun engkau sendiri yang enggan membacanya."
            """.trimIndent(),
            relatedDhikrName = "Penyelarasan Getaran 786",
            dhikrArabic = "لَا اِلٰهَ اِلَّا اللهُ مُحَمَّدٌ رَّسُوْلُ اللهِ",
            dhikrLatin = "LA ILAHA ILLALLAH MUHAMMADUR RASULULLAH",
            dhikrTranslation = "Tiada Tuhan selain Allah, Muhammad Utusan Allah",
            dhikrInstruction = "Penyelarasan getaran angka 4 (Anasir) dan angka 7 (Nafsu) dilakukan dengan mengistiqomahkan dzikir tauhid. Sadarilah jasadmu punya 4 unsur, hatimu punya 4 nafsu, batinmu punya 4 nafas, dan nama Tuhanmu punya 4 huruf. Jika yang empat ini telah selaras (Istiqomah) melintasi 7 martabat batin, maka engkau akan sampai pada Yang Satu (Ahad).",
            audioDuration = "04:15"
        ),
        MaterialItem(
            id = "rahasia_bismillah",
            title = "Rahasia Bismillah & Titik Ba",
            category = "Himpunan Bismillah",
            description = "Membuka rahasia 19 huruf Basmalah, hilangnya huruf Alif, dan pusat energi kosmos pada Titik di bawah Ba.",
            iconType = IconType.BISMILLAH_POINT,
            syariat = """
                Secara lahiriah, Bismillahir Rahmanir Rahim adalah "Stempel Izin" dan kunci pembuka berkah harian sebelum memulai aktivitas.
                
                Bismillah terdiri dari 19 Huruf. Berdasarkan Tafsir Al-Qurtubi, Neraka Saqar dijaga oleh 19 Malaikat Zabaniyah. Barangsiapa membaca Bismillah dengan yakin, Allah menjadikan setiap hurufnya sebagai perisai dari Malaikat Penjaga Neraka.
                
                Rahasia Waktu: Siang dan malam ada 24 jam. 5 jam digunakan untuk Shalat fardhu. Sisa 19 jam adalah waktu manusia beraktivitas. Maka, 19 huruf Bismillah adalah penebus dosa untuk 19 jam kelalaian manusia dalam sehari semalam.
            """.trimIndent(),
            tarekat = """
                Dalam jalan Tarekat, fokus utama ada pada huruf pertama: BA. Huruf Ba ini adalah huruf Isti'anah (memohon pertolongan) atau Mushahabah (kebersamaan).
                
                Ahli Tarekat tidak sekadar mengucap di lisan. Saat mereka mengangkat gelas, hati mereka berkata: "Aku tidak mengangkat gelas ini dengan kekuatanku, tapi aku mengangkatnya BI-LLAH (dengan daya Allah)." Bismillah melenyapkan sifat Ujub (bangga diri).
                
                Rahasia Alif yang Hilang: Perhatikan tulisan Arabnya, asal katanya adalah BI + ISMI + ALLAH. Seharusnya ditulis BI-ISMI-LLAH (بِاسْمِ الله). Namun, dalam Bismillah, huruf ALIF pada kata Ism dibuang. Alif adalah simbol "Keakuan" atau "Ego" sang hamba. Ketika hamba (Ba) ingin tersambung dengan Allah (Tuhan), maka Alif (Ego) harus DIBUANG.
            """.trimIndent(),
            hakikat = """
                Di lapis Hakikat, kita membedah tiga Nama Agung (Tiga Pilar Penyangga Semesta):
                1. ALLAH: Nama bagi Dzat yang meliputi segalanya.
                2. AR-RAHMAN: Sifat Jalal (Keagungan) yang memberi wujud pada alam semesta dari tiada menjadi ada (Lautan Penciptaan).
                3. AR-RAHIM: Sifat Jamal (Keindahan) yang menarik kembali makhluk menuju Tuhannya melalui hidayah iman dan cinta di dalam hati (Lautan Kembali).
                
                "Bismillah itu adalah diri Allah, Ar-Rahman itu sifat-Nya, Ar-Rahim itu af'al-Nya."
                
                Empat Sungai Surga: Bismillah memancarkan 4 macam air kehidupan:
                • Sungai Air Jernih (Sifat Hayat) memancar dari huruf MIM pada Bismi (membersihkan Air Wadi/Tanah).
                • Sungai Susu (Sifat Ilmu) memancar dari huruf HA pada Allah (membersihkan Air Mazi/Angin).
                • Sungai Khamr (Sifat Iradat) memancar dari huruf MIM pada Ar-Rahman (membersihkan Air Mani/Api).
                • Sungai Madu (Sifat Qudrat) memancar dari huruf MIM pada Ar-Rahim (membersihkan Air Manikam/Air/Nur).
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, seluruh rahasia diringkas pada satu sumber: Titik di bawah Huruf BA.
                
                Sayyidina Ali bin Abi Thalib r.a. berkata: "Seluruh rahasia Bismillah ada pada Huruf Ba, dan rahasia Huruf Ba ada pada Titik di bawahnya. Dan aku adalah Titik di bawah Ba itu."
                
                Makna Titik (Nuqtah):
                Titik adalah Ahadiyyah (KeEsaan Mutlak). Sebelum ada huruf Alif, Lam, atau Mim, yang ada hanyalah satu Titik Cahaya dalam kegaiban Zat Allah. Ketika titik itu bergerak "menampakkan diri" (Tajalli), ia menjadi garis (Alif). Semua huruf adalah modifikasi Alif. Maka, semua huruf pada hakikatnya berasal dari satu Titik.
                
                Titik di bawah Ba berada di bawah garis, melambangkan Ubudiyah (kehambaan) yang mutlak. Setinggi apapun ilmumu (Huruf Ba yang melengkung indah), intinya adalah sujud (Titik di bawah). Saat membaca Bismillah, Ahli Makrifat mengalami Fana (lebur), hanya melihat Sang Pemilik Nama.
            """.trimIndent(),
            relatedDhikrName = "Dzikir Basmalah Kurung",
            dhikrArabic = "بِسْمِ اللهِ الرَّحْمٰنِ الرَّحِيْمِ",
            dhikrLatin = "BISMILLAHIR RAHMANIR RAHIM",
            dhikrTranslation = "Dengan Menyebut Nama Allah Yang Maha Pengasih Lagi Maha Penyayang",
            dhikrInstruction = "Dapatkan keberkahan dengan membaca Basmalah 19x (atau 786x untuk wirid khusus). Setiap sampai pada kata 'MIM' (di Bismi, Rahman, Rahim) dan 'HA' (di Allah), bayangkan cahaya ilahi mengalir masuk ke dalam jantungmu menghapus kesedihan, dosa, dan kegelapan.",
            audioDuration = "03:15"
        ),
        MaterialItem(
            id = "huruf_muqottaah",
            title = "Rahasia Huruf Muqatta'ah",
            category = "Huruf Hijaiyah",
            description = "Menguak kode sandi ilahiah dan navigasi batin melalui huruf-huruf terputus awal surah.",
            iconType = IconType.MUQOTTAAH_CODE,
            syariat = """
                Huruf Muqatta'ah (seperti Alif-Lam-Mim, Ya-Sin, Kaf-Ha-Ya-'Ain-Shad) secara esensi adalah ayat-ayat Mutasyabihat di awal 29 surah Al-Qur'an.
                
                Dalam Lapis Syariat, huruf-huruf ini dibahas dalam konteks Tajwid dan Adab membaca. Ia wajib dibaca dengan hukum Mad Lazim Harfi (dipanjangkan 6 harakat). 
                
                Secara syariat, fungsinya adalah sebagai mukjizat yang menantang kesombongan sastrawan Arab; membuktikan bahwa meskipun Al-Qur'an tersusun dari huruf-huruf hijaiyah yang biasa mereka gunakan, mereka tidak akan pernah mampu membuat satu surah pun yang menandingi keindahan maknanya. Mayoritas ulama bersikap iman dan berkata "Allahu a'lamu bimuradihi" (Allah yang lebih tahu maksudnya).
            """.trimIndent(),
            tarekat = """
                Dalam Lapis Tarekat, Huruf Muqatta'ah digunakan sebagai sarana Tazkiyatun Nafs (pembersihan jiwa) dan Hizb (benteng gaib). Huruf-huruf ini dipandang sebagai "Kunci" getaran energi murni Al-Qur'an.
                
                Ketika seorang Salik melafalkan 'Kaf-Ha-Ya-Ain-Shad' dengan hati yang khusyuk, getaran suara huruf-huruf tersebut akan menyelaraskan frekuensi ruhani manusia dengan frekuensi Alam Malakut, membersihkan karat-karat kelalaian di dalam dada. Setiap huruf juga dihubungkan dengan unsur alam (Api, Tanah, Angin, Air) untuk meredam ketidakseimbangan energi batin.
            """.trimIndent(),
            hakikat = """
                Di Lapis Hakikat, huruf-huruf ini adalah kode metafisika yang melambangkan asma, sifat, dan proses penciptaan.
                Sebagai contoh, ALIF-LAM-MIM (الم):
                • Alif (ا) melambangkan Allah (Zat yang Maha Mutlak/Ahadiyyah).
                • Lam (ل) melambangkan Malaikat Jibril (Sifat perantara/transmisi wahyu).
                • Mim (م) melambangkan Muhammad (Insan Kamil/wujud nyata ciptaan sempurna).
                
                Makna Hakikatnya: Ilmu (Zat) Allah diturunkan melalui perantara Jibril ke dalam dada Muhammad. 
                ALM adalah peta perjalanan turunnya ruh dari Tuhan ke dunia nyata. Menghayati ALM berarti menyadari bahwa meskipun kita berbentuk fisik/materi (Mim), kita terhubung melalui Ruh (Lam) kepada Sang Pencipta (Alif).
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, kombinasi Huruf Muqatta'ah berfungsi sebagai Sistem Navigasi Ruhani (Roadmap) menuju Allah:
                
                1. Sadari asal-usulmu: ALIF-LAM-MIM (Kesadaran Zat).
                2. Bersihkan hatimu: THO-HA (Penyucian ego/melepas alas kaki duniawi).
                3. Hidupkan jantungmu: YA-SIN (Jantung kemanusiaan/pemegang amanah).
                4. Kokohkan sandaranmu: KAF-HA-YA-AIN-SHAD (Kemandirian spiritual/pasrah total).
                5. Cintai Tuhanmu: HA-MIM 'AIN-SYIN-QOF (Puncak cinta ilahi/pertemuan batin).
                
                Membaca Huruf Muqatta'ah di tingkat Makrifat adalah proses "Mati Sebelum Mati". Sang Sufi menyadari bahwa dirinya yang lahiriah ini fana (seperti huruf-huruf terputus yang tidak bermakna sendiri), dan hanya mendapatkan makna sejati ketika dihidupkan kembali oleh Zat Allah. "Manusia adalah rahasia-Ku, dan Aku adalah rahasia manusia."
            """.trimIndent(),
            relatedDhikrName = "Dzikir KHY'AS",
            dhikrArabic = "كـهـيـعـص - حـم - عـسـق",
            dhikrLatin = "KAF-HA-YA-'AIN-SHAD - HA-MIM - 'AIN-SYIN-QOF",
            dhikrTranslation = "Perlindungan (KHY'AS) & Keintiman Cinta Ilahi (HM 'ASQ)",
            dhikrInstruction = "Bacalah kombinasi KHY'AS 11x saat menghadapi kesulitan besar atau saat memerlukan perlindungan batin yang kuat. Bayangkan huruf-huruf tersebut melingkupi dirimu membentuk perisai/benteng cahaya keemasan dari enam penjuru mata angin.",
            audioDuration = "04:50"
        ),
        MaterialItem(
            id = "rahasia_pusar",
            title = "Rahasia Pusar (As-Surrah)",
            category = "Nafas",
            description = "Menyingkap pusar sebagai titik gravitasi spiritual, cermin rahimiyah, dan segel pembekuan jasad.",
            iconType = IconType.NAVEL_CENTER,
            syariat = """
                Pusar (As-Surrah) dalam kacamata Syariat memiliki kedudukan hukum penting terkait batasan aurat dan thaharah (bersuci).
                
                Batas aurat laki-laki dalam Islam adalah antara pusar dan lutut, menempatkan pusar sebagai batas kemuliaan fisik yang wajib ditutup dan dijaga kesuciannya. Secara lahiriah, syariat memerintahkan menjaga kebersihan pusar karena ia adalah tempat lekukan tubuh yang rawan kotoran.
                
                Dalam mandi wajib, setiap lekukan termasuk pusar harus terbasuh air secara merata (Fathul Mu'in), mengisyaratkan bahwa kesucian lahiriah dan batiniah harus dimulai dari pusat gravitasi tubuh kita sendiri.
            """.trimIndent(),
            tarekat = """
                Memasuki Lapis Tarekat, pusar dipandang sebagai lokasi dari salah satu titik halus ruhani yang disebut Latifatun Nafsi (pusat nafsu amarah).
                
                Area di bawah pusar merupakan pusat dari dorongan nafsu amarah dan syahwat perut yang harus ditundukkan melalui riyadhah dan puasa. Para salik diajarkan menarik nafas dzikir dari bawah pusar (titik hara/pusat keseimbangan) naik menuju jantung (Qalb) untuk membakar nafsu tersebut dengan api penyucian zikir.
                
                Dengan mengunci 'pintu' di sekitar pusar melalui puasa dan dzikir nafas, seorang hamba dapat menaikkan frekuensi ruhaninya dari alam bawah (nafsu) menuju alam atas (ruh).
            """.trimIndent(),
            hakikat = """
                Dalam Lapis Hakikat, pusar adalah simbol dari sifat Rahimiyah dan Rububiyah Allah.
                
                Ia adalah bekas tali pusat yang menghubungkan janin dengan ibunya, tempat bayi mendapatkan seluruh nutrisi secara pasif tanpa daya dan upaya sendiri. Ini adalah miniatur dari pemeliharaan Allah yang tanpa henti.
                
                Pusar mewakili titik ALIF yang tersembunyi—segel dari proses penciptaan fisik di mana Nur Muhammad mulai 'membeku' membentuk jasad kasar manusia. Rahasia pusar pada tingkat hakikat adalah pengakuan mutlak akan kefaqiran kita: "Aku tidak ada, yang ada hanyalah daya hidup Allah yang terus mengalir."
            """.trimIndent(),
            makrifat = """
                Pada puncak Makrifat, pusar dipandang sebagai pusat dari Martabat Tujuh dalam proses turunnya (Tanazul) dzat Allah menjadi wujud manusia.
                
                Pusar dalam kearifan Nusantara disebut sebagai 'Pusar Bumi' atau pusat kesadaran jasmani yang harus disatukan dengan kesadaran ruhani. Makrifat pusar adalah kesadaran bahwa seluruh tubuh kita adalah tajalli (penampakan) dari Nur Muhammad itu sendiri. 
                
                Pusar menjadi pengingat abadi bahwa kita pernah hidup tanpa makan melalui mulut, tanpa bernafas melalui hidung, semata-mata bergantung pada rahasia Rahman dan Rahim-Nya. "Barangsiapa mengenal rahasia di titik pusarnya, ia akan tenggelam dalam samudera cahaya ketuhanan yang tak bertepi."
            """.trimIndent(),
            relatedDhikrName = "Dzikir Quthb batin",
            dhikrArabic = "يَا حَيُّ يَا قَيُّوْمُ - هُوْ",
            dhikrLatin = "YA HAYYU YA QAYYUM - HU",
            dhikrTranslation = "Wahai Yang Maha Hidup, Wahai Yang Maha Mandiri - Dia",
            dhikrInstruction = "Letakkan tangan kananmu di pusar saat melakukan meditasi hening di sepertiga malam. Tarik nafas perlahan dari pusar menuju jantung sambil mengucapkan 'HU' di dalam batin, sadarilah limpahan rahmat kehidupan dari Zat Allah yang Maha Hidup.",
            audioDuration = "03:30"
        ),
        MaterialItem(
            id = "rahasia_huruf_lengkap",
            title = "Khazanah Rahasia Huruf",
            category = "Huruf Hijaiyah",
            description = "Kunci perbendaharaan langit dan bumi melalui korelasi makrokosmos, mikrokosmos, getaran batin, dan pandangan kasyaf.",
            iconType = IconType.MUQOTTAAH_CODE,
            syariat = """
                Huruf Hijaiyah adalah 'Gelas Kaca' yang di dalamnya terisi 'Anggur Makrifat'. Bagi para arif billah, huruf adalah struktur dasar (haqaiq) realitas penciptaan.

                1. TAJWIDUL HURUF & ADAB LAHIRIAH
                Engkau wajib mengucapkan huruf sesuai makhraj (tempat keluar) dan sifatnya. Jangan membaca 'Ain seperti Hamzah. Ini adalah adab lahiriah kita kepada Kalamullah.

                2. SINKRONISASI KOSMIK & HUKUM TERMODINAMIKA
                Syariat adalah hukum formal untuk menjaga keteraturan hidup dan mendisiplinkan jasad (Tanah) agar terhindar dari kekacauan (Entropi spiritual yang tinggi).

                3. TABEL HIKMAH PENCIPTAAN (MAKROKOSMOS & MIKROKOSMOS)
                Konsep ini mengajarkan bahwa manusia adalah "miniatur" dari alam semesta (Mikrokosmos vs Makrokosmos):

                [ ا ]  ALIF (Raja Segala Huruf)
                 🔸 Makrokosmos : Wahyu & Kesatuan (Tauhid). Asal segala sesuatu. Tiang penyangga langit.
                 🔸 Mikrokosmos : Kepala & Akal (Fikir). Pusat kendali dan kesadaran utama manusia.
                 🔸 Simbol Esensi: Permulaan yang Mutlak.

                ────────────────────────────────────────

                [ ب ]  BA (Pintu Penciptaan)
                 🔸 Makrokosmos : Bumi & Penampakan. Tempat berpijak fisik. "Basmalah" awal penciptaan.
                 🔸 Mikrokosmos : Jasad Fisik (Tubuh). Wadah manifestasi jiwa. Berinteraksi dengan dunia.
                 🔸 Simbol Esensi: Manifestasi / Dunia Nyata.

                ────────────────────────────────────────

                [ ت ]  TA (Penyesalan / Pertumbuhan)
                 🔸 Makrokosmos : Pohon & Kehidupan. Pertumbuhan semesta & ketergantungan ciptaan.
                 🔸 Mikrokosmos : Lidah & Ucapan. Mengekspresikan kehendak & kebenaran.
                 🔸 Simbol Esensi: Keterikatan & Ketaatan.

                ────────────────────────────────────────

                [ ث ]  TSA (Pahala / Kekuatan)
                 🔸 Makrokosmos : Kesuburan & Akar. Kekuatan tersembunyi di bawah tanah.
                 🔸 Mikrokosmos : Gigi & Syahwat Dasar. Instrumen pertahanan hidup & dorongan primer.
                 🔸 Simbol Esensi: Ganda / Kekuatan Batin.

                ────────────────────────────────────────

                [ ج ]  JIM (Keindahan / Materi)
                 🔸 Makrokosmos : Materi & Jasad Semesta. Kumpulan benda langit & bumi yang padat (Jism).
                 🔸 Mikrokosmos : Perut & Pencernaan. Pengolah makanan menjadi energi jasmani.
                 🔸 Simbol Esensi: Mengumpulkan / Padat.

                ────────────────────────────────────────

                [ ح ]  HA (Kehidupan / Cinta)
                 🔸 Makrokosmos : Hayat (Kehidupan) & Udara. Hawa penghidup seluruh makhluk.
                 🔸 Mikrokosmos : Hati (Qalb) & Paru-paru. Sirkulasi nafas, kehidupan rohani.
                 🔸 Simbol Esensi: Kehidupan (Hayy).

                ────────────────────────────────────────

                [ خ ]  KHA (Ketakutan Suci / Misteri)
                 🔸 Makrokosmos : Alam Ghaib & Malam. Kegelapan semesta, misteri yang belum terungkap.
                 🔸 Mikrokosmos : Rahasia Batin (Sirr). Pikiran bawah sadar, rahasia personal.
                 🔸 Simbol Esensi: Tersembunyi / Khusus.

                ────────────────────────────────────────

                [ د ]  DAL (Petunjuk / Orbit)
                 🔸 Makrokosmos : Petunjuk & Orbit. Garis edar planet, hukum fisika kosmik yang teratur.
                 🔸 Mikrokosmos : Telinga & Pendengaran. Penerima petunjuk, ilmu, & peringatan.
                 🔸 Simbol Esensi: Indikasi / Petunjuk.

                ────────────────────────────────────────

                [ ذ ]  DZAL (Kehinaan Diri / Kilatan)
                 🔸 Makrokosmos : Cahaya & Kemuliaan. Kilatan bintang, penyingkap kegelapan.
                 🔸 Mikrokosmos : Hidung & Penciuman. Detektor kehadiran & kelezatan.
                 🔸 Simbol Esensi: Luar Biasa / Unik.

                ────────────────────────────────────────

                [ ر ]  RA (Kasih Sayang / Ruh)
                 🔸 Makrokosmos : Roh & Rahmat. Energi halus yang menghidupkan fungsi segala sesuatu.
                 🔸 Mikrokosmos : Ruh (Sukma). Nyawa penyala jasad, empati & kesadaran tinggi.
                 🔸 Simbol Esensi: Pengasih / Lembut.

                ────────────────────────────────────────

                [ ز ]  ZAI (Zuhud / Estetika)
                 🔸 Makrokosmos : Kecantikan Alam. Bunga mekar, warna-warni pelangi.
                 🔸 Mikrokosmos : Bibir, Ekspresi, & Wajah. Indra menikmati keindahan & senyuman.
                 🔸 Simbol Esensi: Indah & Menarik.

                ────────────────────────────────────────

                [ س ]  SIN (Rahasia / Kelancaran)
                 🔸 Makrokosmos : Langit (As-Sama') & Kelancaran. Perputaran galaksi tanpa benturan.
                 🔸 Mikrokosmos : Dada (Sadr) & Organ Vital. Tempat keyakinan & perlindungan spiritual.
                 🔸 Simbol Esensi: Kilau / Mengalir.

                ────────────────────────────────────────

                [ ش ]  SYIN (Rasa Syukur / Api)
                 🔸 Makrokosmos : Matahari & Api. Sumber energi utama, kehangatan yang menggerakkan.
                 🔸 Mikrokosmos : Emosi & Amarah (Ghira). Api semangat batin, tekad kuat.
                 🔸 Simbol Esensi: Api / Mengobarkan.

                ────────────────────────────────────────

                [ ص ]  SHOD (Kesabaran / Kokoh)
                 🔸 Makrokosmos : Kebenaran & Bumi. Keteguhan gunung-gunung yang tidak bergeser.
                 🔸 Mikrokosmos : Tulang & Kerangka. Struktur penopang tubuh agar berdiri tegak.
                 🔸 Simbol Esensi: Keras / Benar.

                ────────────────────────────────────────

                [ ض ]  DHOD (Cahaya / Bentuk)
                 🔸 Makrokosmos : Kekuatan & Lumpur. Media tanah penyedia nutrisi kehidupan tumbuh.
                 🔸 Mikrokosmos : Daging, Otot, & Urat Darah. Pemberi kekuatan gerak & aliran jasad.
                 🔸 Simbol Esensi: Bentuk / Kekuatan.

                ────────────────────────────────────────

                [ ط ]  THO (Kesucian / Ketinggian)
                 🔸 Makrokosmos : Gunung (Thursina) & Ketinggian. Tempat kedekatan spiritual dengan langit.
                 🔸 Mikrokosmos : Lidah (Ujung) & Kaki. Pijakan kokoh, pembeda rasa manis & pahit.
                 🔸 Simbol Esensi: Tinggi / Kokoh.

                ────────────────────────────────────────

                [ ظ ]  ZHO (Kemenangan / Nyata)
                 🔸 Makrokosmos : Cahaya Terang (Zhahara). Penampakan nyata bukti kekuasaan Tuhan.
                 🔸 Mikrokosmos : Otak Besar & Penglihatan Batin. Analisis logis, pengenal hakikat.
                 🔸 Simbol Esensi: Nyata / Terlihat.

                ────────────────────────────────────────

                [ ع ]  AIN (Ilmu / Mata Air)
                 🔸 Makrokosmos : Ilmu & Mata Air. Sumber aliran jernih yang memancar dari bumi.
                 🔸 Mikrokosmos : Mata (Penglihatan). Jendela melihat tanda-tanda kebesaran Tuhan.
                 🔸 Simbol Esensi: Sumber / Melihat.

                ────────────────────────────────────────

                [ غ ]  GHAIN (Kekayaan / Samudra)
                 🔸 Makrokosmos : Samudra & Kekayaan. Kedalaman lautan penyimpan harta ghaib.
                 🔸 Mikrokosmos : Telinga Dalam, Tenggorokan, & Rahasia Jiwa. Keseimbangan & penerimaan.
                 🔸 Simbol Esensi: Rahasia Jiwa.

                ────────────────────────────────────────

                [ ف ]  FA (Fana / Pemisah)
                 🔸 Makrokosmos : Fajar & Pemisah. Awal aktivitas, pembatas gelap & terang.
                 🔸 Mikrokosmos : Bibir & Alat Reproduksi. Pembatas haq & batil, instrumen penerus.
                 🔸 Simbol Esensi: Pembuka / Pemisah.

                ────────────────────────────────────────

                [ ق ]  QOF (Kedekatan / Takdir)
                 🔸 Makrokosmos : Qalam & Takdir. Pena pencatat takdir semesta di Lauh Mahfuzh.
                 🔸 Mikrokosmos : Akal, Otak, & Urat Saraf. Penentu niat, penggerak denyut tubuh.
                 🔸 Simbol Esensi: Urat Saraf / Pena.

                ────────────────────────────────────────

                [ ك ]  KAF (Kecukupan / Kekuasaan)
                 🔸 Makrokosmos : Kekuasaan (Kawn). Kejadian alam yang bersandar pada titah "Kun".
                 🔸 Mikrokosmos : Tangan & Kulit. Instrumen bertindak, beramal, & menyentuh dunia.
                 🔸 Simbol Esensi: Kemampuan / Cukup.

                ────────────────────────────────────────

                [ ل ]  LAM (Kelembutan / Keilahian)
                 🔸 Makrokosmos : Lahut (Keilahian). Kelembutan pengelolaan & keagungan alam.
                 🔸 Mikrokosmos : Lidah (Lisan) & Tenggorokan. Alat penyebar kalimat suci.
                 🔸 Simbol Esensi: Kelembutan / Lisan.

                ────────────────────────────────────────

                [ م ]  MIM (Muhammad / Manifestasi)
                 🔸 Makrokosmos : Kerajaan (Mulk) & Air. Sumber segala bentuk kehidupan fisik bumi.
                 🔸 Mikrokosmos : Mulut (Fam) & Otak Kecil. Pintu masuk rizki & pancaran perkataan.
                 🔸 Simbol Esensi: Manifestasi / Wadah.

                ────────────────────────────────────────

                [ ن ]  NUN (Cahaya / Nur)
                 🔸 Makrokosmos : Cahaya & Tinta. Sinar bintang di malam hari, tinta ilmu pena ghaib.
                 🔸 Mikrokosmos : Otak Kecil, Ujung Tulang Belakang, & Nurani. Pusat kesadaran.
                 🔸 Simbol Esensi: Nurani / Cahaya.

                ────────────────────────────────────────

                [ و ]  WAU (Kasih Sayang / Hubungan)
                 🔸 Makrokosmos : Hubungan (Wasilah). Aliran udara penghubung kehidupan makhluk.
                 🔸 Mikrokosmos : Persendian, Tulang Punggung, & Tali Pusat. Jaringan koneksi jasad.
                 🔸 Simbol Esensi: Koneksi / Hubungan.

                ────────────────────────────────────────

                [ هـ ]  HA (Identitas / Hidayah)
                 🔸 Makrokosmos : Hidayah & Ujud. Keberadaan semesta sebagai pembukti Dzat (Huwa).
                 🔸 Mikrokosmos : Lambung & Perut (Kemaluan). Wadah rizki, simbol rasa malu (haya').
                 🔸 Simbol Esensi: Kegaiban Zat.

                ────────────────────────────────────────

                [ لا ]  LAM ALIF (Peniadaan)
                 🔸 Makrokosmos : Peniadaan / Kosong. Mengosongkan dari segala berhala tandingan.
                 🔸 Mikrokosmos : Jantung & Ruang Kosong Batin. Wadah penampung pancaran cahaya Ilahi.
                 🔸 Simbol Esensi: Peniadaan / Penyucian.

                ────────────────────────────────────────

                [ ء ]  HAMZAH (Asal Muasal)
                 🔸 Makrokosmos : Asal Muasal / Titik Getar. Awal mulanya letupan energi penciptaan.
                 🔸 Mikrokosmos : Sel Saraf & Denyut Awal. Titik getar kehidupan di dalam jasad.
                 🔸 Simbol Esensi: Permulaan / Mabda.

                ────────────────────────────────────────

                [ ي ]  YA (Keyakinan / Tujuan)
                 🔸 Makrokosmos : Kekuatan & Hari Akhir. Kebangkitan & kembalinya semua ciptaan ke Asalnya.
                 🔸 Mikrokosmos : Jari-jari & Kaki. Presisi dalam melangkah meraih tujuan utama.
                 🔸 Simbol Esensi: Tujuan Akhir / Haqqul Yaqin.
            """.trimIndent(),
            tarekat = """
                Tarekat adalah jalan pembersihan rasa (Air) dan sirkulasi batin melalui latihan spiritual yang intensif (Riyadhah).

                1. RIYADHAH & WIRID GETARAN BATIN
                Mendawamkan getaran suara huruf-huruf tertentu untuk menyelaraskan frekuensi batin dengan Alam Malakut, menyeimbangkan anasir alam di dalam diri.

                2. AMALAN SPIRITUAL ILMU HURUF
                • Tafakur Alif (Meditasi Penyatuan): "Ya Allah, tegakkanlah tauhid dalam diriku sebagaimana tegaknya Alif." Duduk hening, bayangkan Alif dari cahaya putih membentang dari bumi menembus ubun-ubun hingga ke langit.
                • Menulis Bismillah di Hati: Menyingkirkan ego (Alif yang hilang) dan melukis lafaz Bismillah dengan tinta emas di dalam jantung untuk keberkahan aktivitas.
                • Wirid 'Kaf-Ha-Ya-'Ain-Shod' (كهيعص): Dibaca 11x saat mengalami kebuntuan hidup, visualisasikan huruf-huruf itu melingkupimu sebagai benteng cahaya dari enam arah.

                3. TABEL RINCIAN HURUF MUQATTA'AT & TRANSFORMASI BATIN

                [ ك ] KAF ➔ Al-Kafi (Maha Mencukupi)
                 🔹 Karakter: Membangun kemandirian batin yang kokoh.
                 🔹 Frekuensi: Mengunci energi ketergantungan pada makhluk.

                ────────────────────────────────────────

                [ هـ ] HA ➔ Al-Hadi (Maha Pemberi Petunjuk)
                 🔹 Karakter: Mengaktifkan kompas batin agar condong pada kebenaran.
                 🔹 Frekuensi: Menghidupkan getaran kerinduan ruhani pada Asal.

                ────────────────────────────────────────

                [ ع ] AIN ➔ Al-Alim (Maha Mengetahui)
                 🔹 Karakter: Transformasi teori (ilmu) menjadi rasa langsung (dzauq).
                 🔹 Frekuensi: Membuka tabir ketersandaran (hijab) ketidaktahuan.

                ────────────────────────────────────────

                [ س ] SIN ➔ As-Salam (Maha Sejahtera)
                 🔹 Karakter: Mencapai titik nol, damai tak terguncang badai duniawi.
                 🔹 Frekuensi: Menyeimbangkan simpul emosi dan ketenangan pikiran.

                ────────────────────────────────────────

                [ ط ] THO ➔ At-Thahir (Maha Suci)
                 🔹 Karakter: Tazkiyatun nafs (pembersihan batin) dari sisa ego.
                 🔹 Frekuensi: Menyucikan & memperterang pancaran aura spiritual.

                ────────────────────────────────────────

                4. METODE KASYAF & PENYETELAN PIKIRAN (MIND RESET)
                • Mind Reset (Tho-Ha & Ya-Sin): Saat pikiran mulai bising, ucapkan secara perlahan dalam batin: "Tho-Ha... Ya-Sin..." Ini menyapu kekhawatiran dan memfokuskan energi ke jantung kesadaran.
                • Event Kasyaf (Alif-Lam-Ro): Saat tertimpa musibah, visualisasikan huruf Ro menyala di antara kedua mata untuk membuka hikmah pemeliharaan Tuhan (Rububiyyah).
                • Mengakses Kecukupan Ghaib (KHY'AS): Fokus pada huruf Kaf dan Shad dalam keadaan buntu untuk menarik solusi yang tak terduga.
            """.trimIndent(),
            hakikat = """
                Hakikat adalah penyingkapan energi murni (Api), menyadari bahwa materi padat sejatinya adalah tumpukan getaran cahaya (Fisika Kuantum).

                1. KORELASI METAFISIKA HURUF PEMBUKA (AL-MUQATTA'AT)

                [ ا ] ALIF ➔ Zat Yang Tunggal
                 🔸 Simbolis: Titik awal keberadaan; sumber diri adalah Satu.
                 🔸 Hakikat : Melambangkan keesaan mutlak (Ahadiyyah).

                ────────────────────────────────────────

                [ ل ] LAM ➔ Perantara (Wasilah)
                 🔸 Simbolis: Jembatan penghubung hamba dan Tuhan; bimbingan Ruh.
                 🔸 Hakikat : Melambangkan kelembutan sifat kasih Allah (Luthf).

                ────────────────────────────────────────

                [ م ] MIM ➔ Manifestasi (Mazhar)
                 🔸 Simbolis: Hakikat diri (Muhammad) sebagai cermin sifat Ilahi.
                 🔸 Hakikat : Melambangkan Kerajaan (Mulk) & Keagungan (Majd).

                ────────────────────────────────────────

                [ ح ] HA ➔ Hidup (Al-Hayat)
                 🔸 Simbolis: Menyadari "hidup" diri adalah pinjaman Al-Hayyu.
                 🔸 Hakikat : Melambangkan Sifat Al-Hayyu (Maha Hidup).

                ────────────────────────────────────────

                [ ر ] RA ➔ Penglihatan (Ru'yah)
                 🔸 Simbolis: Mengasih mata batin (Bashirah) menatap keindahan-Nya.
                 🔸 Hakikat : Melambangkan sifat Ar-Rabb (Pemelihara) & Ar-Ra'uf.

                ────────────────────────────────────────

                [ ص ] SAD ➔ Kejujuran (Shidq)
                 🔸 Simbolis: Keikhlasan sejati menyatukan ucapan, hati, & aksi.
                 🔸 Hakikat : Melambangkan kesucian mandiri (Samadiyyah) Tuhan.

                ────────────────────────────────────────

                [ ق ] QAF ➔ Kekuatan (Quwwah)
                 🔸 Simbolis: Sadar kekuatan batin semata bersumber dari Al-Qawi.
                 🔸 Hakikat : Melambangkan kedekatan mutlak (Qurb) sedekat urat leher.

                ────────────────────────────────────────

                [ ن ] NUN ➔ Cahaya (Nur)
                 🔸 Simbolis: Cahaya ilmu & kesadaran yang meluluhkan kegelapan nafsu.
                 🔸 Hakikat : Melambangkan Cahaya Allah penerang langit dan bumi.

                ────────────────────────────────────────

                [ ط ] TA ➔ Kesucian (Thaharah)
                 🔸 Simbolis: Pembersihan batin dari ikatan pamrih duniawi.
                 🔸 Hakikat : Melambangkan kebaikan mutlak (Thayyib) & kesucian Zat.

                ────────────────────────────────────────

                [ ي ] YA ➔ Tangan / Kekuasaan
                 🔸 Simbolis: Sadar jasad & gerak berada dalam genggaman takdir-Nya.
                 🔸 Hakikat : Melambangkan Kekuasaan Agung Ilahi (Yadullah).

                ────────────────────────────────────────

                2. KELOMPOK KOMBINASI HURUF (ANATOMI CAHAYA)
                • Kelompok ALM (Alif-Lam-Mim): Transendensi ke Manifestasi. Peta turunnya ruh dari Zat (Alif) melalui bimbingan Ruhani (Lam) ke wujud fisik (Mim).
                • Kelompok ALR (Alif-Lam-Ra): Visi & Pemeliharaan. Mengaktifkan mata batin untuk memahami hikmah tersembunyi di balik takdir hidup.
                • Kelompok HM (Ha-Mim): Perisai Rahmat. Benteng batin terbaik dengan menyatukan kehidupan kita (Ha) ke dalam keagungan-Nya (Mim).
                • Kelompok KHY'AS: Formula mencapai kemandirian spiritual mutlak dan penyerahan diri secara total.
                • Kelompok TH & TSM: Penyucian batin dan perjuangan menundukkan kebatilan melalui kesucian hati.

                3. DETIL KOMBINASI KHUSUS
                • 'Ain-Syin-Qof (عسق - Hakikat Cinta): Mata air pengetahuan cinta ('Isyq), kerinduan yang membakar ego (Syauq), dan kedekatan mutlak (Qurb) dengan Sang Khalik.
                • Alif-Lam-Ro (الر - Visi Ketuhanan): Formula "Kecerdasan Spiritual" untuk melihat dunia lahiriah sebagai "Sekolah Tuhan" yang sarat bimbingan-Nya.
            """.trimIndent(),
            makrifat = """
                Makrifat adalah penyatuan ruang-waktu batin (Tanah/Massa) untuk mencapai titik "nol" (Suwung) di mana hamba dan Pencipta bertemu dalam Roso Sejati (Relativitas).

                1. MA'RIFATUN NAFS & MA'RIFATULLAH
                • Mengenal Diri (Ma'rifatun Nafs): Duduk dalam keheningan total, melepaskan seluruh identitas palsu (Tho-Ha), menyeimbangkan empat anasir tubuh (Tanah, Air, Udara, Api), dan berlabuh pada Jantung Kesadaran (Ya-Sin).
                • Mengenal Tuhan (Ma'rifatullah): Menyadari Tuhan bukan sebagai konsep abstrak, melainkan sebagai Realitas Mutlak yang Maha Mencukupi (Al-Kafi) dan Cahaya Ilmu (Al-Alim) yang meliputi segala wujud.

                2. NAVIGASI RUHANI (KUNCI PEMBUKA RAHASIA TERDALAM)
                • Lapisan Eksistensi (ALM): Sadar diri sebagai perpaduan antara Zat (Alif) dan Materi (Mim) yang terhubung oleh Ruh (Lam).
                • Lapisan Penyucian (TH): Perintah melepas alas kaki ego dan status duniawi agar layak menghadap-Nya.
                • Lapisan Jantung Kesadaran (YS): Mengaktifkan empati dan cinta kasih sebagai penampung rahasia batin.
                • Lapisan Kekuatan & Pasrah (KHY'AS): Berdikari secara spiritual dan tidak diperbudak oleh dunia.
                • Lapisan Puncak Cinta (HM 'ASQ): Menjadikan cinta dan rindu ('Isyq & Syauq) sebagai motor penggerak perjumpaan.

                3. TAHAP-TAHAP KASYAF SPIRITUAL
                • Kasyaf Ilmu (ALM): Tersingkapnya pemahaman rahasia Kalamullah dan memahami "bahasa" takdir.
                • Kasyaf Bashirah (ALR): Terbukanya intuisi batin untuk merasakan niat dan energi murni di balik benda lahiriah.
                • Kasyaf Sirr (YS): Menyingkap hijab antara jiwa dan ruh, menemukan jati diri yang sejati.
                • Kasyaf Malakuti (KHY'AS): Menghubungkan frekuensi diri dengan energi langit, mempertebal kepasrahan.
                • Kasyaf Syuhudi (HM 'ASQ): Puncak penyaksian (Fana' fi al-Tauhid) di mana keakuan sirna dan yang tersisa hanyalah Allah.

                4. AMALAN WALI: "DZIKIR ISMU DZAT"
                Metode membedah nama ALLAH ( الله ) secara bertahap untuk meresapi rahasia kegaiban-Nya:
                1. ALLAH ( الله ): Menghadirkan keagungan jasad lahiriah secara utuh.
                2. LILLAH ( لله ): Membuang Alif pertama. Segala hal ditujukan semata karena Allah.
                3. LAHU ( له ): Membuang Lam pertama. Milik-Nya lah segala kerajaan langit dan bumi.
                4. HU ( ه ): Membuang Lam kedua. Hanya tersisa "HU" (Dia), Zat Gaib yang meliputi seluruh helaan nafas batiniah.
            """.trimIndent(),
            relatedDhikrName = "Dzikir Ismu Dzat Wali",
            dhikrArabic = "الله ➔ لله ➔ له ➔ ه",
            dhikrLatin = "ALLAH -> LILLAH -> LAHU -> HU",
            dhikrTranslation = "Allah (Lahir) -> Karena Allah (Tarekat) -> Milik Allah (Hakikat) -> Dia (Makrifat)",
            dhikrInstruction = "Duduklah hening di sepertiga malam. Ucapkan keempat tingkatan nama ini secara bertahap dan perlahan-lahan. Rasakan dirimu melebur (Fana) setahap demi setahap hingga yang tersisa hanya detak 'HU' di dalam dada.",
            audioDuration = "05:00"
        )
    )

    val dictionary = listOf(
        // --- TASAWUF ---
        DictionaryTerm(
            term = "Maqam",
            origin = "مَقَام (Stasiun Spiritual)",
            definition = "Tingkat atau stasiun spiritual menetap yang dicapai seorang penempuh jalan batin (salik) melalui usaha keras, mujahadah, ibadah, dan pembersihan jiwa secara konsisten.",
            briefEx = "Contoh maqam meliputi Taubat, Wara', Zuhud, Sabar, Ridha, dan Tawakkal.",
            sourceBook = "Al-Luma' karya Syekh Abu Nashr as-Sarraj",
            category = "Tasawuf"
        ),
        DictionaryTerm(
            term = "Hal",
            origin = "حَال (Kondisi Batiniah)",
            definition = "Kondisi spiritual atau rasa batiniah sementara yang dianugerahkan Allah langsung ke dalam kalbu hamba tanpa bisa diusahakan secara sengaja, melintas lalu pergi.",
            briefEx = "Berbeda dengan Maqam yang bersifat menetap (kasb), Hal bersifat sementara (hibah) seperti rasa rindu syauq atau takut khauf.",
            sourceBook = "Risalah al-Qusyairiyyah karya Imam al-Qusyairi",
            category = "Tasawuf"
        ),
        DictionaryTerm(
            term = "Fana'",
            origin = "فَنَاء (Peleburan Diri)",
            definition = "Sirnanya kesadaran hamba akan keakuan diri lahiriah, ego, nafsu, dan seluruh dunia materi, melebur dalam penyaksian keagungan Zat dan Sifat Allah SWT.",
            briefEx = "Bukan berarti hilangnya eksistensi fisik hamba, melainkan kesadaran batiniah hamba tertutup penuh oleh kesadaran Ketuhanan.",
            sourceBook = "Ihya Ulumuddin karya Hujjatul Islam al-Ghazali",
            category = "Tasawuf"
        ),
        DictionaryTerm(
            term = "Baqa'",
            origin = "بَقَاء (Kelestarian Batin)",
            definition = "Kondisi tetap hidup dan sadarnya hamba bersama Allah setelah melewati proses Fana'. Batinnya tetap terpaut mesra dengan Allah sementara lahirnya menjalankan syariat dunia.",
            briefEx = "Merupakan puncak kematangan spiritual di mana seorang sufi kembali mengemban amanah di bumi tanpa terpengaruh pesona duniawi.",
            sourceBook = "Risalah al-Qusyairiyyah",
            category = "Tasawuf"
        ),
        DictionaryTerm(
            term = "Tazkiyatun Nafs",
            origin = "تَزْكِيَةُ النَّفْس (Penyucian Jiwa)",
            definition = "Proses pembersihan jiwa dan batin dari berbagai penyakit hati (seperti riya, takabur, ujub, dengki) serta menghiasinya dengan sifat terpuji (takhalli, tahalli, tajalli).",
            briefEx = "Langkah awal yang wajib ditempuh oleh setiap murid sebelum memasuki maqam-maqam spiritual yang lebih tinggi.",
            sourceBook = "Ihya Ulumuddin karya Imam al-Ghazali",
            category = "Tasawuf"
        ),

        // --- HAKIKAT ---
        DictionaryTerm(
            term = "Ahadiyyah",
            origin = "أَحَدِيَّة (Ke-Esa-an Mutlak)",
            definition = "Martabat Zat Allah yang mutlak, di mana belum ada asma, sifat, maupun ciptaan apapun. Keadaan gaib yang paling mutlak (Zatul-Buhti).",
            briefEx = "Puncak pertama dari Martabat Tujuh, melambangkan kemurnian Zat ilahiah sebelum bertajalli.",
            sourceBook = "Tafsir Ishari & Kitab Martabat Tujuh",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Wahdah",
            origin = "وَحْدَة (Kenyataan Pertama)",
            definition = "Martabat kedua dalam Martabat Tujuh di mana Zat mulai memancarkan cahaya potensi asma dan sifat-Nya secara global, sering disebut Hakikat Muhammad (Haqiqatul Muhammadiyyah).",
            briefEx = "Keadaan di mana seluruh penciptaan masih menyatu utuh dalam ilmu dan kesadaran Allah sebelum lahir secara fisik.",
            sourceBook = "Kitab Martabat Tujuh & Tuhfat al-Mursalah",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Wahdiyyah",
            origin = "وَاحِدِيَّة (Kenyataan Rinci)",
            definition = "Martabat ketiga dari Martabat Tujuh di mana asma, sifat, dan potensi ciptaan mulai terperinci secara jelas di dalam ilmu Allah (A'yan Tsabitah), siap mewujud menjadi alam fisik.",
            briefEx = "Menghubungkan ketunggalan gaib dengan keragaman lahiriah semesta ciptaan.",
            sourceBook = "Tuhfat al-Mursalah karya Syekh Fadhlullah al-Burhanpuri",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Nur Muhammad",
            origin = "نُوْر مُحَمَّد (Cahaya Terpuji)",
            definition = "Cahaya pertama yang diciptakan Allah dari cahaya-Nya sendiri, menjadi cetak biru (blueprint) dan sumber asal mula terciptanya seluruh alam semesta.",
            briefEx = "Dalam martabat huruf ia mewakili wujud Alif, dan di dalam tubuh ia bersemayam di pusat kesadaran spiritual (pusar/jantung).",
            sourceBook = "Insanul Kamil karya Syekh Abdul Karim al-Jili",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Martabat Tujuh",
            origin = "مَرْتَبَتْ تُوجُوْه (Tujuh Tingkat Tajalli)",
            definition = "Ajaran tasawuf mengenai tujuh tingkat penurunan (tanazul) penampakan diri Zat Allah hingga mewujud menjadi manusia sempurna (Ahadiyyah, Wahdah, Wahdiyyah, Arwah, Mitsal, Ajsam, Insan).",
            briefEx = "Peta kosmik spiritual yang masyhur di Nusantara, dikembangkan oleh Syekh Fadhlullah al-Burhanpuri.",
            sourceBook = "Tuhfat al-Mursalah & Kitab Kanzul Ma'rifat",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Tajrid",
            origin = "تَجْرِيْد (Pengupasan/Penyucian)",
            definition = "Metode mengupas huruf-huruf dalam nama ALLAH untuk menyingkap kegaiban Dzat-Nya, membuktikan bahwa ke manapun nama itu dipotong, ia tetap merujuk pada-Nya.",
            briefEx = "ALLAH dipotong Alif menjadi LILLAH, dipotong Lam menjadi LAHU, dipotong Lam lagi menjadi HU. Semua kembali pada-Nya.",
            sourceBook = "Kitab Asrarul Arifin karya Hamzah Fansuri",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Syuhud",
            origin = "شُهُوْد (Penyaksian Batin)",
            definition = "Penyaksian batiniah yang mendalam di mana mata hati (Mata Basirah) melihat tajalli kebesaran dan kehadiran Allah dalam segala sesuatu di alam semesta.",
            briefEx = "Syuhudul Wahdah fil Kasrah bermakna 'Melihat Yang Satu (Allah) pada yang banyak (ciptaan)'.",
            sourceBook = "Kitab Hakikat Makrifat Diri",
            category = "Hakikat"
        ),
        DictionaryTerm(
            term = "Manikam",
            origin = "مَنِيْكَمْ (Wadah Cahaya Benih)",
            definition = "Inti sel atau saripati benih manusia yang murni, dipandang sebagai 'Wadah Cahaya' tempat ruh berlabuh sebelum diturunkan ke rahim ibu (Nutfah).",
            briefEx = "Merupakan fase keempat dari empat cairan rahasia (Wadi, Mazi, Mani, Manikam) yang melambangkan pertemuan antara Haqq dan Khalq.",
            sourceBook = "Kitab Kanzul Ma'rifat",
            category = "Hakikat"
        ),

        // --- WIRID & RIYADHOH ---
        DictionaryTerm(
            term = "Riyadhah",
            origin = "رِيَاضَة (Disiplin Spiritual)",
            definition = "Latihan disiplin spiritual yang keras, meliputi puasa lahir-batin, mengurangi makan dan tidur, serta menyendiri guna menundukkan nafsu ammarah dan membersihkan kalbu.",
            briefEx = "Berasal dari kata menggembala/melatih kuda liar, bermakna menjinakkan nafsu yang liar agar patuh pada ruh.",
            sourceBook = "Risalah al-Qusyairiyyah",
            category = "Wirid & Riyadhoh"
        ),
        DictionaryTerm(
            term = "Wirid",
            origin = "وِرْد (Zikir Rutin)",
            definition = "Amalan bacaan zikir, shalawat, istighfar, atau doa tertentu yang dibaca secara rutin dan konsisten (istiqamah) pada waktu-waktu yang telah ditetapkan.",
            briefEx = "Para ulama sufi menyatakan: 'Barangsiapa tidak memiliki wirid di waktu subuh, ia tidak akan mendapatkan warid (limpahan cahaya batin)'.",
            sourceBook = "Hikam karya Ibnu Athaillah as-Sakandari",
            category = "Wirid & Riyadhoh"
        ),
        DictionaryTerm(
            term = "Zikir Nafas",
            origin = "ذِكْر النَّفْس (Nafas Rahasia)",
            definition = "Zikir hening tanpa suara yang diselaraskan dengan keluar-masuknya nafas (menarik nafas menggetarkan 'HU', mengeluarkan nafas menggetarkan 'ALLAH').",
            briefEx = "Metode zikir terdalam untuk menjaga kesadaran batiniah hamba tetap terjaga kepada Allah dalam setiap hembusan nafas kehidupan.",
            sourceBook = "Kitab Barencong & Hakikat Insan",
            category = "Wirid & Riyadhoh"
        ),
        DictionaryTerm(
            term = "Khalwat",
            origin = "خَلْوَة (Penyendirian Sunyi)",
            definition = "Praktek menarik diri dari keramaian makhluk untuk menyendiri di suatu tempat sunyi dalam jangka waktu tertentu demi berfokus penuh pada ibadah, zikir, dan tafakur.",
            briefEx = "Dikenal juga sebagai Uzlah, bertujuan mengikis pengaruh buruk pergaulan duniawi agar hati sepenuhnya bercahaya.",
            sourceBook = "Risalah al-Anwar karya Syekh Ibn 'Arabi",
            category = "Wirid & Riyadhoh"
        ),
        DictionaryTerm(
            term = "Shalat Daim",
            origin = "صَلَاة دَائِم (Shalat Abadi)",
            definition = "Kondisi terpautnya hati secara abadi kepada Allah SWT melampaui sekat ruang, waktu, dan sajadah lahiriah. Di mana nafas, gerak, dan diamnya hamba adalah ibadah.",
            briefEx = "Bukan berarti meninggalkan shalat fardhu syariat, melainkan shalatnya nyawa (Ruh) yang senantiasa sujud dalam penyaksian-Nya.",
            sourceBook = "Kitab Hakikat Insan & Kitab Barencong",
            category = "Wirid & Riyadhoh"
        ),
        DictionaryTerm(
            term = "Mautul Ikhtiyari",
            origin = "مَوْتُ اِلِاخْتِيَارِي (Kematian Sukarela)",
            definition = "Maqam 'Mati Sebelum Mati' (Mutu qabla an tamutu) di mana hamba mematikan kehendak pribadinya, egonya, dan syahwat dunianya di dalam Kehendak Mutlak Allah.",
            briefEx = "Puncak penguncian Titik Ba di mana nafsu ammarah telah tunduk sepenuhnya sehingga yang hidup adalah hayatullah.",
            sourceBook = "Kitab Hakikat Makrifat Diri",
            category = "Wirid & Riyadhoh"
        ),

        // --- TAREKAT MU'TABARAH ---
        DictionaryTerm(
            term = "Qadiriyah",
            origin = "قَادِرِيَّة (Tarekat Qadiriyah)",
            definition = "Tarekat sufi mu'tabarah yang didirikan dan dinisbatkan kepada Syekh Abdul Qadir al-Jailani (Sultanul Auliya), menekankan cinta kasih, zikir keras (jahar), dan amal kebajikan.",
            briefEx = "Salah satu tarekat tertua dan tersebar luas di seluruh penjuru dunia Islam, termasuk Nusantara.",
            sourceBook = "Kitab Al-Ghunyah & Futuhul Ghaib",
            category = "Tarekat Mu'tabarah"
        ),
        DictionaryTerm(
            term = "Naqsyabandiyah",
            origin = "نَقْشَبَنْدِيَّة (Tarekat Naqsyabandiyah)",
            definition = "Tarekat sufi mu'tabarah yang didirikan oleh Syekh Bahauddin Naqsyabandi, menonjol karena penggunaan zikir hati yang sangat hening (zikir khafi) tanpa gerakan fisik eksternal.",
            briefEx = "Nama 'Naqsyaband' berarti 'ukiran di dalam hati', mengindikasikan bahwa lafaz Allah terukir permanen di kalbu.",
            sourceBook = "Kitab Jami'ul Ushul fil Auliya",
            category = "Tarekat Mu'tabarah"
        ),
        DictionaryTerm(
            term = "Syadziliyah",
            origin = "شَاذِلِيَّة (Tarekat Syadziliyah)",
            definition = "Tarekat sufi mu'tabarah yang didirikan oleh Syekh Abu al-Hasan asy-Syadzili, mengajarkan jalan makrifat lewat rasa syukur, tidak menuntut murid mengasingkan diri dari pekerjaan duniawi.",
            briefEx = "Terkenal dengan mutiara hikmah 'Al-Hikam' karya Ibnu Athaillah yang merupakan rujukan utama tarekat ini.",
            sourceBook = "Kitab Al-Hikam & Lathaif al-Minan",
            category = "Tarekat Mu'tabarah"
        ),
        DictionaryTerm(
            term = "Tijaniyah",
            origin = "تِجَانِيَّة (Tarekat Tijaniyah)",
            definition = "Tarekat sufi mu'tabarah yang didirikan oleh Syekh Ahmad al-Tijani pada abad ke-18, berfokus kuat pada pembacaan istighfar, shalawat (khususnya Shalawat Fatih), dan zikir hailalah secara teratur.",
            briefEx = "Memiliki pengaruh spiritual yang kuat di Afrika Utara, Afrika Barat, serta di sebagian daerah di Indonesia.",
            sourceBook = "Kitab Jawahirul Ma'ani",
            category = "Tarekat Mu'tabarah"
        ),

        // --- TOKOH SUFI ---
        DictionaryTerm(
            term = "Rabi'ah al-Adawiyah",
            origin = "رَابِعَة الْعَدَوِيَّة (Ibu Cinta Suci)",
            definition = "Tokoh sufi wanita agung abad ke-2 asal Bashrah yang memperkenalkan konsep Mahabbah (cinta murni ilahi) tanpa pamrih surga maupun rasa takut akan neraka.",
            briefEx = "Ia berkata: 'Ya Allah, jika aku menyembah-Mu karena takut neraka, bakarlah aku di dalamnya. Dan jika karena mengharap surga, haramkanlah ia bagiku. Tetapi jika karena Cinta-Mu, janganlah Engkau palingkan wajah-Mu dariku'.",
            sourceBook = "Kitab Tadzkirotul Auliya karya penyair Fariduddin Attar",
            category = "Tokoh Sufi"
        ),
        DictionaryTerm(
            term = "Ibn 'Arabi",
            origin = "اِبْن عَرَبِي (Syaikhul Akbar)",
            definition = "Ulama, filosof, dan sufi agung asal Andalusia yang dijuluki 'Syaikhul Akbar' (Raja Para Guru), pencetus utama penjelasan sistematis doktrin Wahdatul Wujud.",
            briefEx = "Karya monumentalnya, Futuhat al-Makkiyyah dan Fushush al-Hikam, menjadi fondasi utama intelektualitas tasawuf dan hakikat.",
            sourceBook = "Futuhat al-Makkiyyah & Fushush al-Hikam",
            category = "Tokoh Sufi"
        ),
        DictionaryTerm(
            term = "Al-Ghazali",
            origin = "أَبُو حَامِدِ الْغَزَالِي (Hujjatul Islam)",
            definition = "Imam besar, ahli hukum, teolog, dan penempuh tasawuf yang berhasil merestorasi harmoni antara syariat lahiriah dan hakikat batiniah umat Islam.",
            briefEx = "Kitab Ihya Ulumuddin karyanya merupakan panduan pembersihan jiwa terlengkap yang diterima luas di seluruh mazhab Islam.",
            sourceBook = "Ihya Ulumuddin & Al-Munqidh min ad-Dhalal",
            category = "Tokoh Sufi"
        ),
        DictionaryTerm(
            term = "Jalaluddin Rumi",
            origin = "جَلَالُ الدِّينِ الرُّومِي (Sultan Penyair)",
            definition = "Sufi agung, penyair legendaris berbahasa Persia, dan pendiri tarian spiritual Sema (Whirling Dervishes) sebagai ekspresi ekstasi spiritual bersatunya hamba dengan Sang Pencipta.",
            briefEx = "Pesan-pesan cinta Ilahiahnya yang termaktub dalam Matsnawi-ye Ma'navi melintasi batas-batas budaya dan agama dunia.",
            sourceBook = "Kitab Matsnawi & Diwan-e Syams-e Tabrizi",
            category = "Tokoh Sufi"
        ),
        DictionaryTerm(
            term = "Hamzah Fansuri",
            origin = "هَمْزَة فَنْصُوْرِي (Sufi Nusantara)",
            definition = "Sufi agung, sastrawan pelopor bahasa Melayu, dan ulama penyebar ajaran tasawuf wujudiyah di Kerajaan Aceh Darussalam pada abad ke-16.",
            briefEx = "Karya syair spiritualnya yang memukau menjadi jembatan utama masuknya pemahaman hakikat dan makrifat ke dunia Nusantara.",
            sourceBook = "Kitab Asrarul Arifin & Syarab al-Asyiqin",
            category = "Tokoh Sufi"
        )
    )
}
