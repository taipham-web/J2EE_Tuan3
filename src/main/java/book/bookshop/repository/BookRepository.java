package book.bookshop.repository;

import book.bookshop.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // JpaRepository provides all basic CRUD operations
    // You can add custom query methods here if needed
}
