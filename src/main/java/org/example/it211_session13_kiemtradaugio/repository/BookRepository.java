package org.example.it211_session13_kiemtradaugio.repository;

import org.example.it211_session13_kiemtradaugio.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
