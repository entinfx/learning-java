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
        Season favoriteSeason = Season.SPRING;

        favoriteSeason.name();
        favoriteSeason.ordinal();
        favoriteSeason.toString();

        switchOnSeason(favoriteSeason);

        for (Season season : Season.values()) {
            System.out.println("Season name: " + season.name());
            System.out.println("Season mean temperature: " + season.getMeanTemperature());
            System.out.println("Season description: " + season.getDescription());
        }

        System.out.println(Arrays.toString(favoriteSeason.values()));
        System.out.println(favoriteSeason.compareTo(Season.SUMMER));

        System.out.println("Seasons.AUTUMN == Seasons.AUTUMN - " + (Season.AUTUMN == Season.AUTUMN));
        System.out.println("Seasons.AUTUMN.equals(Seasons.AUTUMN) - " + (Season.AUTUMN.equals(Season.AUTUMN)));

        System.out.println("Seasons.AUTUMN == Seasons.AUTUMN - " + (favoriteSeason == Season.AUTUMN));
        System.out.println("Seasons.AUTUMN.equals(Seasons.AUTUMN) - " + (favoriteSeason.equals(Season.AUTUMN)));

        System.out.println("favoriteSeason.getMeanTemperature(): " + favoriteSeason.getMeanTemperature());
        System.out.println("favoriteSeason.getDescription(): " + favoriteSeason.getDescription());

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