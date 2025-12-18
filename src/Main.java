public class Main {
    public static void main(String[] args) {
        Author stephen = new Author("Stephen", "King");
        Author jack = new Author("Jack", "London");

        Book it = new Book("It", stephen, 1986);
        Book whiteFang = new Book("White Fang", jack, 1906);

        System.out.println("Изначальный год издания произведения: " + it.getYear());

        it.setYear(2017);

        System.out.println("Книга: " + it.getTitle() + ", автор: " + stephen.getName() + " " + stephen.getSurname() + ", год издания: " + it.getYear());
        System.out.println("Книга: " + whiteFang.getTitle() + ", автор: " + jack.getName() + " " + jack.getSurname() + ", год издания: " + whiteFang.getYear());
    }
}