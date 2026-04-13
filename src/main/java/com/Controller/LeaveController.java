package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.LeaveRequest;
import com.Service.LeaveService;

@RestController
@CrossOrigin
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveRequest leave) {
        return service.applyLeave(leave);
    }

    @GetMapping("/all")
    public List<LeaveRequest> getAllLeaves() {
        return service.getAllLeaves();
    }

    @PutMapping("/approve")
    public LeaveRequest approveLeave(@RequestParam Long id) {
        return service.approveLeave(id);
    }

    @PutMapping("/reject")
    public LeaveRequest rejectLeave(@RequestParam Long id) {
        return service.rejectLeave(id);
    }
}
