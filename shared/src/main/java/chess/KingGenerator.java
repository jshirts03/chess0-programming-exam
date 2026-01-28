package chess;

import java.util.ArrayList;

public class KingGenerator extends MoveGenerator{
    public KingGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    ArrayList<ChessMove> getMoves(){
        ChessMove nextMove = null;
        //check the 9 main directions
        nextMove = makeMove(myPosition, 1,0);
        nextMove = makeMove(myPosition, 1,1);
        nextMove = makeMove(myPosition, 1,-1);
        nextMove = makeMove(myPosition, 0,1);
        nextMove = makeMove(myPosition, 0,-1);
        nextMove = makeMove(myPosition, -1,0);
        nextMove = makeMove(myPosition, -1,1);
        nextMove = makeMove(myPosition, -1,-1);

        return moves;
    }
}
