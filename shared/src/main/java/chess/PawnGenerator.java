package chess;

import java.util.ArrayList;

public class PawnGenerator extends MoveGenerator{
    public PawnGenerator (ChessBoard board, ChessPosition position){
        super(board,position);
    }

    public boolean isPiece(ChessPosition targetPosition){
        if (isInBounds(targetPosition)){
            if (myBoard.getPiece(targetPosition) != null){
                return true;
            }
        }
        return false;
    }

    public void promotionCheck(ChessPosition targetPosition){
        if ((myColor == ChessGame.TeamColor.WHITE && targetPosition.getRow() == 8) || (myColor == ChessGame.TeamColor.BLACK && targetPosition.getRow() == 1)){
            moves.add(new ChessMove(myPosition, targetPosition, ChessPiece.PieceType.KNIGHT));
            moves.add(new ChessMove(myPosition, targetPosition, ChessPiece.PieceType.BISHOP));
            moves.add(new ChessMove(myPosition, targetPosition, ChessPiece.PieceType.ROOK));
            moves.add(new ChessMove(myPosition, targetPosition, ChessPiece.PieceType.QUEEN));
        }
        else{
            moves.add(new ChessMove(myPosition, targetPosition));
        }
    }

    //checks 1 forward and see's if it is available to move (space is empty) adds new move if it can
    public void checkForward(ChessPosition mover){
        ChessPosition targetPosition = null;
        if (myColor == ChessGame.TeamColor.WHITE){
            targetPosition = new ChessPosition(mover.getRow()+1, mover.getColumn());
        }
        else{
            targetPosition = new ChessPosition(mover.getRow()-1, mover.getColumn());
        }

        if (isInBounds(targetPosition)) {
            if (myBoard.getPiece(targetPosition) == null){
                promotionCheck(targetPosition);
            }

        }
    }

    //checks diagonally for enemy pieces to capture and adds if valid
    public void checkDiagonal(ChessPosition mover, int lateralMovement){
        ChessPosition targetPosition = null;
        if (myColor == ChessGame.TeamColor.WHITE){
            targetPosition = new ChessPosition(mover.getRow()+1, mover.getColumn()+lateralMovement);
        }
        else{
            targetPosition = new ChessPosition(mover.getRow()-1, mover.getColumn()-lateralMovement);
        }

        if (isPiece(targetPosition)){
            if (myBoard.getPiece(targetPosition).getTeamColor() != myColor){
                promotionCheck(targetPosition);
            }
        }
    }

    public ArrayList<ChessMove> getMoves(){
        //checks the space in front
        checkForward(myPosition);
        //checks the space 2 ahead if in starting position
        if(myPosition.getRow() == 2 && myColor == ChessGame.TeamColor.WHITE){
            if(!isPiece(new ChessPosition(myPosition.getRow()+1, myPosition.getColumn())))
                checkForward(new ChessPosition(myPosition.getRow()+1, myPosition.getColumn()));
        }
        if(myPosition.getRow() == 7 && myColor == ChessGame.TeamColor.BLACK){
            if(!isPiece(new ChessPosition(myPosition.getRow()-1, myPosition.getColumn())))
                checkForward(new ChessPosition(myPosition.getRow()-1, myPosition.getColumn()));
        }
        //checks diagonals
        checkDiagonal(myPosition, 1);
        checkDiagonal(myPosition, -1);

        return moves;
    }

}
