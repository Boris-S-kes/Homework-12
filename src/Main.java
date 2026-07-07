public class Main {
    public static void main(String[] args) {


        Author author1 = new Author("Лев", " Толстой");
        Author author2 = new Author("Михаил", " Булгаков ");

        Book book1 = new Book("«Война и мир", author1, 1863);
        Book book2 = new Book("Мастер и Маргарита", author2, 1966);

        System.out.println("Книга1" + book1.getTitle() + "(" + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getSurName() + ")" + ",Год" + book1.getPublicationYear());
        System.out.println("Книга2" + book2.getTitle() + "(" + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getSurName() + ")" + "Год" + book2.getPublicationYear());

        book2.setPublicationYear(2022);
        System.out.println(" Новый год публикации книги2" + book2.getTitle() + "=" + book2.getPublicationYear());
    }

    }

