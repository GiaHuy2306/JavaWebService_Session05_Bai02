package com.bai02.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Loan {
    private Long id;
    private Long bookId;
    private String borrowerName;
    private LocalDate borrowDate;
    private LocalDate returnDate;
}
