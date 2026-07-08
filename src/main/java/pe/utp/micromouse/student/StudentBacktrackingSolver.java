package pe.utp.micromouse.student;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 3. Backtracking explícito.
 * Use una pila para recordar la ruta. Cuando no haya movimientos no visitados,
 * devuelva MoveDecision.backtrack(direccionInversa, "retroceso").
 */
public class StudentBacktrackingSolver implements MouseSolver {

    private Stack<Direction> pila = new Stack<>();
    private Set<Position> visitados = new HashSet<>();

    @Override
    public String getName() {
        return "Backtracking";
    }

    @Override
    public void reset() {
        pila.clear();
        visitados.clear();
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        Position actual = context.getCurrentPosition();
        visitados.add(actual);

        for (Direction dir : context.getLegalMoves()) {

            Position siguiente = actual.move(dir);

            if (!visitados.contains(siguiente)) {

                pila.push(dir);

                return MoveDecision.move(dir, "Avanza");
            }
        }

        if (!pila.isEmpty()) {

            Direction regresar = pila.pop().opposite();

            return MoveDecision.backtrack(regresar, "Retrocede");
        }

        return MoveDecision.stop("Fin");
    }

    @Override
    public void onMoveResult(MoveResult result) {

    }

}
