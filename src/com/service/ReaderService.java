package com.service;

import java.sql.SQLException;
import java.util.List;

import com.dao.ReaderDao;
import com.model.Reader;

public class ReaderService {
    private ReaderDao dao = new ReaderDao();
    
    public void addReader(Reader rd) throws SQLException {
        dao.addReader(rd);
    }
    public List<Reader> getAllReaders() throws SQLException {
        return dao.getAllReaders();
    }
    public void updateReader(Reader reader) {
        dao.updateReader(reader);
    }
    public void deleteReader(int result_id) throws SQLException {
        dao.deleteReader(result_id);
    }

}
