package chess;

import java.util.ArrayList;

public class BishopGenerator extends MoveGenerator {
    public BishopGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    ArrayList<ChessMove> getMoves(){
        int up = 1;
        int right = 1;
        boolean shouldMove = true;
        ChessMove nextMove = null;
        //upRight
        while(shouldMove){
            nextMove = makeMove(myPosition, up, right);
            if (nextMove != null){
                if (isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                up += 1;
                right += 1;
            }
            else{
                shouldMove = false;
            }
        }

        //upLeft
        up = 1;
        right = -1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, up, right);
            if (nextMove != null){
                if (isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                up += 1;
                right -= 1;
            }
            else{
                shouldMove = false;
            }
        }

        //downLeft
        up = -1;
        right = -1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, up, right);
            if (nextMove != null){
                if (isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                up -= 1;
                right -= 1;
            }
            else{
                shouldMove = false;
            }
        }

        //downRight
        up = -1;
        right = 1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, up, right);
            if (nextMove != null){
                if (isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                up -= 1;
                right += 1;
            }
            else{
                shouldMove = false;
            }
        }
        return moves;
    }
}
