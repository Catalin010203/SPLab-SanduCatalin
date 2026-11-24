package ro.uvt.observer;

import ro.uvt.Models.Book;

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void add(Book book);
}