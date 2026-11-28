package com.inquisitivebuilder.Portfolio.message;
import java.time.Instant; import java.util.UUID; import jakarta.persistence.*;
@Entity @Table(name="messages") class ContactMessage { @Id UUID id=UUID.randomUUID(); String senderName; String senderEmail; String subject; @Column(columnDefinition="TEXT") String body; @Enumerated(EnumType.STRING) MessageStatus status=MessageStatus.NEW; Instant submittedAt=Instant.now(); Instant readAt; protected ContactMessage(){} ContactMessage(MessageRequest r){senderName=r.senderName();senderEmail=r.senderEmail();subject=r.subject();body=r.body();} }
