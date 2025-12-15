package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import java.util.*;

public class CulpritPathfinder {

    // Culprit finds the shortest path on a grid with obstacles (walls)

    public static Position getNextStepTowardsPlayer(Arena arena, Position from, Position target){
        if (from.equals(target)){
            return from;
        }
        int width = arena.getWidth();
        int height = arena.getHeight();

        // Visited matrix to mark explored cells
        boolean[][] visited = new boolean[height][width];
        Position[][] predecessor = new Position[height][width];

        // Queue for searching
        Queue<Position> queue = new ArrayDeque<>();
        queue.add(from);
        visited[from.getY()][from.getX()] = true;

        // Direction vectors
        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        while (!queue.isEmpty()){
            Position current = queue.poll();
            if (current.equals(target)){
                break;
            }

            // Explore neighbors in 4 directions
            for (int dir = 0; dir < 4; dir++){
                int nx = current.getX() + dx[dir];
                int ny = current.getY() + dy[dir];
                Position next = new Position(nx, ny);

                // Check if cells are walkable
                if (ny < 0 || ny >= height || nx < 0 || nx >= width) continue;
                if (visited[ny][nx]) continue;
                if (!arena.isEmpty(next) && !next.equals(target)) continue;

                visited[ny][nx] = true;
                predecessor[ny][nx] = current;
                queue.add(next);
            }
        }
        if (!visited[target.getY()][target.getX()]){
            return from;
        }

        // Reconstruct path from target back to 'from'
        Position step = target;
        Position previous = predecessor[step.getY()][step.getX()];

        while (previous != null && !previous.equals(from)){
            step = previous;
            previous = predecessor[step.getY()][step.getX()];
        }
        return step;
    }

    public static int getPathDistance(Arena arena, Position from, Position target) {
        if (from.equals(target)) {
            return 0;
        }
        int width = arena.getWidth();
        int height = arena.getHeight();

        boolean[][] visited = new boolean[height][width];
        int[][] distance = new int[height][width];

        Queue<Position> queue = new ArrayDeque<>();
        queue.add(from);
        visited[from.getY()][from.getX()] = true;
        distance[from.getY()][from.getX()] = 0;

        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            if (current.equals(target)) {
                return distance[current.getY()][current.getX()];
            }

            for (int dir = 0; dir < 4; dir++) {
                int nx = current.getX() + dx[dir];
                int ny = current.getY() + dy[dir];
                Position next = new Position(nx, ny);

                if (ny < 0 || ny >= height || nx < 0 || nx >= width) continue;
                if (visited[ny][nx]) continue;
                if (!arena.isEmpty(next) && !next.equals(target)) continue;

                visited[ny][nx] = true;
                distance[ny][nx] = distance[current.getY()][current.getX()] + 1;
                queue.add(next);
            }
        }
        return -1;
    }
}
