package com.bai02.controller;

import com.bai02.model.Loan;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private List<Loan> loans = new ArrayList<>();

    public LoanController() {

        loans.add(
                new Loan(
                        1L,
                        1L,
                        "Nguyễn Văn A",
                        LocalDate.now(),
                        null
                )
        );
    }

    // GET /loans
    @GetMapping
    public List<Loan> getAllLoans() {

        return loans;
    }

    // GET /loans/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(
            @PathVariable Long id
    ) {

        for (Loan loan : loans) {

            if (loan.getId().equals(id)) {

                return ResponseEntity.ok(loan);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST /loans
    @PostMapping
    public ResponseEntity<Loan> createLoan(
            @RequestBody Loan loan
    ) {

        loan.setBorrowDate(LocalDate.now());

        loans.add(loan);

        return ResponseEntity
                .status(201)
                .body(loan);
    }

    // PATCH /loans/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<Loan> returnBook(
            @PathVariable Long id
    ) {

        for (Loan loan : loans) {

            if (loan.getId().equals(id)) {

                loan.setReturnDate(LocalDate.now());

                return ResponseEntity.ok(loan);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE /loans/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(
            @PathVariable Long id
    ) {

        for (Loan loan : loans) {

            if (loan.getId().equals(id)) {

                loans.remove(loan);

                return ResponseEntity
                        .noContent()
                        .build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}