package com.luv.repo;

import com.luv.entities.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {

    // select * from counsellor_tbl where email=? and pwd=?
    public Counsellor findByEmailAndPwd(String email, String pwd);

}
