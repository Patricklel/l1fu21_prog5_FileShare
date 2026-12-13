package com.l1fu21.fileshare.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(
    name = "file_shares",
    uniqueConstraints = @UniqueConstraint(columnNames = {"file_id", "shared_with_user_id"})
)
public class FileShare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "file_id", nullable = false)
    private FileItem file;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shared_with_user_id", nullable = false)
    private User sharedWith;

    @Column(name = "shared_at", nullable = false)
    private LocalDateTime sharedAt;

    public FileShare() {
    }

    public FileShare(FileItem file, User sharedWith) {
        this.file = file;
        this.sharedWith = sharedWith;
        this.sharedAt = LocalDateTime.now();
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FileItem getFile() {
        return this.file;
    }

    public void setFile(FileItem file) {
        this.file = file;
    }

    public User getSharedWith() {
        return this.sharedWith;
    }

    public void setSharedWith(User sharedWith) {
        this.sharedWith = sharedWith;
    }

    public LocalDateTime getSharedAt() {
        return this.sharedAt;
    }

    public void setSharedAt(LocalDateTime sharedAt) {
        this.sharedAt = sharedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) return false;
        FileShare fileShare = (FileShare) o;
        return Objects.equals(this.id, fileShare.id) && Objects.equals(this.sharedAt, fileShare.sharedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.sharedAt);
    }
}
