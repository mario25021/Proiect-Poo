import java.util.Scanner;

public class Main {

    static Scanner scanner= new Scanner(System.in);

    public static void main(String[] args) {

        Mamifer m1 = new Mamifer("Leu", 5, 190, "Scurta", true, true, "Savanna", 110);
        Mamifer m2 = new Mamifer("Elefant", 12, 4000, "Rara", true, true, "Africa", 660);
        Mamifer m3 = new Mamifer("Urs", 8, 250, "Deasa", true, true, "Padure", 220);
        Mamifer m4 = new Mamifer("Lup", 4, 45, "Deasa", true, true, "Padure", 63);
        Mamifer m5 = new Mamifer("Vulpe", 3, 8, "Moale", true, true, "Padure", 52);
        Mamifer m6 = new Mamifer("Cal", 7, 450, "Scurta", true, true, "Ferma", 340);
        Mamifer m7 = new Mamifer("Delfin", 9, 180, "Fara blana", true, true, "Ocean", 365);
        Mamifer m8 = new Mamifer("Girafa", 6, 800, "Scurta", true, true, "Savanna", 450);
        Mamifer m9 = new Mamifer("Iepure", 2, 3, "Moale", true, true, "Campie", 31);
        Mamifer m10 = new Mamifer("Tigru", 6, 220, "Dungi", true, true, "Jungla", 105);

        Pasare p1 = new Pasare("Vultur", 8, 6, 2.2, true, "Curbat", "Maro", "Stanca");
        Pasare p2 = new Pasare("Papagal", 3, 1, 0.4, true, "Curbat", "Verde", "Scorbura");
        Pasare p3 = new Pasare("Vrabie", 1, 0.03, 0.2, true, "Conic", "Maro", "Copac");
        Pasare p4 = new Pasare("Bufnita", 5, 2, 1.0, true, "Curbat", "Gri", "Scorbura");
        Pasare p5 = new Pasare("Pinguin", 4, 15, 0.8, false, "Ascutit", "Alb-negru", "Sol");
        Pasare p6 = new Pasare("Paun", 3, 5, 1.5, true, "Scurt", "Albastru", "Sol");
        Pasare p7 = new Pasare("Lebada", 6, 10, 2.0, true, "Lat", "Alb", "Mal");
        Pasare p8 = new Pasare("Flamingo", 4, 4, 1.4, true, "Curbat", "Roz", "Sol");
        Pasare p9 = new Pasare("Ciocanitoare", 2, 0.3, 0.4, true, "Puternic", "Rosu-negru", "Copac");
        Pasare p10 = new Pasare("Randunica", 2, 0.02, 0.3, true, "Scurt", "Negru", "Cladire");

        Object[] animale = {
                m1, p1, m2, p2, m3,
                p3, m4, p4, m5, p5
        };

        Object[] mamifere = {
                m1, m2, m3, m4, m5,
                m6, m7, m8, m9, m10
        };

        Object[] pasari = {
                p1, p2, p3, p4, p5,
                p6, p7, p8, p9, p10
        };

        System.out.println("========== ANIMALE ==========");

        for (Object animal : animale) {
            System.out.println(animal);
        }

        System.out.println("\n========== MAMIFERE ==========");

        for (Object mamifer : mamifere) {
            System.out.println(mamifer);
        }

        System.out.println("\n========== PASARI ==========");

        for (Object pasare : pasari) {
            System.out.println(pasare);
        }

        afiseazaMamifereDupaConditii(mamifere);
        afiseazaPasariDupaConditii(pasari);

        // Tema 38 Caine si Pisica

        Pisica pi1 = new Pisica("Miti", 2, 3.5, "Persana", "Alba", true, true, "Medie");
        Pisica pi2 = new Pisica("Tom", 4, 5.2, "Albastru de Rusia", "Gri", false, true, "Mare");
        Pisica pi3 = new Pisica("Luna", 1, 2.8, "Siameza", "Crem", true, true, "Mare");
        Pisica pi4 = new Pisica("Mimi", 3, 4.1, "Europeana", "Neagra", false, false, "Medie");
        Pisica pi5 = new Pisica("Bella", 5, 4.5, "Birmaneza", "Maro", true, true, "Mica");
        Pisica pi6 = new Pisica("Leo", 2, 3.9, "Bengaleza", "Pestrita", false, false, "Mare");
        Pisica pi7 = new Pisica("Nala", 6, 4.8, "Maine Coon", "Gri", true, true, "Medie");
        Pisica pi8 = new Pisica("Max", 1, 2.5, "Sfinx", "Roz", false, true, "Mare");
        Pisica pi9 = new Pisica("Kitty", 3, 3.7, "Ragdoll", "Alba", true, false, "Mica");
        Pisica pi10 = new Pisica("Simba", 4, 5.0, "Europeana", "Portocalie", false, true, "Mare");

        Caine ca1 = new Caine("Rex", 3, 15.5, "Ciobanesc German", true, "Mare", "Ridicat", true);
        Caine ca2 = new Caine("Max", 2, 10.2, "Beagle", false, "Medie", "Ridicat", true);
        Caine ca3 = new Caine("Azor", 5, 25.0, "Labrador", true, "Mare", "Mediu", true);
        Caine ca4 = new Caine("Bob", 1, 5.5, "Bichon", false, "Mica", "Mediu", true);
        Caine ca5 = new Caine("Rocky", 4, 30.0, "Rottweiler", true, "Mare", "Ridicat", false);
        Caine ca6 = new Caine("Luna", 2, 8.0, "Pudel", true, "Mica", "Mediu", true);
        Caine ca7 = new Caine("Bruno", 6, 28.5, "Husky", false, "Mare", "Ridicat", false);
        Caine ca8 = new Caine("Toby", 3, 12.0, "Cocker Spaniel", true, "Medie", "Mediu", true);
        Caine ca9 = new Caine("Jack", 7, 18.0, "Bulldog", false, "Medie", "Scazut", true);
        Caine ca10 = new Caine("Lucky", 1, 4.5, "Chihuahua", false, "Mica", "Ridicat", true);

        Object[] pisici = {
                pi1, pi2, pi3, pi4, pi5,
                pi6, pi7, pi8, pi9, pi10
        };

        Object[] caini = {
                ca1, ca2, ca3, ca4, ca5,
                ca6, ca7, ca8, ca9, ca10
        };

        System.out.println("\n========== PISICI ==========");

        for (Object pisica : pisici) {
            System.out.println(pisica);
        }

        System.out.println("\n========== CAINI ==========");

        for (Object caine : caini) {
            System.out.println(caine);
        }
        afiseazaPisiciDupaConditii(pisici);
        afiseazaCainiDupaConditii(caini);


        // Tema 39: Vultur si Papagal

        Vultur v1 = new Vultur("Acvila", 8, 6, 2.2, true, "Curbat", "Maro", "Stanca",
                "Acvila de munte", 3000, "Vanatoare prin picaj", 8.0, true);
        Vultur v2 = new Vultur("Ragnar", 10, 7, 2.4, true, "Curbat", "Negru", "Stanca",
                "Vultur negru", 2800, "Vanatoare", 7.5, true);
        Vultur v3 = new Vultur("Sageata", 6, 5, 2.0, true, "Curbat", "Maro", "Munte",
                "Acvila de stepa", 2500, "Vanatoare prin picaj", 8.5, true);
        Vultur v4 = new Vultur("Ares", 9, 8, 2.5, true, "Curbat", "Maro inchis", "Stanca",
                "Vultur plesuv", 3500, "Vanatoare", 9.0, true);
        Vultur v5 = new Vultur("Fulg", 5, 4, 1.8, true, "Curbat", "Alb", "Munte",
                "Acvila imperiala", 2200, "Vanatoare prin picaj", 7.0, true);
        Vultur v6 = new Vultur("Thor", 11, 9, 2.6, true, "Curbat", "Maro", "Stanca",
                "Vultur auriu", 3200, "Vanatoare", 9.2, true);
        Vultur v7 = new Vultur("Nor", 7, 6, 2.1, true, "Curbat", "Gri", "Munte",
                "Vultur sur", 2700, "Vanatoare prin picaj", 8.2, true);
        Vultur v8 = new Vultur("Soare", 4, 3, 1.7, true, "Curbat", "Maro", "Stanca",
                "Acvila de camp", 2000, "Vanatoare", 7.8, true);
        Vultur v9 = new Vultur("Fulger", 12, 10, 2.8, true, "Curbat", "Negru", "Munte",
                "Vultur regal", 3800, "Vanatoare prin picaj", 9.5, true);
        Vultur v10 = new Vultur("Zbor", 6, 5, 1.9, true, "Curbat", "Maro", "Stanca",
                "Acvila mica", 2300, "Vanatoare", 7.2, true);

        Papagal pap1 = new Papagal("Kiki", 3, 1, 0.4, true, "Curbat", "Verde", "Scorbura",
                "Papagal gri african", true, 100, "Gri", true);
        Papagal pap2 = new Papagal("Rio", 5, 1.2, 0.5, true, "Curbat", "Albastru", "Copac",
                "Ara albastra", true, 50, "Albastru", true);
        Papagal pap3 = new Papagal("Coco", 2, 0.8, 0.3, true, "Curbat", "Verde", "Scorbura",
                "Perus", true, 30, "Verde", true);
        Papagal pap4 = new Papagal("Lola", 4, 1.1, 0.45, true, "Curbat", "Galben", "Copac",
                "Nimfa", true, 40, "Galben", true);
        Papagal pap5 = new Papagal("Paco", 6, 1.5, 0.6, true, "Curbat", "Rosu", "Scorbura",
                "Ara rosie", true, 60, "Rosu", true);
        Papagal pap6 = new Papagal("Mango", 3, 0.9, 0.35, true, "Curbat", "Verde", "Copac",
                "Papagal amazonian", true, 70, "Verde", true);
        Papagal pap7 = new Papagal("Kiwi", 1, 0.5, 0.25, true, "Curbat", "Albastru", "Scorbura",
                "Perus australian", true, 20, "Albastru", true);
        Papagal pap8 = new Papagal("Sunny", 7, 1.4, 0.55, true, "Curbat", "Galben", "Copac",
                "Cacadu", true, 45, "Galben", true);
        Papagal pap9 = new Papagal("Rico", 5, 1.3, 0.5, true, "Curbat", "Rosu", "Scorbura",
                "Ara verde", true, 55, "Rosu", true);
        Papagal pap10 = new Papagal("Pufi", 2, 0.7, 0.3, true, "Curbat", "Verde", "Copac",
                "Papagal mic", true, 25, "Verde", true);

        Object[] vulturi = {
                v1, v2, v3, v4, v5,
                v6, v7, v8, v9, v10
        };

        Object[] papagali = {
                pap1, pap2, pap3, pap4, pap5,
                pap6, pap7, pap8, pap9, pap10
        };

        System.out.println("\n========== VULTURI ==========");
        for (Object vultur : vulturi) {
            System.out.println(vultur);
        }

        System.out.println("\n========== PAPAGALI ==========");
        for (Object papagal : papagali) {
            System.out.println(papagal);
        }

        afiseazaVulturiDupaConditii(vulturi);
        afiseazaPapagaliDupaConditii(papagali);

        //contributie Tema 40 (mamifer, cal , delfin)
        Cal c1 = new Cal("Fulger", 6, 480, "Scurta", true, true, "Ferma", 340, "Pur Sange Arab", 65.0, true, "Echitatie", 1.55);
        Cal c2 = new Cal("Balerina", 5, 430, "Scurta", true, true, "Herghelie", 338, "Lipitan", 52.0, true, "Dresaj", 1.60);
        Cal c3 = new Cal("Troian", 8, 520, "Scurta", true, true, "Pasune", 345, "Friesian", 48.0, true, "Atelaj", 1.68);
        Cal c4 = new Cal("Spirit", 4, 410, "Deasa", true, true, "Campie", 336, "Mustang", 60.0, false, "Liber", 1.50);
        Cal c5 = new Cal("Viforul", 7, 495, "Scurta", true, true, "Ferma", 342, "Quarter Horse", 70.0, true, "Alergari", 1.58);
        Cal c6 = new Cal("Luna", 3, 390, "Moale", true, true, "Herghelie", 335, "Andaluz", 50.0, false, "Agrement", 1.56);
        Cal c7 = new Cal("Atlas", 10, 600, "Scurta", true, true, "Ferma", 346, "Shire", 42.0, true, "Tractiune", 1.80);
        Cal c8 = new Cal("Zefir", 5, 460, "Scurta", true, true, "Pasune", 339, "Trakehner", 58.0, true, "Sarituri", 1.65);
        Cal c9 = new Cal("Noroc", 9, 470, "Scurta", true, true, "Ferma", 341, "Hanoverian", 56.0, true, "Dresaj", 1.67);
        Cal c10 = new Cal("Cometa", 4, 425, "Scurta", true, true, "Herghelie", 337, "Akhal-Teke", 62.0, true, "Anduranta", 1.57);

        Delfin d1 = new Delfin("Flipper", 7, 175, "Fara blana", true, true, "Ocean", 365, "Delfin cu bot gros", 35.0, 8, "Ape costiere", true);
        Delfin d2 = new Delfin("Aurelia", 5, 140, "Fara blana", true, true, "Ocean", 350, "Delfin comun", 40.0, 6, "Largul marii", true);
        Delfin d3 = new Delfin("Nautilus", 11, 210, "Fara blana", true, true, "Ocean", 370, "Delfin cu bot gros", 32.0, 10, "Golfuri si estuare", true);
        Delfin d4 = new Delfin("Sirena", 4, 120, "Fara blana", true, true, "Ocean", 345, "Delfin patat", 38.0, 5, "Ape tropicale", true);
        Delfin d5 = new Delfin("Orion", 8, 190, "Fara blana", true, true, "Ocean", 360, "Delfin spinner", 36.0, 7, "Ape calde", true);
        Delfin d6 = new Delfin("Coral", 6, 155, "Fara blana", true, true, "Ocean", 355, "Delfin comun", 39.0, 7, "Largul marii", true);
        Delfin d7 = new Delfin("Poseidon", 12, 230, "Fara blana", true, true, "Ocean", 375, "Delfin cu bot gros", 30.0, 12, "Ape costiere", true);
        Delfin d8 = new Delfin("Perla", 3, 110, "Fara blana", true, true, "Ocean", 340, "Delfin Hector", 25.0, 4, "Ape putin adanci", true);
        Delfin d9 = new Delfin("Triton", 9, 200, "Fara blana", true, true, "Ocean", 368, "Delfin cu dinti ascutiti", 34.0, 9, "Ape adanci", true);
        Delfin d10 = new Delfin("Marea", 5, 150, "Fara blana", true, true, "Ocean", 352, "Delfin patat", 37.0, 6, "Ape tropicale", true);

        Object[] cai = {
                c1, c2, c3, c4, c5,
                c6, c7, c8, c9, c10
        };

        Object[] delfini = {
                d1, d2, d3, d4, d5,
                d6, d7, d8, d9, d10
        };

        System.out.println("\n========== CAI ==========");

        for (Object cal : cai) {
            System.out.println(cal);
        }

        System.out.println("\n========== DELFINI ==========");

        for (Object delfin : delfini) {
            System.out.println(delfin);
        }
        afiseazaCaiDupaConditii(cai);
        afiseazaDelfiniDupaConditii(delfini);


// TEMA 41 - ANIMAL SALBATIC, TIGRU SI LEU

        AnimalSalbatic a1 = new AnimalSalbatic("Lup", 5, 45, "Padure", "Europa", "Carnivor", true, 7);
        AnimalSalbatic a2 = new AnimalSalbatic("Urs", 8, 250, "Padure", "Europa", "Omnivor", true, 8);
        AnimalSalbatic a3 = new AnimalSalbatic("Vulpe", 4, 8, "Padure", "Europa", "Omnivor", false, 3);
        AnimalSalbatic a4 = new AnimalSalbatic("Elefant", 12, 4000, "Savana", "Africa", "Erbivor", true, 5);
        AnimalSalbatic a5 = new AnimalSalbatic("Hiena", 6, 70, "Savana", "Africa", "Carnivor", false, 6);
        AnimalSalbatic a6 = new AnimalSalbatic("Zebra", 7, 350, "Savana", "Africa", "Erbivor", false, 4);
        AnimalSalbatic a7 = new AnimalSalbatic("Pantera", 5, 90, "Jungla", "Asia", "Carnivor", true, 8);
        AnimalSalbatic a8 = new AnimalSalbatic("Maimuta", 3, 25, "Jungla", "Asia", "Omnivor", false, 3);
        AnimalSalbatic a9 = new AnimalSalbatic("Rinocer", 10, 1800, "Savana", "Africa", "Erbivor", true, 7);
        AnimalSalbatic a10 = new AnimalSalbatic("Cerb", 6, 150, "Padure", "Europa", "Erbivor", false, 2);

        Object[] animaleSalbatice = {
                a1, a2, a3, a4, a5,
                a6, a7, a8, a9, a10
        };

        System.out.println("\n ANIMALE SALBATICE ");

        for (Object animalSalbatic : animaleSalbatice) {
            System.out.println(animalSalbatic);
        }

        Tigru t1 = new Tigru("Sheru", 6, 220, "Jungla", "Asia", "Carnivor", true, 9, "Bengalez", "Dungi negre", 65, 220, true);
        Tigru t2 = new Tigru("Raja", 5, 210, "Jungla", "Asia", "Carnivor", true, 9, "Siberian", "Dungi late", 60, 230, true);
        Tigru t3 = new Tigru("Khan", 7, 250, "Padure", "Asia", "Carnivor", true, 10, "Bengalez", "Dungi dese", 62, 225, true);
        Tigru t4 = new Tigru("Simba", 4, 190, "Jungla", "Asia", "Carnivor", false, 8, "Malayan", "Dungi fine", 58, 180, true);
        Tigru t5 = new Tigru("Thor", 8, 260, "Padure", "Asia", "Carnivor", true, 10, "Siberian", "Dungi negre", 67, 240, true);
        Tigru t6 = new Tigru("Max", 5, 215, "Jungla", "Asia", "Carnivor", true, 9, "Indochinez", "Dungi rare", 61, 210, true);
        Tigru t7 = new Tigru("Leo", 6, 225, "Padure", "Asia", "Carnivor", true, 9, "Bengalez", "Dungi fine", 63, 218, true);
        Tigru t8 = new Tigru("Rocky", 4, 200, "Jungla", "Asia", "Carnivor", false, 8, "Malayan", "Dungi negre", 59, 195, true);
        Tigru t9 = new Tigru("Hunter", 7, 245, "Padure", "Asia", "Carnivor", true, 10, "Siberian", "Dungi dese", 66, 235, true);
        Tigru t10 = new Tigru("Blaze", 5, 205, "Jungla", "Asia", "Carnivor", true, 8, "Bengalez", "Dungi late", 60, 205, true);

        Object[] tigri = {
                t1, t2, t3, t4, t5,
                t6, t7, t8, t9, t10
        };

        System.out.println("\n TIGRI ");

        for (Object tigru : tigri) {
            System.out.println(tigru);
        }

        Leu l1 = new Leu("Simba", 6, 190, "Savana", "Africa", "Carnivor", true, 8, "African", "Bogata", true, 190, 120);
        Leu l2 = new Leu("Mufasa", 9, 220, "Savana", "Africa", "Carnivor", true, 9, "African", "Foarte bogata", true, 220, 150);
        Leu l3 = new Leu("Scar", 8, 200, "Savana", "Africa", "Carnivor", false, 8, "African", "Inchisa", true, 200, 130);
        Leu l4 = new Leu("Alex", 5, 180, "Savana", "Africa", "Carnivor", true, 7, "African", "Scurta", true, 180, 110);
        Leu l5 = new Leu("Cezar", 7, 205, "Savana", "Africa", "Carnivor", true, 9, "Asiatic", "Bogata", false, 205, 140);
        Leu l6 = new Leu("Rex", 6, 195, "Savana", "Africa", "Carnivor", true, 8, "African", "Aurie", true, 195, 125);
        Leu l7 = new Leu("Nero", 10, 230, "Savana", "Africa", "Carnivor", true, 10, "African", "Neagra", true, 230, 170);
        Leu l8 = new Leu("Apollo", 4, 175, "Savana", "Africa", "Carnivor", false, 7, "Asiatic", "Scurta", false, 175, 100);
        Leu l9 = new Leu("Zeus", 8, 215, "Savana", "Africa", "Carnivor", true, 9, "African", "Bogata", true, 215, 145);
        Leu l10 = new Leu("Titan", 7, 210, "Savana", "Africa", "Carnivor", true, 9, "African", "Aurie", true, 210, 135);

        Object[] lei = {
                l1, l2, l3, l4, l5,
                l6, l7, l8, l9, l10
        };

        System.out.println("\n LEI ");

        for (Object leu : lei) {
            System.out.println(leu);
        }
        afiseazaTigriDupaConditii(tigri);
        afiseazaLeiDupaConditii(lei);
    }

    //40
    private static void afiseazaCaiDupaConditii(Object[] cai) {
        System.out.print("\nIntrodu rasa cautata pentru Cal (ex. Lipitan, Pur Sange Arab): ");
        String rasaCautata = scanner.nextLine().trim();

        System.out.print("Introdu viteza maxima minima (ex. 55.0): ");
        double vitezaMinima = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

        System.out.println("\n========== CAI CARE SATISFAC AMBELE CONDITII ==========");
        int gasiti = 0;

        for (Object obj : cai) {
            if (obj instanceof Cal cal) {
                boolean conditie1 = cal.getRasa() != null
                        && cal.getRasa().equalsIgnoreCase(rasaCautata);
                boolean conditie2 = cal.getVitezaMaxima() >= vitezaMinima;

                if (conditie1 && conditie2) {
                    System.out.println(cal);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu s-a gasit niciun cal care sa indeplineasca ambele conditii.");
        }
    }

    private static void afiseazaDelfiniDupaConditii(Object[] delfini) {
        System.out.print("\nIntrodu habitatul marin cautat pentru Delfin (ex. Ape costiere): ");
        String habitatCautat = scanner.nextLine().trim();

        System.out.print("Introdu durata minima de scufundare in minute (ex. 7): ");
        int durataMinima = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("\n========== DELFINI CARE SATISFAC AMBELE CONDITII ==========");
        int gasiti = 0;

        for (Object obj : delfini) {
            if (obj instanceof Delfin delfin) {
                boolean conditie1 = delfin.getTipHabitatMarin() != null
                        && delfin.getTipHabitatMarin().equalsIgnoreCase(habitatCautat);
                boolean conditie2 = delfin.getDurataScufundareMinute() >= durataMinima;

                if (conditie1 && conditie2) {
                    System.out.println(delfin);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu s-a gasit niciun delfin care sa indeplineasca ambele conditii.");
        }
    }

    //37
    private static void afiseazaMamifereDupaConditii(Object[] mamifere) {
        System.out.print("\nIntrodu habitatul cautat pentru Mamifer: ");
        String habitatCautat = scanner.nextLine().trim();

        System.out.print("Introdu greutatea minima (kg): ");
        double greutateMinima = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.')
        );

        System.out.println("\n========== MAMIFERE CARE SATISFAC AMBELE CONDITII ==========");
        int gasite = 0;

        for (Object obj : mamifere) {
            if (obj instanceof Mamifer mamifer) {
                boolean conditie1 = mamifer.getHabitat() != null
                        && mamifer.getHabitat().equalsIgnoreCase(habitatCautat);
                boolean conditie2 = mamifer.getGreutate() >= greutateMinima;

                if (conditie1 && conditie2) {
                    System.out.println(mamifer);
                    gasite++;
                }
            }
        }

        if (gasite == 0) {
            System.out.println("Nu s-a gasit niciun mamifer care sa indeplineasca ambele conditii.");
        }
    }

    private static void afiseazaPasariDupaConditii(Object[] pasari) {
        System.out.print("\nPoate zbura pasarea? (da/nu): ");
        String raspunsZbor = scanner.nextLine().trim();

        while (!raspunsZbor.equalsIgnoreCase("da") && !raspunsZbor.equalsIgnoreCase("nu")) {
            System.out.print("Introdu doar 'da' sau 'nu': ");
            raspunsZbor = scanner.nextLine().trim();
        }
        boolean poateZburaCautat = raspunsZbor.equalsIgnoreCase("da");

        System.out.print("Introdu anvergura minima a aripilor (metri): ");
        double anverguraMinima = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.')
        );

        System.out.println("\n========== PASARI CARE SATISFAC AMBELE CONDITII ==========");
        int gasite = 0;

        for (Object obj : pasari) {
            if (obj instanceof Pasare pasare) {
                boolean conditie1 = pasare.isPoateZbura() == poateZburaCautat;
                boolean conditie2 = pasare.getAnverguraAripi() >= anverguraMinima;

                if (conditie1 && conditie2) {
                    System.out.println(pasare);
                    gasite++;
                }
            }
        }

        if (gasite == 0) {
            System.out.println("Nu s-a gasit nicio pasare care sa indeplineasca ambele conditii.");
        }
    }

    //tema 39 16.12.2026
    private static void afiseazaVulturiDupaConditii(Object[] vulturi) {
        System.out.print("Introdu specia cautata: ");
        String specieCautata = scanner.nextLine().trim();

        System.out.print("Introdu altitudinea minima de zbor: ");
        double altitudineMinima = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.'));

        int gasiti = 0;

        for (Object obj : vulturi) {
            if (obj instanceof Vultur vultur) {

                boolean conditie1 = vultur.getSpecie().equalsIgnoreCase(specieCautata);
                boolean conditie2 = vultur.getAltitudineMaximaZbor() >= altitudineMinima;

                if (conditie1 && conditie2) {
                    System.out.println(vultur);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu s-a gasit niciun vultur.");
        }
    }

    private static void afiseazaPapagaliDupaConditii(Object[] papagali) {
        System.out.print("Introdu culoarea principala cautata: ");
        String culoareCautata = scanner.nextLine().trim();

        System.out.print("Introdu vocabularul aproximativ minim: ");
        int vocabularMinim = Integer.parseInt(scanner.nextLine().trim());

        int gasiti = 0;

        for (Object obj : papagali) {
            if (obj instanceof Papagal papagal) {

                boolean conditie1 = papagal.getCuloarePrincipala().equalsIgnoreCase(culoareCautata);
                boolean conditie2 = papagal.getVocabularAproximativ() >= vocabularMinim;

                if (conditie1 && conditie2) {
                    System.out.println(papagal);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu s-a gasit niciun papagal.");
        }
    }

    //38
    private static void afiseazaPisiciDupaConditii(Object[] pisici) {

        System.out.print("Introdu culoarea cautata: ");
        String culoareCautata = scanner.nextLine().trim();

        System.out.print("Introdu varsta minima: ");
        int varstaMinima = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("\n===== PISICI CARE INDEPLINESC CONDITIILE =====");

        int gasite = 0;

        for (Object obj : pisici) {

            if (obj instanceof Pisica pisica) {

                boolean conditie1 = pisica.getCuloare() != null
                        && pisica.getCuloare().equalsIgnoreCase(culoareCautata);

                boolean conditie2 = pisica.getVarsta() >= varstaMinima;

                if (conditie1 && conditie2) {
                    System.out.println(pisica);
                    gasite++;
                }
            }
        }

        if (gasite == 0) {
            System.out.println("Nu exista pisici care sa indeplineasca ambele conditii.");
        }
    }
    private static void afiseazaCainiDupaConditii(Object[] caini) {

        System.out.print("Introdu rasa cautata: ");
        String rasaCautata = scanner.nextLine().trim();

        System.out.print("Introdu greutatea minima (kg): ");
        double greutateMinima = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.')
        );

        System.out.println("\n===== CAINI CARE INDEPLINESC CONDITIILE =====");

        int gasiti = 0;

        for (Object obj : caini) {

            if (obj instanceof Caine caine) {

                boolean conditie1 = caine.getRasa() != null
                        && caine.getRasa().equalsIgnoreCase(rasaCautata);

                boolean conditie2 = caine.getGreutate() >= greutateMinima;

                if (conditie1 && conditie2) {
                    System.out.println(caine);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu exista caini care sa indeplineasca ambele conditii.");
        }
    }

    //41
    private static void afiseazaTigriDupaConditii(Object[] tigri) {

        System.out.print("\nIntrodu subspecia cautata: ");
        String subspecieCautata = scanner.nextLine().trim();

        System.out.print("Introdu viteza minima: ");
        double vitezaMinima = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.')
        );

        System.out.println("\n===== TIGRI CARE INDEPLINESC CONDITIILE =====");

        int gasiti = 0;

        for (Object obj : tigri) {

            if (obj instanceof Tigru tigru) {

                boolean conditie1 = tigru.getSubspecie() != null
                        && tigru.getSubspecie().equalsIgnoreCase(subspecieCautata);

                boolean conditie2 = tigru.getVitezaMaxima() >= vitezaMinima;

                if (conditie1 && conditie2) {
                    System.out.println(tigru);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu exista tigri care sa indeplineasca ambele conditii.");
        }
    }

    private static void afiseazaLeiDupaConditii(Object[] lei) {

        System.out.print("\nIntrodu subspecia cautata: ");
        String subspecieCautata = scanner.nextLine().trim();

        System.out.print("Introdu dimensiunea minima a teritoriului (km2): ");
        double teritoriuMinim = Double.parseDouble(
                scanner.nextLine().trim().replace(',', '.')
        );

        System.out.println("\n===== LEI CARE INDEPLINESC CONDITIILE =====");

        int gasiti = 0;

        for (Object obj : lei) {

            if (obj instanceof Leu leu) {

                boolean conditie1 = leu.getSubspecie() != null
                        && leu.getSubspecie().equalsIgnoreCase(subspecieCautata);

                boolean conditie2 = leu.getMarimeTeritoriuKm2() >= teritoriuMinim;

                if (conditie1 && conditie2) {
                    System.out.println(leu);
                    gasiti++;
                }
            }
        }

        if (gasiti == 0) {
            System.out.println("Nu exista lei care sa indeplineasca ambele conditii.");
        }
    }


}