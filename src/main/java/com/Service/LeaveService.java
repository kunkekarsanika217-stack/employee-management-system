package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.LeaveRequest;
import com.Repository.LeaveRepository;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repo;

    public LeaveRequest applyLeave(LeaveRequest leave) {
        leave.setStatus("PENDING");
        return repo.save(leave);
    }

    public List<LeaveRequest> getAllLeaves() {
        return repo.findAll();
    }

    public List<LeaveRequest> getEmployeeLeaves(Long id) {
        return repo.findByEmployeeId(id);
    }

    public LeaveRequest approveLeave(Long id) {
        LeaveRequest leave = repo.findById(id).get();
        leave.setStatus("APPROVED");
        return repo.save(leave);
    }

    public LeaveRequest rejectLeave(Long id) {
        LeaveRequest leave = repo.findById(id).get();
        leave.setStatus("REJECTED");
        return repo.save(leave);
    }
}
