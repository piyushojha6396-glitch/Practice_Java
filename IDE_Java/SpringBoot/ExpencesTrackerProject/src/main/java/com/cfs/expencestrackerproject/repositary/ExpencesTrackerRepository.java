package com.cfs.expencestrackerproject.repositary;

import com.cfs.expencestrackerproject.entity.ExpencesTracker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpencesTrackerRepository extends JpaRepository<ExpencesTracker,Integer> {

}
