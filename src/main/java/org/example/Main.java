package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Book Book = new Book();
        Book.title = "NoName";
        Book.author = "NoAuthor";
        Book.pages = 3;

        Book.readPage();
    }
}
