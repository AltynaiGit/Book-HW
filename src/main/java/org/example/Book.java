package org.example;

public class Book {

    String title;
    String author;
    int pages;


    public void readPage() {
        System.out.println("Book is " + title + ". Author is " + author);
        while (pages > 0) {
            pages--;
            System.out.println("Прочитана страница. Осталось " + pages + " страниц");
        }

    }
}
