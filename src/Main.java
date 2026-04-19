public class Main {
    public static void main(String[] args) {
        Author pushkin = new Author("Александр", "Пушкин");
        Book book = new Book("Евгений Онегин", pushkin, 1833);
        Author chaldin = new Author("Роберт", "Чалдин");
        Book book1 = new Book("Психология влияния", chaldin, 1993);
        book1.setYearOfPublication(2000);
        System.out.println(book);
        System.out.println(book1);
    }
}