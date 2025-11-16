package com.board;

import com.sign.Sign;

public class Board {
   private Sign[][] board;
   private int m;
   private int n;
   private int filled;

   public void intitalizeBoard(int m, int n)
   {
       this.filled=0;
       this.m=m;
       this.n=n;
       this.board=new Sign[m][n];
   }

   public Boolean validateMove(int r, int c)
   {
         if(r>=m || c>=n || board[r][c]!=null)
           return false;
         else
             return true;
   }

   public void move(int r, int c, Sign sign) throws Exception {

               board[r][c]=sign;
               filled++;


   }

   public Boolean isFullyFilled()
   {
       return filled==(m*n);
   }

   public Boolean isThisWasAWinMove(int r, int c, Sign sign)
   {
          // check row wise wise
        int i=0;
        while(i<n && board[r][i]==sign)
        {
            i++;
        }
        if(i==n) return true;

        // check colum wise
       int j=0;
       while(j<m && board[j][c]==sign)
       {
           j++;
       }
       if(j==m) return true;

       // check diagonal wise
       int a=0;
       int b=0;

       while(a<m && b<n && board[a][b]==sign)
       {
           a++;
           b++;
       }
       if(a==m && b==n) return true;

       return false;
   }

    @Override
    public String toString() {
       StringBuilder sb=new StringBuilder();

        int total=0;
        while(total<m*n) {

            for(int i=0;i<n;i++) {
                int r = total / n;
                int c = total % n;

                if (board[r][c] == null)
                    sb.append("   ");
                else
                    sb.append(" "+board[r][c]+" ");
                if(i<n-1)
                sb.append("|");
                total++;
            }
            sb.append("\n");
            if(total<m*n-1)
            for(int i=0;i<n;i++)
                sb.append("- - ");
            sb.append("\n");

        }
        return sb.toString();
       }


    }

