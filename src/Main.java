
public class Main {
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
    }
}
