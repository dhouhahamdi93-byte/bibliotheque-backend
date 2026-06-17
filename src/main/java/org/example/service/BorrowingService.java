package org.example.service;

import org.example.entity.Borrowing;
import org.example.repository.BorrowingRepository;
import org.example.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BorrowingService {

    private final BorrowingRepository repository;

    public BorrowingService(BorrowingRepository repository) {
        this.repository = repository;
    }

    public List<Borrowing> getAllBorrowings() {
        return repository.findAll();
    }

    public Optional<Borrowing> getBorrowingById(Long id) {
        return repository.findById(id);
    }

    public Borrowing createBorrowing(Borrowing borrowing) {
        if (borrowing.getBook() == null || borrowing.getUser() == null) {
            throw new RuntimeException("Book and User must not be null");
        }
        return repository.save(borrowing);
    }

    public Borrowing updateBorrowing(Long id, Borrowing borrowingDetails) {
        Borrowing borrowing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrowing not found with id " + id));

        borrowing.setBorrowDate(borrowingDetails.getBorrowDate());
        borrowing.setReturnDate(borrowingDetails.getReturnDate());
        borrowing.setUser(borrowingDetails.getUser());
        borrowing.setBook(borrowingDetails.getBook());

        return repository.save(borrowing);
    }

    public void deleteBorrowing(Long id) {
        Borrowing borrowing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrowing not found with id " + id));

        repository.delete(borrowing);
    }
}