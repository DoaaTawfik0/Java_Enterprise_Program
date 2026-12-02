package com.doaatawfik.repo;

import com.doaatawfik.utility.TestUtility;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepo {

    @Getter
    @Autowired(required = false)
    private TestUtility testUtility;
}
