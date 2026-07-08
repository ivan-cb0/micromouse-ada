package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 1. Implemente una estrategia iterativa que use sensores y siga una pared.
 * Recibe sensores, movimientos legales, posición actual y meta mediante SolverContext.
 */
public class StudentWallFollower implements MouseSolver {

    private Direction dir = Direction.EAST;

    @Override
    public String getName() {
        return "Seguidor de pared";
    }

    @Override
    public void reset() {
        dir = Direction.EAST;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        Direction der = dir.right();

        if (context.getSensors().isOpen(der)) {
            dir = der;
            return MoveDecision.move(der, "Voy derecha");
        }

        if (context.getSensors().isOpen(dir)) {
            return MoveDecision.move(dir, "Sigo");
        }

        Direction izq = dir.left();

        if (context.getSensors().isOpen(izq)) {
            dir = izq;
            return MoveDecision.move(izq, "Voy izquierda");
        }

        Direction atras = dir.opposite();

        if (context.getSensors().isOpen(atras)) {
            dir = atras;
            return MoveDecision.move(atras, "Regreso");
        }

        return MoveDecision.stop("Sin camino");
    }

    @Override
    public void onMoveResult(MoveResult result) {

    }

}
