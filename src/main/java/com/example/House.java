package com.example;

public class House {

    public static void main(String[] args) {

        var room = new BasicRoom();
        room.printFurniture();

        System.out.println();

        // create a room with a carpet and a couch
        RoomWithCouch roomWithCouch = new RoomWithCouch(room);
        roomWithCouch.printFurniture();

        System.out.println();

        // create a room with a carpet, a couch and a table
        RoomWithTable roomWithTable = new RoomWithTable(roomWithCouch);
        roomWithTable.printFurniture();

    }

}
