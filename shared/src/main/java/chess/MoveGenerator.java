package chess;

import java.util.ArrayList;

public class MoveGenerator {

    ChessBoard myBoard;
    ChessGame.TeamColor myColor;
    ChessPosition myPosition;
    ArrayList<ChessMove> moves = new ArrayList<ChessMove>();

    public MoveGenerator(ChessBoard board, ChessPosition position){
        this.myColor = board.getPiece(position).getTeamColor();
        this.myPosition = position;
        this.myBoard = board;
    }

    public boolean isInBounds(ChessPosition position){
        if (position.getRow() < 1 || position.getRow() > 8){
            return false;
        }
        if (position.getColumn() < 1 || position.getColumn() > 8){
            return false;
        }
        return true;
    }

    public boolean isEmpty(ChessPosition position){
        if (myBoard.getPiece(position) == null){
            return true;
        }
        else{
            return false;
        }
    }

    public boolean isCapture(ChessPosition position){
        if (isEmpty(position)){
            return false;
        }
        if (myBoard.getPiece(position).getTeamColor() != myColor){
            return true;
        }
        return false;
    }

    public ChessMove makeMove(ChessPosition mover, int verticalMove, int horizontalMove){
        ChessPosition targetPosition = new ChessPosition(mover.getRow()+verticalMove, mover.getColumn()+horizontalMove);
        if (isInBounds(targetPosition)){
            if (isEmpty(targetPosition) || isCapture(targetPosition)){
                ChessMove nextMove = new ChessMove(myPosition, targetPosition);
                moves.add(nextMove);
                return nextMove;
            }
        }
        return null;
    }


}
