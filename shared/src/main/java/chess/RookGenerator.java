package chess;

import java.util.ArrayList;

public class RookGenerator extends MoveGenerator{
    public RookGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    public ArrayList<ChessMove> getMoves(){
        boolean shouldMove = true;
        ChessMove nextMove = null;
        //check right
        int direction = 1;
        while(shouldMove){
            nextMove = makeMove(myPosition, 0, direction);
            if (nextMove != null){
                if(isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                direction += 1;
            }
            else{
                shouldMove = false;
            }
        }
        //check left
        direction = -1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, 0, direction);
            if (nextMove != null){
                if(isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                direction -= 1;
            }
            else{
                shouldMove = false;
            }
        }
        //check forward
        direction = 1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, direction, 0);
            if (nextMove != null){
                if(isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                direction += 1;
            }
            else{
                shouldMove = false;
            }
        }

        //check back
        direction = -1;
        shouldMove = true;
        while(shouldMove){
            nextMove = makeMove(myPosition, direction, 0);
            if (nextMove != null){
                if(isCapture(nextMove.getEndPosition())){
                    shouldMove = false;
                }
                direction -= 1;
            }
            else{
                shouldMove = false;
            }
        }

        return moves;
    }
}
