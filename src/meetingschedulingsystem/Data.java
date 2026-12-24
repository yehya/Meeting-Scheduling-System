/*
 * Copyright (C) 2015 yehyaawad
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.1
 * Rights-Reserved: TDM reserved under EU 2019/790 Art. 4(3), subject to LICENSE
 */
package meetingschedulingsystem;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author yehyaawad
 */
public class Data implements Serializable {
    private final ArrayList<Room> rooms;
    private final ArrayList<Person> people;
    private final ArrayList<Meeting> meetings;

    public Data(ArrayList<Room> rooms, ArrayList<Person> people, ArrayList<Meeting> meetings) {
        this.rooms = rooms;
        this.people = people;
        this.meetings = meetings;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Person> getPeople() {
        return people;
    }

    public ArrayList<Meeting> getMeetings() {
        return meetings;
    }
    
}
