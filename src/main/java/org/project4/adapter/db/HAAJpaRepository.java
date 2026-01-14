package org.project4.adapter.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HAAJpaRepository extends JpaRepository<BookEntity, Long> {
}