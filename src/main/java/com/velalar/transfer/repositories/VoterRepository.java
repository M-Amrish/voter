package com.velalar.transfer.repositories;

import com.velalar.transfer.models.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository  extends JpaRepository<Voter, String> {
}
