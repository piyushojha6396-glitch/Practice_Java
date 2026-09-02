package com.cfs.expencestrackerproject.service;

import com.cfs.expencestrackerproject.entity.ExpencesTracker;
import com.cfs.expencestrackerproject.exception.ResourceNotFoundException;
import com.cfs.expencestrackerproject.repositary.ExpencesTrackerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ExpencesServiceImpl implements ExpencesService{

    @Autowired
    private final ExpencesTrackerRepository expencesTrackerRepository;

    public ExpencesServiceImpl(ExpencesTrackerRepository expencesTrackerRepository) {
        this.expencesTrackerRepository = expencesTrackerRepository;
    }

    @Override
    public ExpencesTracker addExpenses(ExpencesTracker expences) {

        return expencesTrackerRepository.save(expences);
    }

    @Override
    public ExpencesTracker updateExpenses(Integer id, ExpencesTracker expences) {
        ExpencesTracker exitingExpences= expencesTrackerRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Expences id does not exist "+id));

        exitingExpences.setAmount(expences.getAmount());
        exitingExpences.setDATE(expences.getDATE());
        exitingExpences.setDescription(expences.getDescription());
        return expencesTrackerRepository.save(exitingExpences);
    }

    @Override
    public void deleteExpenses(Integer id) {
//        ExpencesTracker employee= expencesTrackerRepository.findById(id)
//                .orElseThrow(()->new ResourceNotFoundException("ID not found "+id));
//        expencesTrackerRepository.delete(employee);
        expencesTrackerRepository.deleteById(id);
        return;
    }

    @Override
    public List<ExpencesTracker> getAllExpences() {
        return expencesTrackerRepository.findAll();
    }
}
