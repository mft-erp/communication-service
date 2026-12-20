package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketHistoryNotFoundException;
import com.mftplus.communication.model.TicketHistory;
import com.mftplus.communication.repository.TicketHistoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class TicketHistoryService {

    private final TicketHistoryRepository repository;

    public TicketHistoryService(TicketHistoryRepository repository) {
        this.repository = repository;
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    public TicketHistory findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketHistoryNotFoundException(id));
    }

    public List<TicketHistory> findAll() {
        return repository.findAll();
    }

    public Page<TicketHistory> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<TicketHistory> findByTicketId(UUID ticketId) {
        return repository.findAllByTicket_IdOrderByOccurredAtAsc(ticketId);
    }

    public List<TicketHistory> findByActorUserId(UUID actorUserId) {
        return repository.findByActorUserId(actorUserId);
    }

    // ==================== متدهای ثبت (Create) ====================

    @Transactional
    public TicketHistory save(TicketHistory ticketHistory) {
        return repository.save(ticketHistory);
    }

    @Transactional
    public List<TicketHistory> saveAll(List<TicketHistory> ticketHistories) {
        return repository.saveAll(ticketHistories);
    }

    // ==================== متدهای به‌روزرسانی (Update) ====================

    @Transactional
    public TicketHistory update(UUID id, TicketHistory updatedHistory) {
        TicketHistory existingHistory = findById(id);

        existingHistory.setAction(updatedHistory.getAction());
        existingHistory.setDescription(updatedHistory.getDescription());

        return repository.save(existingHistory);
    }

    @Transactional
    public List<TicketHistory> updateAll(List<TicketHistory> ticketHistories) {
        return repository.saveAll(ticketHistories);
    }

    // ==================== متدهای حذف (Delete) ====================

    @Transactional
    public void deleteById(UUID id) {
        if (!repository.existsById(id)) {
            throw new TicketHistoryNotFoundException(id);
        }

        repository.deleteById(id);
    }

    @Transactional
    public void deleteAllById(List<UUID> ids) {
        repository.deleteAllById(ids);
    }
}