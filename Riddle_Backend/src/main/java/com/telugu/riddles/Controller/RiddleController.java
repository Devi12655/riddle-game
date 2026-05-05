package com.telugu.riddles.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telugu.riddles.model.RiddleData;
import com.telugu.riddles.model.UserAnswer;
import com.telugu.riddles.service.RiddleService;
@CrossOrigin
@RestController
public class RiddleController {
    @Autowired
    private RiddleService service;
   @GetMapping("/riddle/{id}")
   public RiddleData show(@PathVariable int id){
   return service.show(id);

   }
   @PostMapping("/answer/{id}")
   public String submit(@PathVariable int id,@RequestBody UserAnswer s){
    return service.submit(id,s);
   }
}