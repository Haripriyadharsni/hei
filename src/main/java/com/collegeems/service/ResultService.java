package com.collegeems.service;

import com.collegeems.dao.ResultDAO;
import com.collegeems.model.Result;
import java.util.List;

public class ResultService {
    private ResultDAO resultDAO = new ResultDAO();
    private NotificationService notificationService = new NotificationService();

    public boolean createResult(Result result) {
        return resultDAO.createResult(result);
    }

    public Result getResultById(int resultId) {
        return resultDAO.getResultById(resultId);
    }

    public List<Result> getEventResults(int eventId) {
        return resultDAO.getResultsByEvent(eventId);
    }

    public List<Result> getStudentResults(int studentId) {
        return resultDAO.getResultsByStudent(studentId);
    }

    public Result getResultByEventAndStudent(int eventId, int studentId) {
        return resultDAO.getResultByEventAndStudent(eventId, studentId);
    }

    public boolean updateResult(Result result) {
        return resultDAO.updateResult(result);
    }

    public boolean issueCertificate(int resultId) {
        Result result = resultDAO.getResultById(resultId);
        if (result != null && !result.isCertificateIssued()) {
            return resultDAO.issueCertificate(resultId);
        }
        return false;
    }

    public boolean declareResults(int eventId, List<Result> results) {
        boolean allSuccess = true;
        for (Result result : results) {
            if (!resultDAO.createResult(result)) {
                allSuccess = false;
            }
        }
        return allSuccess;
    }

    public int getStudentScore(int studentId) {
        List<Result> results = resultDAO.getResultsByStudent(studentId);
        int totalScore = 0;
        for (Result result : results) {
            totalScore += result.getPoints();
        }
        return totalScore;
    }
}
