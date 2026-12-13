package com.l1fu21.fileshare.repository;

import com.l1fu21.fileshare.entity.FileItem;
import com.l1fu21.fileshare.entity.FileShare;
import com.l1fu21.fileshare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FileShareRepository extends JpaRepository<FileShare, Long> {
    List<FileShare> findAllByFileId(Long fileId);

    @Query("""
        SELECT s.id AS shareId,
               f.id AS fileId,
               f.title AS title,
               f.description AS description,
               f.fileName AS fileName,
               f.extension AS extension,
               f.fileSize AS fileSize,
               o.username AS ownerUsername,
               s.sharedAt AS sharedAt
        FROM FileShare s
        JOIN s.file f
        JOIN f.owner o
        WHERE s.sharedWith.id = :userId
        ORDER BY s.sharedAt DESC
    """)
    List<SharedFileProjection> findSharedSummariesForUser(@Param("userId") Long userId);

    boolean existsByFileAndSharedWith(FileItem file, User sharedWith);
    Optional<FileShare> findByFileAndSharedWith(FileItem file, User sharedWith);
    void deleteAllByFile(FileItem file);
}
