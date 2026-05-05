package com.telugu.riddles.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telugu.riddles.model.RiddleData;
@Repository
public interface RiddleRepo extends JpaRepository<RiddleData,Integer> {
    
}
