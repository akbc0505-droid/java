int arr[][] = {{1,0}, {0,1}};
        boolean ans = true; 
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]<arr[i+1][j+1]) {
                    ans = false;
                }
            }
        }

        System.out.println(ans);