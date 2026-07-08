package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Maze;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * STUB 2. Diseñe una exploración DFS recursiva.
 * Puede usar context.getMaze() en Mapa completo; en Solo sensores debe basarse en movimientos legales y memoria propia.
 */
public class StudentRecursiveDfs implements MouseSolver {

    private List<MoveDecision> recorrido = new ArrayList<>();
    private int pos = 0;
    private boolean listo = false;

    @Override
    public String getName() {
        return "DFS Recursivo";
    }

    @Override
    public void reset() {
        recorrido.clear();
        pos = 0;
        listo = false;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        if (!listo) {

            Maze laberinto = context.getMaze();

            if (laberinto == null) {
                return MoveDecision.stop("No hay mapa");
            }

            buscar(laberinto,
                    laberinto.getStart(),
                    laberinto.getGoal(),
                    new HashSet<Position>());

            listo = true;
        }

        if (pos < recorrido.size()) {
            return recorrido.get(pos++);
        }

        return MoveDecision.stop("Fin");
    }

    private boolean buscar(Maze maze, Position actual, Position meta, Set<Position> visitados) {

        if (actual.equals(meta)) {
            return true;
        }
        visitados.add(actual);
        for (Direction dir : Direction.values()) {

            Position siguiente = actual.move(dir);

            if (maze.isOpen(siguiente) && !visitados.contains(siguiente)) {

                recorrido.add(MoveDecision.move(dir, "Avanza"));

                if (buscar(maze, siguiente, meta, visitados)) {
                    return true;
                }

                recorrido.add(MoveDecision.backtrack(dir.opposite(), "Regresa"));
            }
        }
        return false;
    }

    @Override
    public void onMoveResult(MoveResult result) {

    }
}
