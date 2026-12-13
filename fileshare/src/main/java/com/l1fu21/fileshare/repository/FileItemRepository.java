package com.l1fu21.fileshare.repository;

import com.l1fu21.fileshare.entity.FileItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FileItemRepository extends JpaRepository<FileItem, Long> {

    @Query("""
        SELECT f.id AS id,
               f.title AS title,
               f.description AS description,
               f.fileName AS fileName,
               f.extension AS extension,
               f.fileSize AS fileSize,
               f.createdAt AS createdAt,
               o.id AS ownerId,
               o.username AS ownerUsername,
               o.email AS ownerEmail
        FROM FileItem f
        JOIN f.owner o
        WHERE o.id = :ownerId
        ORDER BY f.createdAt DESC
    """)
    List<FileSummaryProjection> findSummariesByOwnerId(@Param("ownerId") Long ownerId);

    @Query("""
        SELECT f.id AS id,
               f.title AS title,
               f.description AS description,
               f.fileName AS fileName,
               f.extension AS extension,
               f.fileSize AS fileSize,
               f.createdAt AS createdAt,
               o.id AS ownerId,
               o.username AS ownerUsername,
               o.email AS ownerEmail
        FROM FileItem f
        JOIN f.owner o
        WHERE (:fileName IS NULL OR :fileName = ''
               OR LOWER(f.fileName) LIKE LOWER(CONCAT('%', :fileName, '%'))
               OR LOWER(f.title) LIKE LOWER(CONCAT('%', :fileName, '%')))
          AND (:username IS NULL OR :username = ''
               OR LOWER(o.username) LIKE LOWER(CONCAT('%', :username, '%')))
        ORDER BY f.createdAt DESC
    """)
    List<FileSummaryProjection> searchAllFileSummaries(@Param("fileName") String fileName, @Param("username") String username);
}
