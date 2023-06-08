package game;

import org.junit.Test;

import java.util.Arrays;
public class MachinePlayerTest {

    @Test
    public void optimalMoveTest() {
        Board b = new Board();
        b.makeMove(new int[]{1, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 0}, 1);
        b.makeMove(new int[]{0, 0, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 2}, 1);
        b.makeMove(new int[]{0, 2, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 1}, 1);
        b.makeMove(new int[]{2, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 1, 2}, 1);
        b.makeMove(new int[]{1, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 0, 2}, 1);
        b.makeMove(new int[]{0, 1, 1, 1}, 0);
        b.makeMove(new int[]{0, 1, 1, 0}, 1);
        b.makeMove(new int[]{1, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 1, 2, 0}, 1);
        b.makeMove(new int[]{2, 0, 0, 0}, 0);
        System.out.println(b);
        int[] move = new MachinePlayer(1).getMove(b);
        System.out.println(Arrays.toString(move));
    }

    @Test
    public void optimalMoveTest2() {
        Board b = new Board();
        b.makeMove(new int[]{1, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 0}, 1);
        b.makeMove(new int[]{0, 0, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 2}, 1);
        b.makeMove(new int[]{0, 2, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 1}, 1);
        b.makeMove(new int[]{0, 1, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 1, 0}, 1);
        b.makeMove(new int[]{1, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 2, 0}, 1);
        b.makeMove(new int[]{2, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 0, 0}, 1);
        b.makeMove(new int[]{2, 1, 1, 1}, 0);
        b.makeMove(new int[]{0, 2, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 2, 1, 2}, 1);
        b.makeMove(new int[]{1, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 2, 0, 2}, 1);
        b.makeMove(new int[]{0, 1, 0, 0}, 0);
        b.makeMove(new int[]{0, 1, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 0, 0}, 0);
        b.makeMove(new int[]{0, 1, 1, 2}, 1);
        b.makeMove(new int[]{1, 2, 0, 0}, 0);
        System.out.println(b);
        int[] move = new MachinePlayer(1).getMove(b);
        System.out.println(Arrays.toString(move));
    }

    @Test
    public void optimalMoveTest3() {
        Board b = new Board();
        b.makeMove(new int[]{1, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 0}, 1);
        b.makeMove(new int[]{0, 0, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 2}, 1);
        b.makeMove(new int[]{0, 2, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 1}, 1);
        b.makeMove(new int[]{0, 1, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 1, 0}, 1);
        b.makeMove(new int[]{1, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 2, 0}, 1);
        b.makeMove(new int[]{2, 0, 1, 1}, 0);
        b.makeMove(new int[]{0, 0, 0, 0}, 1);
        b.makeMove(new int[]{1, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 2, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 1, 1}, 0);
        b.makeMove(new int[]{0, 2, 1, 2}, 1);
        b.makeMove(new int[]{1, 2, 0, 0}, 0);
        b.makeMove(new int[]{0, 2, 0, 2}, 1);
        b.makeMove(new int[]{2, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 2, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 0, 0}, 0);
        b.makeMove(new int[]{2, 0, 2, 1}, 1);
        b.makeMove(new int[]{2, 1, 0, 0}, 0);
        b.makeMove(new int[]{2, 0, 2, 2}, 1);
        b.makeMove(new int[]{2, 2, 2, 2}, 0);
        b.makeMove(new int[]{0, 1, 0, 1}, 1);
        b.makeMove(new int[]{0, 1, 0, 0}, 0);
        System.out.println(b);
        int[] move = new MachinePlayer(1).getMove(b);
        System.out.println(Arrays.toString(move));
    }

    @Test
    public void optimalMoveTest4() {
        Board b = new Board();
        b.makeMove(new int[]{1, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 0}, 1);
        b.makeMove(new int[]{0, 0, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 2}, 1);
        b.makeMove(new int[]{0, 2, 0, 0}, 0);
        b.makeMove(new int[]{0, 0, 0, 1}, 1);
        b.makeMove(new int[]{0, 1, 0, 1}, 0);
        b.makeMove(new int[]{0, 1, 1, 0}, 1);
        b.makeMove(new int[]{1, 0, 0, 1}, 0);
        b.makeMove(new int[]{0, 1, 1, 1}, 1);
        b.makeMove(new int[]{1, 1, 0, 1}, 0);
        System.out.println(b);
        int[] move = new MachinePlayer(1).getMove(b);
        System.out.println(Arrays.toString(move));
    }

    @Test
    public void optimalMoveTest5() {
        Board b = new Board();
        b.makeMove(new int[]{1, 1, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 0, 0}, 1);
        b.makeMove(new int[]{0, 0, 0, 0}, 0);
        b.makeMove(new int[]{0, 0, 0, 2}, 1);
        b.makeMove(new int[]{0, 2, 0, 2}, 0);
        b.makeMove(new int[]{0, 2, 0, 1}, 1);
        b.makeMove(new int[]{0, 1, 0, 1}, 0);
        b.makeMove(new int[]{0, 1, 1, 2}, 1);
        b.makeMove(new int[]{1, 2, 0, 2}, 0);
        b.makeMove(new int[]{0, 2, 2, 1}, 1);
        b.makeMove(new int[]{2, 1, 0, 2}, 0);
        b.makeMove(new int[]{0, 2, 1, 1}, 1);
        b.makeMove(new int[]{1, 0, 1, 1}, 0);
        b.makeMove(new int[]{1, 1, 2, 0}, 1);
        b.makeMove(new int[]{2, 0, 1, 1}, 0);
        System.out.println(b);
        int[] move = new MachinePlayer(1).getMove(b);
        System.out.println(Arrays.toString(move));
    }
}
