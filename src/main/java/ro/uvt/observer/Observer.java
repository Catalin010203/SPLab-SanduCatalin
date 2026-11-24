package ro.uvt.observer;

import ro.uvt.Models.Book;

public interface Observer {
    void update(Book book);
}