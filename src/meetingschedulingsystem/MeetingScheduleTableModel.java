/*
 * Copyright (C) 2015 yha5009
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.1
 * Rights-Reserved: TDM reserved under EU 2019/790 Art. 4(3), subject to LICENSE
 */
package meetingschedulingsystem;

import javax.swing.table.DefaultTableModel;

/**
 * The table model used to manage data in the MeetingScheduleTable that is used on the MainMenu.
 * It is an extension of the DefaultTableModel, but with added custom functionality to ease it's use.
 * @author yha5009
 */
public class MeetingScheduleTableModel extends DefaultTableModel {

    public MeetingScheduleTableModel(Object[][] data, Object[] columnNames) {
        super(data, columnNames);
    }
    
    @Override
    public boolean isCellEditable(int row, int column) {
        return false; //To change body of generated methods, choose Tools | Templates.
    }
}
