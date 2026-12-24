/*
 * Copyright (C) 2015 yha5009
 *
 * Licensed under the PolyForm Noncommercial License 1.0.0. See the LICENSE file for details.
 */
package meetingschedulingsystem;

import javax.swing.DefaultListModel;

/**
 * A list model used with JLists specifically designed for rooms. Used in multiple areas where a JList for rooms
 * is used.
 * @author yha5009
 */
public class RoomListModel extends DefaultListModel<Room> {
    public void addRoom (Room room) {
        this.addElement(room);
    }
}
