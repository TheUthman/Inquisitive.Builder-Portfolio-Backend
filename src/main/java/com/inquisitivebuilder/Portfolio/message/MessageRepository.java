package com.inquisitivebuilder.Portfolio.message;
import java.util.*; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
interface MessageRepository extends JpaRepository<ContactMessage,UUID>{Page<ContactMessage> findAllByOrderBySubmittedAtDesc(Pageable pageable);}
