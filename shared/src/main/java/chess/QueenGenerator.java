package chess;

import java.util.ArrayList;

public class QueenGenerator extends MoveGenerator{
    public QueenGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    ArrayList<ChessMove> getMoves(){
        RookGenerator rookGen = new RookGenerator(myBoard, myPosition);
        moves = rookGen.getMoves();

        BishopGenerator bishopGen = new BishopGenerator(myBoard, myPosition);
        moves.addAll(bishopGen.getMoves());

        return moves;
    }
}
