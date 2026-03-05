package com.actavio.actavio.auth.repo;

import com.actavio.actavio.auth.model.VarificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VarificationTokenRepo extends JpaRepository<VarificationToken, Long> {
}
