package com.cfs.expencestrackerproject.controller;

import com.cfs.expencestrackerproject.entity.ExpencesTracker;
import com.cfs.expencestrackerproject.service.ExpencesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Expences")
public class ExpencesController {

    @Autowired
    private final ExpencesService expencesService;

    public ExpencesController(ExpencesService expencesService) {
        this.expencesService = expencesService;
    }

    @PostMapping
    public ExpencesTracker saveExpenses(@RequestBody ExpencesTracker expencesTracker){
        return expencesService.addExpenses(expencesTracker);
    }
    @GetMapping
    public List<ExpencesTracker> getAllExpences(){
        return expencesService.getAllExpences();
    }
    @PutMapping("/{id}")
    public ExpencesTracker updateExpences(@PathVariable Integer id,@RequestBody ExpencesTracker expencesTracker){
        return expencesService.updateExpenses(id,expencesTracker);
    }
    @DeleteMapping("{id}")
    public void DeleteById(@PathVariable Integer id){
        expencesService.deleteExpenses(id);
    }



}
