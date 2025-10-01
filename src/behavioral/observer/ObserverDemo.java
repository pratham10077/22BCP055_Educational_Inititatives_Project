package behavioral.observer;

public class ObserverDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        Observer channel1 = new NewsChannel("Global News");
        Observer channel2 = new NewsChannel("Daily Times");

        agency.addObserver(channel1);
        agency.addObserver(channel2);

        agency.publishNews("Heavy rains expected tomorrow.");
        agency.publishNews("Stock market hits record high!");
    }
}
