import seasons.Season;

import java.util.Arrays;

public class App {
    static void main() {
        /* The Printable Interface */
//        Printable[] printables = {
//                new Book("Nineteen Eighty-Four"),
//                new Book("Ready Player One"),
//                new Magazine("Vogue"),
//                new Magazine("People")
//        };
//
//        for (Printable printable : printables) {
//            printable.print();
//        }
//
//        Magazine.printMagazines(printables);
//        Book.printBooks(printables);

        /* Seasons (enum) */
//        Season favoriteSeason = Season.SPRING;
//
//        favoriteSeason.name();
//        favoriteSeason.ordinal();
//        favoriteSeason.toString();
//
//        switchOnSeason(favoriteSeason);
//
//        for (Season season : Season.values()) {
//            System.out.println("seasons.Season name: " + season.name());
//            System.out.println("seasons.Season mean temperature: " + season.getMeanTemperature());
//            System.out.println("seasons.Season description: " + season.getDescription());
//        }
//
//        System.out.println(Arrays.toString(favoriteSeason.values()));
//        System.out.println(favoriteSeason.compareTo(Season.SUMMER));
//
//        System.out.println("Seasons.AUTUMN == Seasons.AUTUMN - " + (Season.AUTUMN == Season.AUTUMN));
//        System.out.println("Seasons.AUTUMN.equals(Seasons.AUTUMN) - " + (Season.AUTUMN.equals(Season.AUTUMN)));
//
//        System.out.println("Seasons.AUTUMN == Seasons.AUTUMN - " + (favoriteSeason == Season.AUTUMN));
//        System.out.println("Seasons.AUTUMN.equals(Seasons.AUTUMN) - " + (favoriteSeason.equals(Season.AUTUMN)));
//
//        System.out.println("favoriteSeason.getMeanTemperature(): " + favoriteSeason.getMeanTemperature());
//        System.out.println("favoriteSeason.getDescription(): " + favoriteSeason.getDescription());

        Clothes[] clothes = {
                new TShirt(ClothingSize.L, 24.99, "red"),
                new Pants(ClothingSize.M, 36.99, "green"),
                new Skirt(ClothingSize.S, 21.99, "grey"),
                new Tie(ClothingSize.XS, 16.99, "black"),
                new Tie(ClothingSize.XS, 13.99, "brown")
        };

        Atelier atelier = new Atelier(clothes);
        atelier.dressMan();
        atelier.dressWoman();
    }

    static void switchOnSeason(Season season) {
        String message = switch(season) {
            case WINTER -> "Winter";
            case SPRING -> "Spring";
            case SUMMER -> "Summer";
            case AUTUMN -> "Autumn";
        };

        System.out.println(message);
    }
}