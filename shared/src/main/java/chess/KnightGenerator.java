package chess;

import java.util.ArrayList;

public class KnightGenerator extends MoveGenerator {
    public KnightGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    ArrayList<ChessMove> getMoves(){
        ChessMove nextMove = null;
        //try to move in all 8 possible directions

        nextMove = makeMove(myPosition, 2, 1);
        nextMove = makeMove(myPosition, 2, -1);
        nextMove = makeMove(myPosition, -2, 1);
        nextMove = makeMove(myPosition, -2, -1);
        nextMove = makeMove(myPosition, 1, 2);
        nextMove = makeMove(myPosition, 1, -2);
        nextMove = makeMove(myPosition, -1, 2);
        nextMove = makeMove(myPosition, -1, -2);

        return moves;
    }
}
