class Solution {
    public boolean isBoomerang(int[][] points) {
        int x1 = points[0][0], y1 = points[0][1];
        int x2 = points[1][0], y2 = points[1][1];
        int x3 = points[2][0], y3 = points[2][1];

        // Teeno points distinct hone chahiye
        if ((x1 == x2 && y1 == y2) || (x2 == x3 && y2 == y3) || (x1 == x3 && y1 == y3)) {
            return false;
        }

        // Cross-multiplication se check karo ki points ek straight line mein na hon
        return (y2 - y1) * (x3 - x2) != (y3 - y2) * (x2 - x1);
    }
}