package com.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskmanager.model.Attachment;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
}
