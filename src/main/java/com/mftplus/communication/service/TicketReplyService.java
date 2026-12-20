package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketReplyNotFoundException;
import com.mftplus.communication.model.TicketReply;
import com.mftplus.communication.repository.TicketReplyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class TicketReplyService {

    private final TicketReplyRepository repository;

    public TicketReplyService(TicketReplyRepository repository) {
        this.repository = repository;
    }

    // ==================== متدهای واکشی و جست‌وجو ====================

    public TicketReply findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketReplyNotFoundException(id));
    }

    public List<TicketReply> findAll() {
        return repository.findAll();
    }

    public Page<TicketReply> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<TicketReply> findByTicketId(UUID ticketId) {
        return repository.findByTicket_IdOrderByRepliedAtAsc(ticketId);
    }

    public List<TicketReply> findBySenderUserId(UUID senderUserId) {
        return repository.findBySenderUserId(senderUserId);
    }

    // ==================== متدهای ثبت (Create) ====================

    @Transactional
    public TicketReply save(TicketReply reply) {
        return repository.save(reply);
    }

    @Transactional
    public List<TicketReply> saveAll(List<TicketReply> replies) {
        return repository.saveAll(replies);
    }

    // ==================== متدهای به‌روزرسانی (Update) ====================

    @Transactional
    public TicketReply update(UUID id, TicketReply updatedReply) {
        TicketReply existingReply = findById(id);

        existingReply.setContent(updatedReply.getContent());

        return repository.save(existingReply);
    }

    @Transactional
    public List<TicketReply> updateAll(List<TicketReply> replies) {
        return repository.saveAll(replies);
    }

    // ==================== متدهای حذف (Delete) ====================

    @Transactional
    public void deleteById(UUID id) {
        if (!repository.existsById(id)) {
            throw new TicketReplyNotFoundException(id);
        }
        repository.deleteById(id);
    }

    @Transactional
    public void deleteAllById(List<UUID> ids) {
        repository.deleteAllById(ids);
    }
}