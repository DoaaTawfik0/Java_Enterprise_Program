package com.doaatawfik.repo;

import com.doaatawfik.utility.TestUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepo {
    @Autowired
    private TestUtility testUtility;
}
