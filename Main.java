public class Main {
    public static void main(String[] args) {
        Book TheWitcher = new Book(
                "Ведьмак",
                1986,
                "Анджей Сапковский",
                640
        );

        // Выводим информацию о книге
        System.out.println("Название: " + TheWitcher.getClass());
        System.out.println("Год выпуска: " + TheWitcher.getReleaseYear());
        System.out.println("Автор: " + TheWitcher.getAuthor());
        System.out.println("Количество страниц: " + TheWitcher.getPages());

        System.out.println("Является большой книгой: " + TheWitcher.isBig());

        System.out.println("Содержит слово 'Ведьмак': " + TheWitcher.matches("Ведьмак"));
        System.out.println("Содержит слово 'Анджей': " + TheWitcher.matches("Анджей"));

        System.out.println("Оценочная стоимость: " + TheWitcher.estimatePrice() + " рублей");
    }
}
