/*
 * Copyright (C) 2015 yha5009
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.1
 * Rights-Reserved: TDM reserved under EU 2019/790 Art. 4(3), subject to LICENSE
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
