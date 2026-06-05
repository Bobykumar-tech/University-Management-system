package com.college.service;

import com.college.entity.Result;
import com.college.repository.ResultRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResultService {

    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    public List<Result> getAllResults() { return resultRepository.findAll(); }
    public List<Result> getResultsByStudentId(Long id) { return resultRepository.findByStudentId(id); }

    public void saveResult(Result result) {
        result.setGrade(result.calculateGrade());
        resultRepository.save(result);
    }

    public void deleteResult(Long id) { resultRepository.deleteById(id); }
}
