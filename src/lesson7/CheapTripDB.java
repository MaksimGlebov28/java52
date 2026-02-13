package lesson7;

public class CheapTripDB {
    private Tour[] tours = {
            new Tour("Турция", "Стамбул", "Самолет", 5, 100_000, 3,
                    "Все включено"),
            new Tour("Турция", "Анталия", "Самолет", 7, 150_000, 5,
                    "только завтрак"),
            new Tour("Египет", "Хургада", "Самолет", 14, 250_000, 5,
                    "Все включено"),
            new Tour("Египет", "Хургада", "Самолет", 10, 200_000, 5,
                    "Все включено"),
            new Tour("Египет", "Шарм-эль-шейх", "Самолет", 10, 150_000, 4,
                    "только завтрак"),
            new Tour("Испания", "Барселона", "Самолет", 6, 200_000, 3,
                    "только завтрак"),
            new Tour("Испания", "Аликанте", "Самолет", 7, 400_000, 5,
                    "Все включено")
    };

    public void searchByCountry(String country) {
        for (Tour tour : tours) {
            if (tour.getCountry().equalsIgnoreCase(country)) {
                System.out.println(tour);
            }
        }
    }

    public void searchByCity(String city) {
        for (Tour tour : tours) {
            if (tour.getCity().equalsIgnoreCase(city)) {
                System.out.println(tour);
            }
        }
    }

    public void searchByPrice(int from, int to) {
        for (Tour tour : tours) {
            int tourPrice = tour.getPrice();
            if (tourPrice >= from && tourPrice <= to) {
                System.out.println(tour);
            }
        }
    }

    public void searchByPriceAndStars(int from, int to, int numberStars) {
        for (Tour tour : tours) {
            int tourPrice = tour.getPrice();
            if (tourPrice >= from && tourPrice <= to && tour.getStars() == numberStars) {
                System.out.println(tour);
            }
        }
    }

    public void searchByAllTours() {
        for (Tour tour : tours) {
            System.out.println(tour);

        }
    }
}