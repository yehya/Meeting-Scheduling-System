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
 * This is the object used to store information on file.
 * It is a serializable class that is directly stored as binary data when saving, and then
 * read directly into a class instance when loading. All instance ArrayLists contained in this class are also
 * serializable.
 * @author yehyaawad
 */
public class MeetingDataFile implements Serializable {
    private final ArrayList<Room> rooms;
    private final ArrayList<Person> people;
    private final ArrayList<Meeting> meetings;

    public MeetingDataFile(ArrayList<Room> rooms, ArrayList<Person> people, ArrayList<Meeting> meetings) {
        this.rooms = rooms;
        this.people = people;
        this.meetings = meetings;
    }
    
    /**
     * Returns Rooms
     * @return 
     */
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    /**
     * Returns people
     * @return 
     */
    public ArrayList<Person> getPeople() {
        return people;
    }

    /**
     * Returns meetings
     * @return 
     */
    public ArrayList<Meeting> getMeetings() {
        return meetings;
    }
    
}
