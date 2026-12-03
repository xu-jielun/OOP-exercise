import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        GameOffline game1 = new GameOffline(
                "G01",
                "Pixel Quest",
                100000,
                150
        );

        GameOnline game2 = new GameOnline(
                "G02",
                "Dragon Arena",
                50000,
                300
        );

        GameMobile game3 = new GameMobile(
                "G03",
                "Magic Farm",
                0,
                500
        );

        List<Game> games = new ArrayList<>();

        games.add(game1);
        games.add(game2);
        games.add(game3);

        double totalRevenue = 0;

        for (Game game : games) {
            game.inThongTin();
            game.choiGame();

            double revenue = game.tinhDoanhThu();
            System.out.println("Doanh thu: " + revenue + " VND");
            System.out.println();

            totalRevenue += revenue;
        }

        System.out.println(
                "Tong doanh thu: "
                + totalRevenue
                + " VND"
        );
    }
}