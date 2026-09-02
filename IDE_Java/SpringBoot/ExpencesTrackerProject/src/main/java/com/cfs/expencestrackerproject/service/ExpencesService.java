package com.cfs.expencestrackerproject.service;

import com.cfs.expencestrackerproject.entity.ExpencesTracker;

import java.util.List;

public interface ExpencesService {
    ExpencesTracker addExpenses(ExpencesTracker expences);
    ExpencesTracker updateExpenses(Integer id, ExpencesTracker expences);
    void deleteExpenses(Integer id);
    List<ExpencesTracker> getAllExpences();

}
