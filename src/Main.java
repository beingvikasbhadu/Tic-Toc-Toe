import com.gameManager.GameManger;
import com.sign.Sign;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         final GameManger gameManger = new GameManger();


        AbstractMap.SimpleEntry<String, Sign> player1=  new AbstractMap.SimpleEntry<>("Player1", Sign.O);
        AbstractMap.SimpleEntry<String, Sign> player2=  new AbstractMap.SimpleEntry<>("Player2", Sign.X);

        gameManger.initializeGame(3,new ArrayList<>(Arrays.asList(player1, player2)));
        try{
            gameManger.start();
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }

}