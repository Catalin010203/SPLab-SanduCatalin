
package ro.uvt.commands;

import ro.uvt.Models.Book;
import ro.uvt.observer.Subject;

public class CreateBookCommand implements Command<Book> {

    private final Subject allBooksSubject;
    private final CommandContext context;
    private final Book book;

    public CreateBookCommand(CommandContext context, Book book,  Subject allBooksSubject) {
        this.context = context;
        this.book = book;
        this.allBooksSubject = allBooksSubject;
    }

    @Override
    public Book execute() {
        book.setId(null);
        Book savedBook = context.getBooksRepository().save(book);
        allBooksSubject.add(savedBook);
        return savedBook;
    }
}
