package org.example.controller;

import org.example.entity.Borrowing;
import org.example.service.BorrowingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/borrowings")
@CrossOrigin(origins = "http://localhost:4200")
public class BorrowingController {

    private final BorrowingService service;

    public BorrowingController(BorrowingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Borrowing> getAllBorrowings() {
        return service.getAllBorrowings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrowing> getBorrowing(@PathVariable Long id) {
        return service.getBorrowingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Borrowing createBorrowing(@RequestBody Borrowing borrowing) {
        return service.createBorrowing(borrowing);
    }

    @PutMapping("/{id}")
    public Borrowing updateBorrowing(@PathVariable Long id, @RequestBody Borrowing borrowingDetails) {
        return service.updateBorrowing(id, borrowingDetails);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorrowing(@PathVariable Long id) {
        service.deleteBorrowing(id);
        return ResponseEntity.noContent().build();
    }
}