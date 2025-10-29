package com.example.library.service;

import com.example.library.exception.BusinessException;
import com.example.library.exception.NotFoundException;
import com.example.library.model.dto.borrowing.*;
import com.example.library.model.entity.*;
import com.example.library.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service @RequiredArgsConstructor
public class BookBorrowingService {
    private final BookBorrowingRepository borrowingRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public BorrowingResponse create(BorrowingCreateRequest req){
        Book book = bookRepository.findById(req.getBookId())
                .orElseThrow(() -> new NotFoundException("Kitap bulunamadı: " + req.getBookId()));
        Member member = memberRepository.findById(req.getMemberId())
                .orElseThrow(() -> new NotFoundException("Üye bulunamadı: " + req.getMemberId()));

        if(book.getStock() == null || book.getStock() < 1){
            throw new BusinessException("Stokta yeterli kitap yok. Ödünç verilemedi.");
        }

        book.setStock(book.getStock() - 1);

        BookBorrowing br = BookBorrowing.builder()
                .book(book)
                .member(member)
                .borrowDate(LocalDate.now())
                .dueDate(req.getDueDate())
                .build();

        borrowingRepository.save(br);
        return toResponse(br);
    }

    @Transactional
    public BorrowingResponse update(Long id, BorrowingUpdateRequest req){
        BookBorrowing br = borrowingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kayıt bulunamadı: " + id));

        if(req.getDueDate() != null){ br.setDueDate(req.getDueDate()); }
        if(req.getReturnDate() != null && br.getReturnDate() == null){
            br.setReturnDate(req.getReturnDate());
            Book book = br.getBook();
            book.setStock(book.getStock() + 1);
        }
        return toResponse(br);
    }

    private BorrowingResponse toResponse(BookBorrowing b){
        return BorrowingResponse.builder()
                .id(b.getId())
                .bookId(b.getBook().getId())
                .bookTitle(b.getBook().getTitle())
                .memberId(b.getMember().getId())
                .memberName(b.getMember().getFullName())
                .borrowDate(b.getBorrowDate())
                .dueDate(b.getDueDate())
                .returnDate(b.getReturnDate())
                .build();
    }
}
