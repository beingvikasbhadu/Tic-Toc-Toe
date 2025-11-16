package com.player;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager
{

    List<Player> players=new ArrayList<>();

    public void add(Player player)
    {
        players.add(player);
    }
    public void remove(Player player)
    {
        players.remove(player);
    }

    public List<Player> getPlayers()
    {
        return players;
    }
    public Integer getTotalPlayer()
    {
        return players.size();
    }
    @Override
    public String toString() {
        return "PlayerManager{" +
                "players=" + players +
                '}';
    }
}
