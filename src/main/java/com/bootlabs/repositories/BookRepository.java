package com.bootlabs.repositories;

import com.bootlabs.entities.Author;
import com.bootlabs.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * <h2>BookRepository</h2>
 * Description: Spring Data repository for the {@link Book} entity.
 *
 * @author @bootteam
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Modifying
    @Query("UPDATE Book b SET b.deletedAt = :now WHERE b.author = :author AND b.deletedAt IS NULL")
    void softDeleteByAuthor(@Param("author") Author author, @Param("now") LocalDateTime now);
}
