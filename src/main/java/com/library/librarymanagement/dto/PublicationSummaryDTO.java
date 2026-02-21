package com.library.librarymanagement.dto;

public class PublicationSummaryDTO {
    private String publication;
    private long totalBooks;
    private int totalAvailableCopies;

    public PublicationSummaryDTO(String publication, long totalBooks, int totalAvailableCopies) {
        this.publication = publication;
        this.totalBooks = totalBooks;
        this.totalAvailableCopies = totalAvailableCopies;
    }

    public String getPublication() {
        return publication;
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public int getTotalAvailableCopies() {
        return totalAvailableCopies;
    }
}
