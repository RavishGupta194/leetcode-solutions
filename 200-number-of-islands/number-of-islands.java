class Solution {
    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        Queue<int[]> q = new LinkedList<>();

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == '1') {

                    count++;

                    q.add(new int[]{i, j});
                    grid[i][j] = '0';

                    while(!q.isEmpty()) {

                        int[] curr = q.poll();

                        int x = curr[0];
                        int y = curr[1];

                        for(int k = 0; k < 4; k++) {

                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if(nx >= 0 && nx < m &&
                               ny >= 0 && ny < n &&
                               grid[nx][ny] == '1') {

                                q.add(new int[]{nx, ny});
                                grid[nx][ny] = '0';
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}