package com.service;

import java.sql.SQLException;
import java.util.List;
import com.dao.GuestDao;
import com.model.Guest;

public class GuestService {
    private GuestDao dao = new GuestDao();

    public void addGuest(Guest gt) throws SQLException {
        dao.addGuest(gt);
    }

    public List<Guest> getAllGuest() throws SQLException {
        return dao.getAllGuests();
    }
    public void updateGuest(Guest guest) throws SQLException {
        dao.updateGuest(guest);
    }
    public void deleteGuest(int guestId) {
        dao.deleteGuest(guestId);
    }

}
