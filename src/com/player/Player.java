package com.player;

import com.sign.Sign;

import java.util.UUID;

public class Player {
    private String id;
    private String name;
    private Sign sign;
    public Player(String name, Sign sign)
    {
        this.id= UUID.randomUUID().toString();
        this.name=name;
        this.sign=sign;
    }

    public String getName()
    {
        return name;
    }
     public Sign getSign()
     {
         return sign;
     }

    @Override
    public String toString() {
        return "Player{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", sign=" + sign +
                '}';
    }
}
