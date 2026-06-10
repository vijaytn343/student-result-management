package com.vijay.studentresult.serviceimpl;

import com.vijay.studentresult.dto.ResultDTO;
import com.vijay.studentresult.entity.Result;
import com.vijay.studentresult.entity.Student;
import com.vijay.studentresult.exception.ResultNotFoundException;
import com.vijay.studentresult.exception.StudentNotFoundException;
import com.vijay.studentresult.repository.ResultRepository;
import com.vijay.studentresult.repository.StudentRepository;
import com.vijay.studentresult.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultServiceImpl implements ResultService {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Result addResult(Long studentId, ResultDTO resultDTO) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        Result result = new Result();
        result.setSubject(resultDTO.getSubject());
        result.setMarks(resultDTO.getMarks());
        result.setStudent(student);
        return resultRepository.save(result);
    }

    @Override
    public List<Result> getResultsByStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }
        return resultRepository.findByStudentStudentId(studentId);
    }

    @Override
    public Result getResultById(Long resultId) {
        return resultRepository.findById(resultId)
                .orElseThrow(() -> new ResultNotFoundException(resultId));
    }

    @Override
    public Result updateResult(Long resultId, ResultDTO resultDTO) {
        Result existing = resultRepository.findById(resultId)
                .orElseThrow(() -> new ResultNotFoundException(resultId));
        existing.setSubject(resultDTO.getSubject());
        existing.setMarks(resultDTO.getMarks());
        return resultRepository.save(existing);
    }

    @Override
    public void deleteResult(Long resultId) {
        Result existing = resultRepository.findById(resultId)
                .orElseThrow(() -> new ResultNotFoundException(resultId));
        resultRepository.delete(existing);
    }
}
