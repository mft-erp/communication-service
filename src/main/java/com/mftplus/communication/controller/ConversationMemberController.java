package com.mftplus.communication.controller;

import com.mftplus.communication.model.ConversationMember;
import com.mftplus.communication.service.ConversationMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/conversation-members")
public class ConversationMemberController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final ConversationMemberService conversationMemberService;

    public ConversationMemberController(ConversationMemberService conversationMemberService) {
        this.conversationMemberService = conversationMemberService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * افزودن یک عضو جدید به مکالمه
     */
    @PostMapping
    public ResponseEntity<ConversationMember> createConversationMember(@RequestBody ConversationMember conversationMember) {
        ConversationMember savedMember = conversationMemberService.save(conversationMember);
        return new ResponseEntity<>(savedMember, HttpStatus.CREATED);
    }

    /**
     * حذف یک عضو از مکالمه با شناسه عضویت
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConversationMember(@PathVariable UUID id) {
        conversationMemberService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام اعضای ثبت‌شده در سیستم
     */
    @GetMapping
    public ResponseEntity<List<ConversationMember>> getAllConversationMembers() {
        List<ConversationMember> members = conversationMemberService.findAll();
        return ResponseEntity.ok(members);
    }

    /**
     * دریافت جزئیات یک عضویت با شناسه
     */
    @GetMapping("/{id}")
    public ResponseEntity<ConversationMember> getConversationMemberById(@PathVariable UUID id) {
        ConversationMember member = conversationMemberService.findById(id);
        return ResponseEntity.ok(member);
    }

    /**
     * بررسی اینکه آیا یک کاربر مشخص عضو یک مکالمه خاص است یا خیر (خروجی true یا false)
     */
    @GetMapping("/conversation/{conversationId}/user/{userId}/exists")
    public ResponseEntity<Boolean> checkMembership(
            @PathVariable UUID conversationId,
            @PathVariable UUID userId) {
        boolean exists = conversationMemberService.existsConversation_IdAndUserId(conversationId, userId);
        return ResponseEntity.ok(exists);
    }

    /**
     * دریافت تمام اعضای عضو یک مکالمه (گروه یا چت)
     */
    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<List<ConversationMember>> getMembersByConversationId(@PathVariable UUID conversationId) {
        List<ConversationMember> members = conversationMemberService.findByConversation_Id(conversationId);
        return ResponseEntity.ok(members);
    }

    /**
     * دریافت تمام مکالمه‌هایی که یک کاربر خاص در آن‌ها عضویت دارد
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ConversationMember>> getMembersByUserId(@PathVariable UUID userId) {
        List<ConversationMember> members = conversationMemberService.findByUserId(userId);
        return ResponseEntity.ok(members);
    }
}