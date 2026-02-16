import java.io.*;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.sound.sampled.*;
public class Game {
    static final char [] entities = {'#','█', ' ', 'D','!','^', '?','~','|', '>'};//player0, wall1, road2, Debris3, !4 is door for ccms while ^5 is a door for cas and ?6 is a door for cc, ~7 represents water, | represents cracks, > last door
    static char[][] grid;
    static boolean[][] visited;
    static int playerRow, playerCol;
    static final char TEACHER = 'B';
    static final char TEACHER2 = 'E';
    static final char GUARD = 'G';
    static final char FLAG = '*';
    static final char WIND = '@';
    static final char STUDENT ='P';
    static int temp1, temp2;
    static int num, num1, num2, num3, num4, num5, num6;
    static int fill;
    static int eq,cc,cas;
    static int count1;
    static Game game = new Game();
    static int z = 1;
       
   

    public static void main(String[] args) {
        Random r = new Random();

        
        initializeGrid("cnsc3.txt");
        
        randomSpawn();
        num = generateRandomNumber();
        num1 = generateRandomNumber();
        num2 = generateRandomNumber();
        num3= generateRandomNumber();
        num4 = generateRandomNumber();
        num5 = generateRandomNumber();
        num6 = generateRandomNumber();
        fill = r.nextInt(100);
        eq = r.nextInt(100);
        cc = r.nextInt(100);
        cas = r.nextInt(100);
        count1 = r.nextInt(20);
        
        game.gameStart();
        if(fill < 20) {
            System.out.println("its flooding in cbpa Area!");
        }
        
        ScheduledExecutorService delay = Executors.newScheduledThreadPool(1);
        delay.scheduleAtFixedRate(() -> {
            placeRandomDebris(30); 
        }, 0, 1, TimeUnit.MINUTES); // to generate random debris every min
        ScheduledExecutorService delay2 = Executors.newScheduledThreadPool(1);
        delay2.scheduleAtFixedRate(() -> {
            placeRandomCracks(40); 
        }, 0, 1, TimeUnit.MINUTES); // to generate random cracks every min
        gameLoop(); 
        

        
    }

    static void randomSpawn() {
        Random random = new Random();
        int row, col;
        do {
            row = random.nextInt(80) + 2;
            col = random.nextInt(178) + 1;
        } while (!isValidMove(row, col));

        playerRow = row;
        playerCol = col;
         if(z==1 && isValidMove(row, col)){
            grid[row-1][col+1] = 'x';
            grid[row][col+1] = 'x';
            grid[row][col-1] = 'x';
            grid[row+1][col-1] = 'x';
            grid[row-1][col] = 'x';  
            grid[row-1][col-1] = 'x';     
            grid[row+1][col+1] = 'x';
            grid[row][col-2] = 'x';
            grid[row][col+2] = 'x'; 
            grid[row-1][col-2] = 'x'; 
            grid[row+1][col-2] = 'x'; 
            grid[row-1][col+2] = 'x'; 
            grid[row+1][col+2] = 'x'; 
            
         }
        
        grid[playerRow][playerCol] = entities[0]; 
        temp1 = playerRow;
        temp2 = playerCol;
        temp1++; // spawns flag beneath 
        
        grid[temp1][temp2] = FLAG;
        if (grid[playerRow][playerCol] != FLAG) {  
            grid[temp1][temp2] = FLAG;  
        }
        grid[temp1][temp2] = FLAG;
        
        /*if(z==0) {
            grid[row-1][col+1] = ' ';
            grid[row][col+1] = ' ';
            grid[row][col-1] = ' ';
            grid[row+1][col-1] = ' ';
            grid[row-1][col] = ' ';  
            grid[row-1][col-1] = ' ';     
            grid[row+1][col+1] = ' ';
            grid[row][col-2] = ' ';
            grid[row][col+2] = ' '; 
            grid[row-1][col-2] = ' '; 
            grid[row+1][col-2] = ' '; 
            grid[row-1][col+2] = ' '; 
            grid[row+1][col+2] = ' '; 
         }*/
      
    }
    // method to spawn entities 
    static void guideSpawn() {
        grid[3][60] = GUARD;
        grid[3][148] = GUARD;
        grid[11][143] = TEACHER;
        grid[23][101] = TEACHER2;
        grid[46][42] = STUDENT;
        grid[70][52] = STUDENT;
        grid[76][142] = STUDENT;
        grid[39][145] = STUDENT;
        

        if (fill < 20 && count1<50) {
            if(count1 == 50) {
                System.out.println("no more flood in cbpa area");
            }
            if(count1 > 45 && count1 < 50) {
                System.out.println("It looks like the flood will disappear soon near the cbpa area!");
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][26] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][27] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][28] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][29] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][26] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][27] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][28] = '~';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][30] = '~';
            }
            for (int i = 0; i <= 80; i++) {
                grid[74][i] = '~';
            }
            for (int i = 0; i <= 80; i++) {
                grid[75][i] = '~';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][69] = '~';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][70] = '~';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][71] = '~';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][72] = '~';
            }
            for (int i = 130; i <= 179; i++) {
                grid[77][i] = '~';
            }
            for (int i = 130; i <= 179; i++) {
                grid[78][i] = '~';
            }
            for (int i = 130; i <= 179; i++) {
                grid[79][i] = '~';
            }
            for (int i = 102; i <= 162; i++) {
                grid[83][i] = '~';
            }
            for (int i = 102; i <= 162; i++) {
                grid[84][i] = '~';
            }
            for (int i = 102; i <= 162; i++) {
                grid[85][i] = '~';
            }
           
        }
        else {
            
            for (int i = 22; i <= 73; i++) {
                grid[i][26] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][27] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][28] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][29] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][26] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][27] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][28] = ' ';
            }
            for (int i = 22; i <= 73; i++) {
                grid[i][30] = ' ';
            }
            for (int i = 0; i <= 80; i++) {
                grid[74][i] = ' ';
            }
            for (int i = 0; i <= 80; i++) {
                grid[75][i] = ' ';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][69] = ' ';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][70] = ' ';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][71] = ' ';
            }
            for (int i = 77; i <= 95; i++) {
                grid[i][72] = ' ';
            }
            for (int i = 130; i <= 179; i++) {
                grid[77][i] = ' ';
            }
            for (int i = 130; i <= 179; i++) {
                grid[78][i] = ' ';
            }
            for (int i = 130; i <= 179; i++) {
                grid[79][i] = ' ';
            }
            for (int i = 102; i <= 162; i++) {
                grid[83][i] = ' ';
            }
            for (int i = 102; i <= 162; i++) {
                grid[84][i] = ' ';
            }
            for (int i = 102; i <= 162; i++) {
                grid[85][i] = ' ';
            }
        }
        
        
        if(eq < 40) {
            grid[38][161] = 'D';
        }
        if(cc < 40) {
           for(int i = 4; i < 61 ; i++) {
            for(int j = 80; j < 95; j++) {
                grid[j][i] = 'D';
                grid[j][i] = '|';
                grid[j][i] = 'D';
                grid[j][i] = '|';
                grid[j][i] = 'D';
                grid[j][i] = '|';
                grid[j][i] = 'D';
                grid[j][i+2] = '|';
            }
            }
        }
        if(cas<50) {
            for(int i = 147; i< 179; i++){
                for(int j = 65 ; j<74; j++)
                grid[j][i] = '|';
            }
        }
        
    }

    private static void generateRandomGrid(int rows, int cols) {
        Random rand = new Random();
        grid = new char[rows][cols];
        visited = new boolean[grid.length][grid[0].length];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (rand.nextInt(20) < 2) {
                    grid[row][col] = entities[1];
                } else {
                    grid[row][col] = entities[2];
                }
            }
        }

        grid[rows - 1][cols - 1] = entities[4];
    }

    private static void gameLoop() {
        while (true) {
            print();
            char move = getInput();
            if (move == 'q') break;
            isValidMove(playerRow, playerCol);
            movePlayer(move);
        }
    }

    private static void print() {
        for(int i = 0; i<10;i++) {
            System.out.println();
        }
        for (char[] row : grid) {
            System.out.println(new String(row));
        }
        boolean found = false;
        System.out.println("Use wasd keys to move, 'p' to diplay your position, 'f' to call flag, 'x' to ignore path, 'q' to quit.");
        
       
    }
    private static void printC() {
       
        for(int i = 0; i<10;i++) {
            System.out.println();
        }
        for (char[] row : grid) {
            System.out.println(new String(row));
        }
        boolean found = false;
        System.out.println("Use WASD to move, 'q' to quit.");
        if (showPath(grid, playerRow, playerCol, entities[4],visited)) {
            System.out.println("Solved!");
            found = true;
        }
        else {
            System.out.println("It seems that the path is blocked, press f to call for flag");
        }  
        resetVisitedArray();
    }
    private static void printD() {
        for(int i = 0; i<10;i++) {
            System.out.println();
        }
        for (char[] row : grid) {
            System.out.println(new String(row));
        }
        boolean found = false;
        System.out.println("Use WASD to move, 'q' to quit.");
        if (showPath(grid, playerRow, playerCol, entities[5],visited)) {
            System.out.println("Solved!");
            found = true;
        }
        else {
            System.out.println("It seems that the path is blocked, press f to call for flag");
        }  
        resetVisitedArray();
    }
    private static void printE() {
        for(int i = 0; i<10;i++) {
            System.out.println();
        }
        for (char[] row : grid) {
            System.out.println(new String(row));
        }
        boolean found = false;
        System.out.println("Use WASD to move, 'q' to quit.");
        if (showPath(grid, playerRow, playerCol, entities[6],visited)) {
            System.out.println("Solved!");
            found = true;
        }
        else {
            System.out.println("It seems that the path is blocked, press f to call for flag");
        }  
        resetVisitedArray();
    }

    private static char getInput() {
       
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String input = reader.readLine().trim();
            return input.isEmpty() ? ' ' : input.charAt(0);
        } catch (IOException e) {
            return ' ';
        }
    }
    static int generateRandomNumber() {
        Random random = new Random();
        int randomNum = 0;
        while(randomNum < 10){
            randomNum = random.nextInt(100);
        }
        return randomNum;
    }
    static void generateEsTime(double num){
        double speed = 0.1;
        num /= speed;
        int time = (int)(num / 60);
        System.out.println("it took you " + time + "hr/s to reach your deestination");
    }

    private static void movePlayer(char direction) {
        count1++;
        int newRow = playerRow, newCol = playerCol;
       
    
        Graph loc = new Graph(true, true);
        Vertex sirB = loc.addVertex("Sir Bryan");
        Vertex mamE = loc.addVertex("Ma'am Espeso");
        Vertex student = loc.addVertex("Officer");
        Vertex player = loc.addVertex("PLAYER");
        Vertex guard = loc.addVertex("Guard");
        Vertex CAS = loc.addVertex("CAS");
        Vertex CCMS = loc.addVertex("CCMS");
        Vertex CC = loc.addVertex("Covered Court");
        loc.addEdge(player, sirB, num, entities[4]);
        loc.addEdge(player, mamE, num1, entities[5]);
        loc.addEdge(player, guard, num2, entities[6]);
        /*  */
        Graph loc2 = new Graph(true,true);
        CAS = loc2.addVertex("CAS");
        CCMS = loc2.addVertex("CCMS");
        CC = loc2.addVertex("Covered Court");
        player = loc2.addVertex("player");
        loc2.addEdge(player, CCMS, num3, entities[4]);//!
        loc2.addEdge(player, CAS, num4, entities[5]);//^
        loc2.addEdge(player, CC, num5, entities[6]);//?
        //lalagyan pa ng condition
        
        switch (direction) {
            case 'w': newRow--; break;
            case 's': newRow++; break;
            case 'a': newCol--; break;
            case 'd': newCol++; break;
            case 'x': clearPath(); break;
            case 'p': 
                System.out.println("Character is at (" + newRow + ", " + newCol + ")");
                return;
            case 'm': 
                loc.print();
                return;
            case'f': 
                temp1 = playerRow;
                temp2 = playerCol;
                temp1++; // spawns flag beneath 
                
                grid[temp1][temp2] = FLAG;
                if (grid[playerRow][playerCol] != FLAG) {  
                    grid[temp1][temp2] = FLAG;  
                }
                grid[temp1][temp2] = FLAG;
                System.out.println("flag is here!");
                return;
            case 'n' : loc2.print(); return;
            case '1' : 
              System.out.println("Teleport near cas Door");
                grid[playerRow][playerCol] = entities[2];
                playerRow = 71;
                playerCol = 151;
                grid[playerRow][playerCol] = entities[0];
            
            return;
            case '2' : 
              System.out.println("Teleport near ccms Door");
              grid[playerRow][playerCol] = entities[2];
              playerRow = 38;
              playerCol = 155;
              grid[playerRow][playerCol] = entities[0];
            
            return;
            case '3' : 
              System.out.println("Teleport near cc Door");
              grid[playerRow][playerCol] = entities[2];
              playerRow = 78;
              playerCol = 15;
              grid[playerRow][playerCol] = entities[0];
            
            return;
            case '4': System.out.println(count1);
            default: System.out.println("Invalid move"); return;
        }
        
       
        boolean teacher = false;
        boolean teacher2 = false;
        boolean guard2 = false;
        boolean door = false;
        boolean door2 = false;
        boolean door3 = false;
        boolean door4 = false;
    
        
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == TEACHER) {
                    teacher = true;
                } else if (grid[i][j] == TEACHER2) {
                    teacher2 = true;
                } else if (grid[i][j] == GUARD) {
                    guard2 = true;
                }
                else if (grid[i][j] == entities[4]) {
                    door = true;
                }
                else if (grid[i][j] == entities[5]) {
                    door2 = true;
                }
                else if (grid[i][j] == entities[6]) {
                    door3 = true;
                }
                else if (grid[i][j] == entities[9]) {
                    door4 = true;
                }
            }
        }
        if (!door && !door2 && !door3) {
            System.out.println("No more safe place! ask a student who may know the last door!");
            
        }
        if (!door && !door2 && !door3 && !door4) {
            System.out.println("No more safe place! Game over!");
            System.exit(0);
        }
    
        
        if (!teacher && !teacher2 && !guard2) {
            System.out.println("No teachers or guards found! you need to find the safeplace on your own now.");
        }
        
        if (!isValidMove(newRow, newCol)) {
            System.out.println("You can't move in flood, debris, wall, or cracks, its too dangerous!");
            return;
        }
       
    
        if (grid[newRow][newCol] == WIND) {
            Random rand = new Random();
            int randRow, randCol;
    
            
            do {
                randRow = rand.nextInt(grid.length);
                randCol = rand.nextInt(grid[0].length);
            } while (!isValidMove(randRow, randCol));
    
            
            grid[playerRow][playerCol] = entities[2];  
            playerRow = randRow;
            playerCol = randCol;
            grid[playerRow][playerCol] = entities[0];  
    
            System.out.println("The wind carried you to a new location!");
            return;  
        }
    
        char x = ' ';
        if (grid[newRow][newCol] == FLAG) {
            System.out.println("Hi, pick a number which character would you like to visit?");
            System.out.println("1) Sir Bryan (CCMS)");
            System.out.println("2) Maam Espeso (CAS)");
            System.out.println("3) Guard (Covered Court)");
            System.out.println("4) The closest teacher/closest path");
            x = getInput();
            resetVisitedArray();

            switch (x) {
                case '1':
                    if (showPath(grid, playerRow, playerCol, TEACHER, visited)) {
                        System.out.println("There is a path");
                    } else {
                        System.out.println("Sorry, there is no available path.");
                        System.out.println("press 'f' again if you need help!");
                    }
                    break;
                case '2':
                    if (showPath(grid, playerRow, playerCol, TEACHER2, visited)) {
                        System.out.println("There is a path");
                    } else {
                        System.out.println("Sorry, there is no available path.");
                        System.out.println("press 'f' again if you need help!");
                    }
                    break;
                case '3':
                    if (showPath(grid, playerRow, playerCol, GUARD, visited)) {
                        System.out.println("There is a path");
                    } else {
                        System.out.println("Sorry, there is no available path.");
                        System.out.println("press 'f' again if you need help!");
                    }
                    break;
                    case '4': 
                    if(num < num1 && num < num2) {
                        if (showPath(grid, playerRow, playerCol, TEACHER, visited)){
                            System.out.println("There is a path");
                            System.out.println("Sir Bryan is " + num + "m away from you, maam espeso " + num1 + "m, while the Guard " + num2 +"m");
                           
                            System.out.println("Sir Bryan has the closest distance with " + num + "m");
                            System.out.println("Dont forget to press 'f' again if you need help!");
                        } else{
                            System.out.println("No path! , press f again to find new paths!");
                        }
                    } else if (num1 < num2 && num1 < num) {
                        if (showPath(grid, playerRow, playerCol, TEACHER2, visited)) {
                            System.out.println("There is a path");
                            System.out.println("Sir Bryan is " + num + "m away from you, maam espeso " + num1 + "m, while the Guard " + num2 +"m");
                            System.out.println("Maam Espeso has the closest distance with " + num1 + "m");   
                            System.out.println("Dont forget to press 'f' again if you need help!");
                        } else{
                            System.out.println("No path! , press f again to find new paths!");
                        }
                    }
                    else{
                        if (showPath(grid, playerRow, playerCol, GUARD, visited)){
                        System.out.println("There is a path");
                        System.out.println("Sir Bryan is " + num + "m away from you, maam espeso " + num1 + "m, while the Guard " + num2 +"m");
                        System.out.println("Guard has the closest distance with " + num2 + "m");
                        System.out.println("Dont forget to press 'f' again if you need help!");
                    } else{
                        System.out.println("No path! , press f again to find new paths!");
                    }
                    }
                    break;
                    
                default:
                    System.out.println("ok?");
            }
        }
        boolean pathFound = false;
        if(grid[newRow][newCol] == STUDENT) {
            System.out.println("Hi, what's the problem? is your path towards the evacuation center Blocked?");
            System.out.println("I'm a Officer, I know a safe place ");
            System.out.println("1: Can you guide me to a safe place?");
            x = getInput();
            switch (x) {
                case '1':
                resetVisitedArray();
                if (showPath(grid, playerRow, playerCol, entities[9], visited)) {
                    System.out.println("It will take you " + num6 + " meters to reach your destination");
                }
                    break;
                default:
                    throw new AssertionError();
            }
            
            
        }
        
        if (grid[newRow][newCol] == TEACHER || grid[newRow][newCol] == TEACHER2 || grid[newRow][newCol] == GUARD) {
           
            if (grid[newRow][newCol] == TEACHER){ System.out.println("It took you " + num + " meters to reach sir Bryan"); generateEsTime(num);}
            if (grid[newRow][newCol] == TEACHER2){ System.out.println("It took you " + num2 + " meters travel  to reach Maam Espeso"); generateEsTime(num2);}
            if (grid[newRow][newCol] == GUARD){ System.out.println("It took you a " + num3 + " meters travel to reach Guard"); generateEsTime(num3);}
            System.out.println("Hi, what's the problem?");
            System.out.println("1: Can you guide me to a safe place?");
            System.out.println("2: Can you show me the closest safe place/closest path?");
            System.out.println("3: Can I know which paths are or not accessible?");
            x = getInput();
            boolean found = false;
            switch (x) {
                case '1': 
                    resetVisitedArray();
                    if (grid[newRow][newCol] == TEACHER){ printC(); System.out.println("Sure, CCMS is " +num3 +" meters way"); found = true; }
                   
                    else if (grid[newRow][newCol] == TEACHER2){  printD(); System.out.println("Sure, CAS is " +num4 +" meters way");found = true; }
                   
                    else if (grid[newRow][newCol] == GUARD){ printE(); System.out.println("Sure, CC is " +num5 +" meters way"); found = true;}
                    else {System.out.println("no path!, you need to go to the other teachers who may know another path!"); found = true;}
                    if(!found) {
                        System.out.println("Oh, it seems there is no path");
                    }
                    break;
                case '2': 
                resetVisitedArray();
                            // Determine the shortest, second shortest, and longest path
                int shortest = Math.min(num3, Math.min(num4, num5));
                int longest = Math.max(num3, Math.max(num4, num5));
                int secondShortest = (num3 + num4 + num5) - (shortest + longest); // get mean

                if (num3 == shortest) { // First choice: num3
                    if (showPath(grid, playerRow, playerCol, entities[4], visited)) {
                        System.out.println("It will take you " + num3 + " meters to reach your destination");
                        pathFound = true;
                    }
                } else if (num4 == shortest) { // First choice: num4
                    if (showPath(grid, playerRow, playerCol, entities[5], visited)) {
                        System.out.println("It will take you " + num4 + " meters to reach your destination");
                        pathFound = true;
                    }
                } else { // First choice: num5
                    if (showPath(grid, playerRow, playerCol, entities[6], visited)) {
                        System.out.println("It will take you " + num5 + " meters to reach your destination");
                        pathFound = true;
                    }
                }

                // If the shortest path is blocked, direct to second path
                if (!pathFound) {
                    System.out.println("The closest safe place seemed blocked, you need to go to a new path!");

                    if (num3 == secondShortest) {
                        if (showPath(grid, playerRow, playerCol, entities[4], visited)) {
                            System.out.println("This is the second closest path");
                            pathFound = true;
                        }
                    } else if (num4 == secondShortest) {
                        if (showPath(grid, playerRow, playerCol, entities[5], visited)) {
                            System.out.println("This is the second closest path");
                            pathFound = true;
                        }
                    } else {
                        if (showPath(grid, playerRow, playerCol, entities[6], visited)) {
                            System.out.println("This is the second closest path");
                            pathFound = true;
                        }
                    }
                }

                // If both shortest and second shortest paths are blocked, we'll take the longest path
                if (!pathFound) {
                   // System.out.println("It seems that the two closest paths are not available, this is the longest path");

                    if (num3 == longest) {
                        showPath(grid, playerRow, playerCol, entities[4], visited);
                        System.out.println("It seems that the two closest paths are not available, this is the longest path");
                        pathFound = true;
                    } else if (num4 == longest) {
                        showPath(grid, playerRow, playerCol, entities[5], visited);
                        System.out.println("It seems that the two closest paths are not available, this is the longest path");
                        pathFound = true;
                    } else {
                        showPath(grid, playerRow, playerCol, entities[6], visited);
                        System.out.println("It seems that the two closest paths are not available, this is the longest path");
                        pathFound = true;
                    }
                }
                if (!pathFound) {
                    System.out.println("no more path! look for the officer whose evacuating the students! he may know a path");
                }


                    
                    return;
                    case '3' : if(door && door2 && door3 ) {
                        System.out.println("All paths are available");
                    }
                    if(!door) {
                        System.out.println("Path to CCMS is not safe!");
                    }
                    if(!door2) {
                        System.out.println("Path to CAS is not safe");
                    }
                    if(!door3) {
                        System.out.println("Path to CC is not safe");
                    }
                    return;
                default: 
                    System.out.println("Invalid choice.");
            }
        }
    
       
        if (grid[newRow][newCol] == entities[4]) {
            System.out.println("Congratulations! You've entered the evacuation center and won the game!");
            System.out.println("A " + num3 + " meters adventure");
            generateEsTime(num3);
            game.end();
            x= getInput();
            
            switch(x) { case 'y':
                return;
                case 'x':
                String devs = """
╔══════════════════════════════════╗
║                                  ║
║   🎮 THANKS FOR PLAYING! 🎮        ║
║                                  ║
║        Developed by:             ║
║     🔹 Clifford Gerona            ║
║     🔹 Katrinca Ibita             ║
║     🔹 Kyle Romero                ║
║     🔹 Jonaz Sarion               ║ 
║                                  ║
╚══════════════════════════════════╝
""";

System.out.println(devs);
                System.exit(0);
                return;
            }
        }
        if(grid[newRow][newCol] == entities[5] ) {
            System.out.println("Congratulations! You've entered the evacuation center and won the game!");
            System.out.println("A " + num4 + " meters adventure");
            
            generateEsTime(num4);
            game.end();
            x= getInput();
            
            switch(x) { case 'y':
                return;
                case 'x':
                String devs = """
╔══════════════════════════════════╗
║                                  ║
║   🎮 THANKS FOR PLAYING! 🎮        ║
║                                  ║
║        Developed by:             ║
║     🔹 Clifford Gerona            ║
║     🔹 Katrinca Ibita             ║
║     🔹 Kyle Romero                ║
║     🔹 Jonaz Sarion               ║ 
║                                  ║
╚══════════════════════════════════╝
""";

System.out.println(devs);
                System.exit(0);
                return;
            }
        }
        if(grid[newRow][newCol] == entities[9] ) {
            System.out.println("Congratulations! You've entered the evacuation center and won the game!");
            System.out.println("A " + num6 + " meters adventure");
            
            generateEsTime(num6);
            game.end();
            x= getInput();
            
            switch(x) { case 'y':
                return;
                case 'x':
                String devs = """
╔══════════════════════════════════╗
║                                  ║
║   🎮 THANKS FOR PLAYING! 🎮        ║
║                                  ║
║        Developed by:             ║
║     🔹 Clifford Gerona            ║
║     🔹 Katrinca Ibita             ║
║     🔹 Kyle Romero                ║
║     🔹 Jonaz Sarion               ║ 
║                                  ║
╚══════════════════════════════════╝
""";

System.out.println(devs);
                System.exit(0);
                return;
            }
        }
      
        if( grid[newRow][newCol] == entities[6]){
            System.out.println("Congratulations! You've entered the evacuation center and won the game!");
            System.out.println("A " + num5 + " meters adventure");
            generateEsTime(num5);
            game.end();
            x= getInput();
            switch(x) { case 'y':
                return;
                case 'x':
                String devs = """
╔══════════════════════════════════╗
║                                  ║
║   🎮 THANKS FOR PLAYING! 🎮        ║
║                                  ║
║        Developed by:             ║
║     🔹 Clifford Gerona            ║
║     🔹 Katrinca Ibita             ║
║     🔹 Kyle Romero                ║
║     🔹 Jonaz Sarion               ║ 
║                                  ║
╚══════════════════════════════════╝
""";

System.out.println(devs);
                System.exit(0);
                return;
            }
        }
    
        //movement
        grid[playerRow][playerCol] = entities[2];  // yung dinaanan
        playerRow = newRow;
        playerCol = newCol;
        grid[playerRow][playerCol] = entities[0];  // update player
    
        // forflag
        /* 
        if (grid[playerRow][playerCol] != FLAG) {
            grid[temp1][temp2] = FLAG;
        }*/
        if (grid[playerRow][playerCol] != TEACHER || grid[playerRow][playerCol] != TEACHER2 || grid[playerRow][playerCol] != GUARD) {
            guideSpawn();
           
        }
        
    }
    
    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < grid.length && col >= 0 && col < grid[row].length  && grid[row][col] != entities[7] && grid[row][col] != entities[1] && grid[row][col] != entities[3] && grid[row][col] != entities[8]
               && (grid[row][col] != entities[2] || grid[row][col] != entities[4] || grid[row][col] != TEACHER || grid[row][col] != TEACHER2 || grid[row][col] != GUARD);
    }
    

    private static void placeRandomDebris(int count) {
       
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            int row, col;
            do {
                row = rand.nextInt(grid.length);
                col = rand.nextInt(grid[0].length);
            } while (grid[row][col] != entities[2] && grid[row][col] != entities[4] && grid[row][col] != TEACHER && grid[row][col] != TEACHER2  && grid[row][col] != GUARD);
            grid[row][col] = entities[3];
        }
        System.out.println("Earthquake occurred, watch out for debris!");
        sound("earthquake.wav");
        
    }
    private static void clearPath() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == '.') {
                    grid[row][col] = entities[2];// this replaces the path with road
                }
            }
        }
        System.out.println("Path removed! You are free to explore on your own.");
    }
    
    private static void placeRandomCracks(int count) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            int row, col;
            do {
                row = rand.nextInt(grid.length);
                col = rand.nextInt(grid[0].length);
            } while (grid[row][col] != entities[2] && grid[row][col] != entities[4] && grid[row][col] != TEACHER && grid[row][col] != TEACHER2  && grid[row][col] != GUARD);
            grid[row][col] = '|';
        }
        System.out.println("also watchout for cracks!");
        sound("musicgame.wav");
    }
 
    public static boolean traverse(char[][] grid, int row, int col, char DOOR) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length || grid[row][col] == entities[1] || grid[row][col] == entities[3] || grid[row][col] == '.') {
            return false;
        }

        if (grid[row][col] == DOOR) {
            return true;
        }
        if (grid[row][col] == TEACHER) {
            return true;
        }

        if(isValidMove(row, col-1)) {
            if (traverse(grid, row, col - 1, DOOR)) return true;
        }
        if(isValidMove(row, col+1)) {
            if (traverse(grid, row, col + 1,  DOOR)) return true;
        }
        if(isValidMove(row-1, col)) {
            if (traverse(grid, row - 1, col, DOOR)) return true;
        }if(isValidMove(row+1, col)) {
            if (traverse(grid, row + 1, col, DOOR)) return true;
        }
       
        //dfs di namuna gagamitin
        grid[row][col] = entities[2];
        return false;
    }
    public static boolean showPath(char[][] grid, int row, int col, char target, boolean[][] visited) {
        resetVisitedArray();
        int rows = grid.length;
        int cols = grid[0].length;
    
        int[] dRow = {-1, 1, 0, 0};  // Recursive backtracking Up, Down, Left, Right
        int[] dCol = {0, 0, -1, 1};  
    
        Queue<int[]> queue = new LinkedList<>();
        Map<String, int[]> parent = new HashMap<>();
    
        queue.add(new int[]{row, col});
        visited[row][col] = true;
        parent.put(row + "," + col, null); 
    
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int curRow = current[0];
            int curCol = current[1];
    
            // If the target (DOOR) is found, reconstruct the path
            if (grid[curRow][curCol] == target) {
                reconstructPath(grid, parent, curRow, curCol);
                return true;
            }
    
            // Explores all four directions
            for (int i = 0; i < 4; i++) {
                int newRow = curRow + dRow[i];
                int newCol = curCol + dCol[i];
    
                if (isValidMove(newRow, newCol) && !visited[newRow][newCol]) {
                    queue.add(new int[]{newRow, newCol});
                    visited[newRow][newCol] = true;
                    parent.put(newRow + "," + newCol, new int[]{curRow, curCol});  
                }
            }
        }
    
        return false;  // No path found
    }
    
    // 
    private static void reconstructPath(char[][] grid, Map<String, int[]> parent, int row, int col) {
        while (parent.get(row + "," + col) != null) {
            int[] prev = parent.get(row + "," + col);
            row = prev[0];
            col = prev[1];
    
            if (grid[row][col] != TEACHER && grid[row][col] != entities[4]  && grid[row][col] != entities[5] && grid[row][col] != entities[6]) {
                grid[row][col] = '.';  // the path
            }
        }
    }
    //method for txtfilemap
    private static void initializeGrid(String filename) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(filename), "UTF-8"))) {
            String line;
            int rows = 0;
            int cols = 0;
            List<String> lines = new ArrayList<>();
    
           
            while ((line = reader.readLine()) != null) {
                lines.add(line);
                rows++;
                cols = Math.max(cols, line.length());
            }
    
           
            grid = new char[rows][cols];
            visited = new boolean[rows][cols];
    
            
            for (int row = 0; row < rows; row++) {
                line = lines.get(row);
                for (int col = 0; col < cols; col++) {
                    if (col < line.length()) {
                        grid[row][col] = line.charAt(col);
                    } else {
                        grid[row][col] = ' '; 
                    }
                    visited[row][col] = false; 
                    if (grid[row][col] == entities[0]) {
                        playerRow = row;
                        playerCol = col;
                    }
                }
            }
    
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
       
    }
    
    private static void resetVisitedArray() {
        for (int i = 0; i < visited.length; i++) {
            Arrays.fill(visited[i], false);
        }
    }
    private void end(){
        String na = """
                                           -%=                             
                                        .%%%%%%%.                          
                                      *%%%%%%%%%%%*                        
                                   .%%%%%%%%%%%%%%%%%:                     
                                 *%%%%%%%%%%%%%%%%%%%%%#                   
                              -%%%%%%%+           +%%%%%%%=                
                            %%%%%*.  := * :    =-:    .*%%%%%.             
                         =%%%%%   % *  +=  @  +    - -+:  %%%%%=           
                      .%%%%%*   #-*@ :  .+++*+*+.  :+:.:    *%%%%%:        
                    *%%%%%%  *:  =  =*      @-     *+  +-=    %%%%%%#      
                 :%%%%%%%# :.: = :+       .*.:=       +: - *:= *%%%%%%%:   
               *%%%%%%%%* :.= : *        -+...-+        +  .% + +%%%%%%%%# 
              -%%%%%%%%*  @   =.        ==.. ..:*        .+ =    +%%%%%%%%=
               %%%%%%%% .*=  +         *-.#-.....%         +  =-  %%%%%%%% 
               .%%%%%%-     .:        %:..%  .....@        ..*  + -%%%%%%. 
                +%%%%%  *:+ %        %......::.....@        % * +  %%%%%*  
                 %%%%% : +  =       @......-*-......@       = + .: %%%%%   
                 :%%%%   == =      @........:....:...@      = +=*: %%%%:   
                  %%%% .%.  #     @@...%..::@-:.:*****@     # =    %%%%    
                   %%%:  #= =.   @..%@@:.:   = .:.-:+:.%    =   . .%%%     
                   *%%#   .= *  %....@:..:-- :-=...:-...#  * @%.  *%%#     
                    %%%- @- - *@@@@@@@@@@@@@@@@@@@@@@@@@@@* + .+ :%%%      
                    -%%%   :+. +                         + +  #  %%%-      
                     #%%%.    .: #                     # -*: %  %%%#       
                      %%%%= --*    *:               :*  . -.- -%%%%        
                      +%%%%%          .##:     :#%.          %%%%%+        
                       %%%%%%%.  :=.=+     : : :   +-.=:  .%%%%%%%         
                       :%%%%%%%%*  .=*:  =: +.:.: :*-.  *%%%%%%%%:         
                        #%%%%%%%%%%%+      . .      =%%%%%%%%%%%#          
                         %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%           
                        -%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%=                            
                                                    """;

System.out.println(na);

String message = """
███████████████████████████████████
█                                  █
█   ███   YOU HAVE REACHED  ███    █
█   ███   THE EVACUATION    ███    █
█   ███   CENTER AND WON!   ███    █
█                                  █
███████████████████████████████████
█                                  █
█   [ Y ] EXPLORE MORE             █
█   [ X ] EXIT GAME                █
█                                  █
███████████████████████████████████
""";

System.out.println(message);


    } private void tut() {
        String tutorial = """
            ╔════════════════════════════════════════╗
            ║          🎮 GAME TUTORIAL 🎮          ║
            ╠════════════════════════════════════════╣
            ║ 🔹 Upon entering the game, a flag (*)  ║
            ║   will be spawned under you.           ║
            ║ 🔹 Press [F] to place a flag.          ║
            ║ 🔹 The flag helps guide you to:        ║
            ║   1️⃣ Teacher(B) -> CCMS(!)             ║
            ║   2️⃣ Teacher2(E) -> CAS(?)             ║
            ║   3️⃣ Guard(G) -> CC(^)                 ║
            ║ 🔹 Option 4️⃣: Closest teacher (m)      ║
            ║ 🔹 Option 5️⃣: Map of all distances     ║
            ╠════════════════════════════════════════╣
            ║ ⚠️ OBSTACLES TO AVOID:                ║
            ║   🌬️ Wind (@) -> Teleports you        ║
            ║   🌊 Water (~) -> Can't pass          ║
            ║   🧱 Debris (D) -> Blocks path        ║
            ║   ⚡ Cracks (|) -> Blocks path        ║
            ╠════════════════════════════════════════╣
            ║                                        ║
            ║ 🔸 If no direct path is found:         ║
            ║   ✔ Closest available teacher first   ║
            ║   ✔ If blocked, try the next best     ║
            ║   ✔ If all paths are blocked, exit    ║
            ╠════════════════════════════════════════╣
            ║ 🏆 OBJECTIVE                           ║
            ║ 🔹 Reach a teacher to be guided to     ║
            ║   safety in an evacuation center.      ║
            ╚════════════════════════════════════════╝
            """;
    
            String tut2 = """
            ──────────────────────────────────────────
            After you spawn in a random location  flag will be placed under 
            Ex: # Player enters 's' to move down
                * Flag (Helper) appears
            ──────────────────────────────────────────
            """;
    
            String tut3 = """
            ──────────────────────────────────────────
            INTERACTING WITH FLAG:
            # Player and flag meet, options appear:
    
            1️⃣ Teacher (B)  -> CCMS (!)
            2️⃣ Teacher2 (E) -> CAS (?)
            3️⃣ Guard (G)    -> CC (^)
            4️⃣ Closest teacher (m)
            5️⃣ Map of all distances
    
            Ex: I choose option 1
            #................   G
                            .   
                   E        B
    
            Press [F] again to call the flag.
            Move: # press 's' (to go down)
                  *
    
            Options show up again...
            ──────────────────────────────────────────
    
            Ex: I choose option 5
            Player -> Teacher1 (80m), Teacher2 (70m), Guard (50m)     
            Guard is the closest.
    
            Call flag again. choose option 4 the closest teacher
            #................G
              E
                               B      
    
            Ex: Path is blocked; no path will be made
            #                      DDD
                                   DGD 
                                   DDD   
            At this moment, you need to go to another teacher.
            ──────────────────────────────────────────
            """;
    
            String tut4 = """
            ──────────────────────────────────────────
            AFTER MEETING WITH GUARD:
            You have 3 options:
            1️⃣ The safe place he knows
            2️⃣ The closest safe place he knows
            3️⃣ How far the user is from each safe zone
    
            Ex: You picked option 1
            #....................         !
                                .
                ?               ^
    
            If you pick option 3:
            Player -> CCMS (30m), CAS (40m), CC (70m)
    
            If you pick option 2:
            Since CCMS is the closest, the player will be directed there.
            #...........!
                ?        
                        ^
            ──────────────────────────────────────────
            """;
    
            System.out.println(tutorial);
            System.out.println(tut2);
            System.out.println(tut3);
            System.out.println(tut4);
    }
    private void aboutUs() {
        String devs = """
╔══════════════════════════════════╗
║                                  ║
║                                  ║
║                                  ║
║        Developed by:             ║
║     🔹 Clifford Gerona            ║
║     🔹 Katrinca Ibita             ║
║     🔹 Kyle Romero                ║
║     🔹 Jonaz Sarion               ║ 
║                                  ║
╚══════════════════════════════════╝
""";

System.out.println(devs);
    }
    
    public static final String RED = "\u001B[31m";

    public static final String RESET = "\u001B[0m";
    private void gameStart() {
        Scanner scanner = new Scanner(System.in);
        

        String start = """

                        ███████╗███╗   ███╗███████╗██████╗  ██████╗ ███████╗███╗   ██╗ ██████╗██╗   ██╗
                        ██╔════╝████╗ ████║██╔════╝██╔══██╗██╔════╝ ██╔════╝████╗  ██║██╔════╝╚██╗ ██╔╝
                        █████╗  ██╔████╔██║█████╗  ██████╔╝██║  ███╗█████╗  ██╔██╗ ██║██║      ╚████╔╝
                        ██╔══╝  ██║╚██╔╝██║██╔══╝  ██╔══██╗██║   ██║██╔══╝  ██║╚██╗██║██║       ╚██╔╝
                        ███████╗██║ ╚═╝ ██║███████╗██║  ██║╚██████╔╝███████╗██║ ╚████║╚██████╗   ██║
                        ╚══════╝╚═╝     ╚═╝╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚══════╝╚═╝  ╚═══╝ ╚═════╝   ╚═╝

                                    ███████╗███████╗ ██████╗ █████╗ ██████╗ ███████╗
                                    ██╔════╝██╔════╝██╔════╝██╔══██╗██╔══██╗██╔════╝
                                    █████╗  ███████╗██║     ███████║██████╔╝█████╗
                                    ██╔══╝  ╚════██║██║     ██╔══██║██╔═══╝ ██╔══╝
                                    ███████╗███████║╚██████╗██║  ██║██║     ███████╗
                                    ╚══════╝╚══════╝ ╚═════╝╚═╝  ╚═╝╚═╝     ╚══════╝


                                     """;


        System.out.println("\n\n\n\n\n\n\n\n\n" + RED + start + RESET);

        System.out.println("WELCOME TO EMERGENCY ESCAPE!");

        System.out.println("A. PLAY" + "\nB. ABOUT US" + "\nC. TUTORIAL \n");

        System.out.print("| ");
        String answer =" ";
        while (!answer.equalsIgnoreCase("a")){
        answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("c")) {
            System.out.println("Welcome user! if this is your first time playing the game! Here are some things that you may want to know. First you need to roam around so that u can look for items, teachers and maybe the evacuation centers,");
            tut();
            System.out.println("A. PLAY" + "\nB. ABOUT US" + "\nC. TUTORIAL \n");
            

        } 
        else if (answer.equalsIgnoreCase("b")) {
            aboutUs();
            System.out.println("A. PLAY" + "\nB. ABOUT US" + "\nC. TUTORIAL \n");

        }else if (answer.equalsIgnoreCase("a")){
           System.out.println("Welcome!");
           
        }
        else {
            System.out.println("invalid");
        }
    }
       
    

 }
 
    public static void sound(String filename) {
        try {
            File soundFile = new File(filename); 
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
    
            
            Thread.sleep(clip.getMicrosecondLength() / 1000);
    
            clip.close();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
           System.err.println("Error playing sound: " + e.getMessage());
    }
 }
}
 

class Graph {
    private ArrayList<Vertex> vertices;
    private boolean isWeighted;
    private boolean isDirected;

    public Graph(boolean inputIsWeighted, boolean inputIsDirected) {
        this.vertices = new ArrayList<Vertex>();
        this.isWeighted = inputIsWeighted;
        this.isDirected = inputIsDirected;
    }
    public Vertex addVertex(String data) {
        Vertex newVertex = new Vertex(data);
        this.vertices.add(newVertex);
        return newVertex;
    }
    public void addEdge(Vertex vertex1, Vertex vertex2, Integer weight, char directions) { //ilalagay sa condition itong dirctions
        if(!this.isWeighted) {
            weight = null;
        }
        vertex1.addEdge(vertex2, weight);
        if(!this.isDirected) {
            vertex2.addEdge(vertex1,weight);
        }

    }
    public void removeEdge(Vertex vertex1, Vertex vertex2) {
        vertex1.removeEdge(vertex2);
        if(!this.isDirected) {
            vertex2.removeEdge(vertex1);
        }

    }
    public void removeVertex(Vertex vertex) {
        this.vertices.remove(vertex);
    }
    public Vertex getByValue(String value) {
        for(Vertex v: this.vertices){
            if(v.getData() == value) {
                return v;
            }
        }
        return null;
    }
    public void print() {
        for(Vertex v:this.vertices) {
            v.print(isWeighted);
        }
    }
    enum Bot {
        T,
        G,
        C,
        B
    }
 
}

 class Vertex {
    private String data;
    private ArrayList<Edge> edges;
    public Vertex(String inputData) {
        this.data = inputData;
        this.edges = new ArrayList<Edge>();
    }
    public void addEdge(Vertex endVertex, Integer weight) {
        this.edges.add(new Edge(this, endVertex, weight));
    }
    public void removeEdge (Vertex endVertex){
        this.edges.removeIf(edge -> edge.getEnd().equals(endVertex));

    }
    public String getData() {
        return this.data;
    }
    public ArrayList<Edge> getEdges() {
        return this.edges;
    }
    public void print(boolean showWeight){
        String message = "";
        if(this.edges.size() == 0) {
          // System.out.println(this.data + "-->");
            return;
        }
        for(int i=0; i< this.edges.size(); i++) {
            if(i == 0) {
                message += this.edges.get(i).getStart().data + " -->  ";
            }
            message += this.edges.get(i).getEnd().data; 
            if(showWeight) {
                message += "  (" + this.edges.get(i).getWeight() + "m) ";
            }
            if(i != this.edges.size() -1) {
                message += ", ";
            }
        }
        System.out.print(message);
    }
   
}

class Edge {
    private Vertex start;
    private Vertex end;
    private Integer weight;

    public Edge(Vertex startV, Vertex endV, Integer inputWeight) {
        this.start = startV;
        this.end = endV;
        this.weight = inputWeight;
    }
    
    public Vertex getStart() {
        return this.start;
    }
    public Vertex getEnd() {
        return this.end;
    }
    public Integer getWeight(){
        return this.weight;
    }
}
