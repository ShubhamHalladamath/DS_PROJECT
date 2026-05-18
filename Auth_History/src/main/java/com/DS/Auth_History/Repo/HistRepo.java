package com.DS.Auth_History.Repo;

import com.DS.Auth_History.Entity.History;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistRepo extends JpaRepository<History,Long> {
    List<History> findByUserId(Long id);
}
