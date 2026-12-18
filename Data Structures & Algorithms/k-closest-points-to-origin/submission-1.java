class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points, (a,b) -> Double.compare(distance(a), distance(b)));
        int[][] returnPoints = new int[k][2];
        for (int i = 0; i < k; i++){
            returnPoints[i][0] = points[i][0];
            returnPoints[i][1] = points[i][1];
        }
        return returnPoints;
    }

    private double distance(int[] p){
        return Math.sqrt((Math.pow(p[0],2) + Math.pow(p[1],2)));
    }
}
