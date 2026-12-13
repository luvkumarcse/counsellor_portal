package com.luv.service;

import com.luv.dto.EnqFilterRequestDto;
import com.luv.dto.EnquiryDto;
import com.luv.entities.Course;
import com.luv.entities.Enquiry;

import java.util.List;

public interface EnquiryService {
    public List<Course> getCourses();

    public boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

    public List<Enquiry> getAllEnquiries(Integer counsellorId);

    public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId);

    public Enquiry getEnquiry(Integer enqId);

    public boolean updateEnquiry(EnquiryDto enquiry);

}
