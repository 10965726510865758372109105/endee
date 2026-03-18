package com.example.resumesearch;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class SearchController {

    //  ADD HERE (inside class, outside methods)
    List<Resume> resumes = List.of(
    new Resume("Ravi Kumar","Java Spring Boot Microservices Backend Developer"),
    new Resume("Anita Sharma","Python Machine Learning AI Data Science"),
    new Resume("Kiran Reddy","JavaScript React Node.js Fullstack"),
    new Resume("Suresh Babu","Civil Engineering Construction"),
    new Resume("Priya Nair","Mechanical Engineering CAD CAM"),
    new Resume("Arjun Mehta","Electrical Engineering Embedded Systems"),
    new Resume("Sneha Iyer","Doctor General Medicine Healthcare"),
    new Resume("Rahul Das","Cardiologist Heart Specialist"),
    new Resume("Meena Joseph","Nurse Healthcare"),
    new Resume("Lakshmi Devi","Teacher Mathematics"),
    new Resume("Vikram Singh","Physics Professor"),
    new Resume("Asha Gupta","English Teacher"),
    new Resume("Rohit Agarwal","Business Marketing Sales"),
    new Resume("Neha Kapoor","Finance Accounting MBA"),
    new Resume("Aditya Jain","Entrepreneur Startup"),
    new Resume("Pooja Verma","HR Recruitment"),
    new Resume("Manoj Kumar","Data Analyst SQL Power BI"),
    new Resume("Deepak Yadav","Cyber Security Networking"),
    new Resume("Nikhil Patil","Cloud AWS DevOps"),
    new Resume("Swathi Rao","UI UX Design"),
    new Resume("Harish Gowda","Agriculture Farming"),
    new Resume("Kavya Shetty","Pharmacy Medicine"),
    new Resume("Imran Khan","Law Legal"),
    new Resume("Divya Menon","Journalism Media"),
    new Resume("Tarun Verma","Hotel Management"),
    new Resume("Ajay Kulkarni","Banking Finance")
);

@GetMapping("/search")
public List<Resume> search(@RequestParam String query) {

    List<Resume> result = new ArrayList<>();

    query = query.toLowerCase().trim();

    for (Resume r : resumes) {

        String skills = r.getSkills().toLowerCase();

        if (
            skills.contains(query)

            || (query.contains("backend") && (skills.contains("java") || skills.contains("spring") || skills.contains("node")))
            
            || (query.contains("frontend") && (skills.contains("react") || skills.contains("javascript")))
            
            || (query.contains("ai") && (skills.contains("python") || skills.contains("machine learning")))
            
            || (query.contains("medical") && (skills.contains("doctor") || skills.contains("nurse") || skills.contains("medicine")))
            
            || (query.contains("teaching") && (skills.contains("teacher") || skills.contains("professor")))
            
            || (query.contains("engineering") && skills.contains("engineering"))
            
            || (query.contains("business") && (skills.contains("business") || skills.contains("marketing") || skills.contains("finance")))

            || (query.contains("marketing") && skills.contains("marketing"))

            || (query.contains("professor") && skills.contains("professor"))

        ) {
            result.add(r);
        }
    }

    return result;
}
}