public class WatchList {
    static void main() {
        // store show watch list of anime series
        String topPick = "naruto";
        String ogTitle = new String("One piece");

        System.out.println(topPick);
        System.out.println(ogTitle);

        System.out.println(topPick.toUpperCase());
        System.out.println(formatAnimeTtle(ogTitle));

        // arrays
        String[] watchList = {
                "Jujutssy Kaisen", "3 Idiots", "Your Name", "Demon Slayer"
        };
        String[] recommendedList = new String[3];

        System.out.println("Watch List: ");
        for(String anime : watchList) {
            System.out.println(anime + ", ");
        }
    }

    static String formatAnimeTtle(String animeTitle) {
        System.out.println("Before format: " + animeTitle);
        return animeTitle.toLowerCase();
    }
}
