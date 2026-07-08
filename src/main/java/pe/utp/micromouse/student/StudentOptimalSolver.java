package pe.utp.micromouse.student;

import java.util.HashSet;
import java.util.Set;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;


/**
 * STUB 4. Selección óptima. Proponga una estrategia que minimice pasos.
 * Compare su resultado con la referencia BFS mostrada por la interfaz.
 */
public class StudentOptimalSolver implements MouseSolver {

    private Set<Position> visitados = new HashSet<>();

    @Override
    public String getName() {
        return "Ruta Optima";
    }

    @Override
    public void reset() {
        visitados.clear();
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        Position actual = context.getCurrentPosition();

        visitados.add(actual);

        for (Direction dir : context.getLegalMoves()) {

            Position siguiente = actual.move(dir);

            if (!visitados.contains(siguiente)) {
                return MoveDecision.move(dir, "Avanza");
            }
        }

        return MoveDecision.stop("No hay camino");
    }

    @Override
    public void onMoveResult(MoveResult result) {

    }
}