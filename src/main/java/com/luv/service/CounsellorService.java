package com.luv.service;

import com.luv.dto.DashboardResponseDto;
import com.luv.entities.Counsellor;

public interface CounsellorService {

    public Counsellor login(String email, String pwd);

    public boolean register(Counsellor counsellor);

    public DashboardResponseDto getDashboardInfo(Integer counsellorId);
}
