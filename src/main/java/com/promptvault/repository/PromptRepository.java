package com.promptvault.repository;

import com.promptvault.model.Prompt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PromptRepository extends JpaRepository<Prompt, Long> {

    List<Prompt> findByOrderByUpdatedAtDesc();

    List<Prompt> findByFavoriteTrueOrderByUpdatedAtDesc();
}
