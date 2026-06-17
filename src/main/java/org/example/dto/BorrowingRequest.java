package org.example.dto;

public class BorrowingRequest {
    private Long userId;
    private Long bookId;

    public BorrowingRequest() {}

    public BorrowingRequest(Long userId, Long bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
}