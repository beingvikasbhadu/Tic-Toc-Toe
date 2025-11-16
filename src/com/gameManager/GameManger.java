package com.gameManager;

import com.board.Board;
import com.player.Player;
import com.player.PlayerManager;
import com.sign.Sign;

import java.util.AbstractMap;
import java.util.List;
import java.util.Scanner;

public class GameManger {
    private final PlayerManager playerManager;
    private final Board board;

    public GameManger()
    {
        this.playerManager=new PlayerManager();
        this.board=new Board();
    }

    public void initializeGame(int size, List<AbstractMap.SimpleEntry<String, Sign>>players)
    {
        board.intitalizeBoard(size,size);
        for(int i=0;i<players.size();i++)
        {
            Player player=new Player(players.get(i).getKey(), players.get(i).getValue());
            playerManager.add(player);
        }
    }

    public void start() throws Exception {

        int totalPlayers=playerManager.getTotalPlayer();
        List<Player> players=playerManager.getPlayers();
        while(true)
        {
            int i=0;
            while(i<totalPlayers)
            {
                Player currentPlayer=players.get(i);
                Scanner sc = new Scanner(System.in);
                System.out.println(board);
                System.out.println("it's "+currentPlayer.getName()+" turn!");
                System.out.print("Enter row number: ");
                int r = sc.nextInt();
                System.out.print("Enter col number: ");
                int c = sc.nextInt();
                sc.nextLine();    // <-- consume the leftover newline

                Sign sign=currentPlayer.getSign();
                if(board.validateMove(r,c))
                {
                    board.move(r,c,sign);
                    if(board.isFullyFilled())
                    {
                        System.out.println(board);
                        System.out.println("Board was fully filled: it's tie!");
                        return;

                    }
                    System.out.println(board);
                    if(board.isThisWasAWinMove(r,c,sign))
                    {System.out.println("Congrats! "+currentPlayer.getName()+ " wins");
                        return;}
                    else
                         i++;
                }
                else {

                    System.out.println("This was an invalid move");
                }


            }
        }
    }


}
