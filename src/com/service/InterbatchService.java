package com.service;

import java.sql.SQLException;
import java.util.List;

import com.dao.InterbatchResultDao;
import com.model.InterbatchResult;

public class InterbatchService {

    private InterbatchResultDao dao = new InterbatchResultDao();

    public void addInterbatchResult(InterbatchResult result) throws SQLException {
        dao.addInterbatchResult(result);
    }
    public void updateResult(InterbatchResult result) {
        dao.updateResult(result);
    }
    public List<InterbatchResult> getAllResults() throws SQLException {
        return dao.getAllResults();
    }
    public void deleteInterbatchResult(int resultId) throws SQLException {
        dao.deleteInterbatchResult(resultId);
    }

}
