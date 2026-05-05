package com.telugu.riddles.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telugu.riddles.model.RiddleData;
import com.telugu.riddles.model.UserAnswer;
import com.telugu.riddles.repository.*;

@Service
public class RiddleService {
    @Autowired
    private RiddleRepo repo;
    public RiddleData show(int id){
return repo.findById(id).orElse(null);
    }
    public String  submit(int id,UserAnswer s){
       String st=s.getAnswer(); 
       RiddleData r = repo.findById(id).orElse(null);
       if(r == null){
        return "Question not found";
    }
      String correct = r.getCorrectOption();

    if(correct.equalsIgnoreCase(st.trim())){
      return "Correct! 🎉";
    } else {
         return "Wrong 😢 Correct answer: " + correct;
    }
}
    }

