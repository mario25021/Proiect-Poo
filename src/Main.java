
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
    }
}
