package com.vijay.studentresult.service;

import com.vijay.studentresult.dto.ResultDTO;
import com.vijay.studentresult.entity.Result;

import java.util.List;

public interface ResultService {
    Result addResult(Long studentId, ResultDTO resultDTO);
    List<Result> getResultsByStudent(Long studentId);
    Result getResultById(Long resultId);
    Result updateResult(Long resultId, ResultDTO resultDTO);
    void deleteResult(Long resultId);
}
