package chess;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/**
 * Represents a single chess piece
 * <p>
 * Note: You can add to this class, but you may not alter
 * signature of the existing methods.
 */
public class ChessPiece {

    private ChessGame.TeamColor color;
    private ChessPiece.PieceType type;

    public ChessPiece(ChessGame.TeamColor pieceColor, ChessPiece.PieceType type) {
        this.color = pieceColor;
        this.type = type;
    }

    /**
     * The various different chess piece options
     */
    public enum PieceType {
        KING,
        QUEEN,
        BISHOP,
        KNIGHT,
        ROOK,
        PAWN
    }

    /**
     * @return Which team this chess piece belongs to
     */
    public ChessGame.TeamColor getTeamColor(){return color;
    }

    /**
     * @return which type of chess piece this piece is
     */
    public PieceType getPieceType() {
        return type;
    }

    /**
     * Calculates all the positions a chess piece can move to
     * Does not take into account moves that are illegal due to leaving the king in
     * danger
     *
     * @return Collection of valid moves
     */
    public Collection<ChessMove> pieceMoves(ChessBoard board, ChessPosition myPosition) {
        ArrayList<ChessMove> moves = new ArrayList<ChessMove>();
        switch(type){
            case PAWN:
                PawnGenerator pawnGenerator = new PawnGenerator(board, myPosition);
                moves = pawnGenerator.getMoves();
                break;
            case KING:
                KingGenerator kingGenerator = new KingGenerator(board, myPosition);
                moves = kingGenerator.getMoves();
                break;
            case ROOK:
                RookGenerator rookGenerator = new RookGenerator(board, myPosition);
                moves = rookGenerator.getMoves();
                break;
            case KNIGHT:
                KnightGenerator knightGenerator = new KnightGenerator(board, myPosition);
                moves = knightGenerator.getMoves();
                break;
            case BISHOP:
                BishopGenerator bishopGenerator = new BishopGenerator(board, myPosition);
                moves = bishopGenerator.getMoves();
                break;
            case QUEEN:
                QueenGenerator queenGenerator = new QueenGenerator(board, myPosition);
                moves = queenGenerator.getMoves();
                break;
        }
        return moves;
    }

    @Override
    public String toString() {
        return "[" + color + ", " + type + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChessPiece that = (ChessPiece) o;
        return color == that.color && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, type);
    }
}
