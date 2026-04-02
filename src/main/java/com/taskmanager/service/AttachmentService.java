package com.taskmanager.service;

import com.taskmanager.model.Attachment;
import com.taskmanager.repository.AttachmentRepository;
import org.springframework.stereotype.Service;

@Service
public class AttachmentService {
    private final AttachmentRepository attachmentRepository;

    public AttachmentService(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    public Attachment addAttachment(Attachment attachment) {
        return attachmentRepository.save(attachment);
    }
}
