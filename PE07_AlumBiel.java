import java.util.Scanner;

public class PE07_AlumBiel {

    //Guarda el nom de l'últim guanyador de la partida, per defecte és nul perquè al principi no se sap
    String lastWinner = null;
    public static void main(String[] args) {
        PE07_AlumBiel p = new PE07_AlumBiel();
        p.principal();
    }

    public void principal() {
        Scanner esc = new Scanner(System.in);
        
        String lastWinner = null;
        boolean playAgain = true; //Boolean per controlar i hi ha una nova partida o no


        //Demanar els noms dels jugadors
        String[] playersArray = playersNames(esc);
        String whitesPlayer = playersArray[0];
        String blacksPlayer = playersArray[1];


        while (playAgain) {
            welcome();

            char[][] board = initializeBoard(); //Inicialitza el tauler
            showBoard(board);

            boolean gameRunning = true;
            boolean turnWhites = true; //Primer torn sempre les blanques


            while(gameRunning){ //Mentre el joc no acabi es repeteix el mètode del moviment
                
                gameRunning = movement(esc, turnWhites, whitesPlayer, blacksPlayer, board);
                
                if(gameRunning){ //Si gameRunning és true el joc continua i canvia de torn
                    turnWhites = !turnWhites; //Canvia el torn
                }
            }

            //Assignem el guanyador segons de qui era el torn quan ha acabat la partida
            if (turnWhites) {
                lastWinner = blacksPlayer;
            }
            else{
                lastWinner = whitesPlayer;
            }

            System.out.print("Començar una nova partida? (s/n): ");
            String answer = esc.nextLine();

            if (!answer.equalsIgnoreCase("s")) { //Si no diu que si es tanca el programa
                playAgain = false; 
            }

            else{ //Si no es respon que si, preguntem si es volen els mateixos jugadors
                System.out.print("Utilitzar els mateixos jugadors? (s/n): ");
                String answerSamePlayers = esc.nextLine();

                if (answerSamePlayers.equalsIgnoreCase("s")) {
                    
                    //El guanyador passa a jugar amb blanques
                    if (lastWinner.equals(whitesPlayer)) {
                        whitesPlayer = lastWinner;
                        blacksPlayer = blacksPlayer;
                    }
                    else{
                        whitesPlayer = lastWinner;
                        blacksPlayer = whitesPlayer;
                    }
                }
                
                else{
                    //Demanem nous jugadors
                    playersArray = playersNames(esc);
                    whitesPlayer = playersArray[0];
                    blacksPlayer = playersArray[1];
                }
            }
        }
    }

    public void welcome(){
        System.out.println("\n----------------------------------------");
        System.out.println("===== BENVINGUT AL JOC DELS ESCACS =====");
        System.out.println("----------------------------------------\n");
    }

    //Demanem el nom dels jugadors
    public String[] playersNames(Scanner esc){
        System.out.println("Introdueix el nom dels jugadors:\n");
        System.out.print("JUGADOR 1 > ");
        String player1 = esc.next();
        esc.nextLine();
        System.out.println();
        System.out.print("JUGADOR 2 > ");
        String player2 = esc.next();
        esc.nextLine();

        System.out.println("\n" + player1 + " jugarà amb blanques");
        System.out.println(player2 + " jugarà amb negres");

        System.out.println("\n--------------------------");
        System.out.println("===== COMENÇA EL JOC =====");
        System.out.println("--------------------------\n");        

        //Retornem els noms
        return new String[]{player1, player2};
    }

    //Mètode per inicialitzar tauler
    public char[][] initializeBoard() {
        char[][] board = new char[8][8];

        board[0] = new char[]{'t','c','a','q','k','a','c','t'};
        board[1] = new char[]{'p','p','p','p','p','p','p','p'};
        board[2] = new char[]{'.','.','.','.','.','.','.','.'};
        board[3] = new char[]{'.','.','.','.','.','.','.','.'};
        board[4] = new char[]{'.','.','.','.','.','.','.','.'};
        board[5] = new char[]{'.','.','.','.','.','.','.','.'};
        board[6] = new char[]{'P','P','P','P','P','P','P','P'};
        board[7] = new char[]{'T','C','A','Q','K','A','C','T'};

        return board;
    }

    //Mètode per mostrar el tauler
    public void showBoard(char[][] board){

        System.out.println("  a b c d e f g h\n");

        //Amb aquest bucle tenim els números del 1 al 8 per indicar les files
        for(int i = 0; i < 8; i++){
            System.out.print((i+1) + " ");
            for(int j = 0; j < 8; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    //Mètode principal pels moviments
    public boolean movement(Scanner esc, boolean turnWhites, String whitesPlayer, String blacksPlayer, char[][] board){
        

        //Missatge de qui és el torn
        if(turnWhites){
            System.out.println("Torn de les blanques: " + whitesPlayer);
        } 
        
        else {
            System.out.println("Torn de les negres: " + blacksPlayer);
        }

        boolean validMovement = false;
        String movement = "";

        //Es demana el moviment fins que sigui vàlid
        while(!validMovement){
            System.out.print("Moviment: ");
            movement = esc.nextLine();
            movement = movement.toLowerCase(); //En cas de que l'usuari escrigui el moviment en majúscules (B7 B7) converteix les lletres a minúscules

            //Si el jugador abandona
            if(movement.equalsIgnoreCase("abandonar")){
                if (turnWhites) {
                    System.out.println(whitesPlayer + " s'ha rendit\n");
                    System.out.println("-------------------------");
                    System.out.println(blacksPlayer.toUpperCase() + " ÉS EL GUANYADOR!!!");
                    lastWinner = blacksPlayer;
                    System.out.println("-------------------------");

                }
                else{
                    System.out.println(blacksPlayer + " s'ha rendit\n");
                    System.out.println("-------------------------");
                    System.out.println(whitesPlayer.toUpperCase() + " ÉS EL GUANYADOR!!!");
                    lastWinner = whitesPlayer;
                    System.out.println("-------------------------");

                }

                return false; //S'acaba el joc

            }

            //Comprovem que el moviment estigui format per 2 lletres, un espai i 2 lletres.
            if(movement.length() != 5 || movement.charAt(2) != ' '){
                System.out.println("MOVIMENT NO PERMÈS. Format correcte: a2 a4 ");
                continue;
            }

            //Convertim les coordenades
            char columnOrigin = movement.charAt(0);
            char rowOrigin = movement.charAt(1);
            char columnDest = movement.charAt(3);
            char rowDest = movement.charAt(4);

            int columnOriginOg = columnOrigin - 'a';
            int columnDestOg = columnDest - 'a';

            int rowOriginOg = Character.getNumericValue(rowOrigin) - 1;
            int rowDestOg = Character.getNumericValue(rowDest) - 1;

            //Comprovem que el moviment és possible (dins el tauler)
            if (columnOriginOg < 0 || columnOriginOg > 7 || columnDestOg < 0 || columnDestOg > 7 || rowOriginOg < 0 || rowOriginOg > 7 || rowDestOg < 0 || rowDestOg > 7) {
                System.out.println("MOVIMENT NO PERMÈS. Caselles fora del rang (a-h, 1-8)");
                continue;
            }

            boolean pieceMoved = false;

            //MOVIMENT PEONS
            //Comprovem tant si és un peó blanc com negre
            if(board[rowOriginOg][columnOriginOg] == 'P' || board[rowOriginOg][columnOriginOg] == 'p'){
                if(pawnMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)){
                    // Moviment correcte
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true; //El moviment és correcte, surt del bucle
                }
                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            //A partir d'aquí fem el mateix amb les altres peces

            //MOVIMENT CAVALLS
            else if(board[rowOriginOg][columnOriginOg] == 'C' || board[rowOriginOg][columnOriginOg] == 'c'){
                if (horseMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)) {
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true;
                }
                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            //MOVIMENT ALFIL
            else if(board[rowOriginOg][columnOriginOg] == 'A' || board[rowOriginOg][columnOriginOg] == 'a'){
                if (bishopMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)) {
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true;
                }

                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            //MOVIMENT TORRE
            else if(board[rowOriginOg][columnOriginOg] == 'T' || board[rowOriginOg][columnOriginOg] == 't'){
                if (towerMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)) {
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true;
                }

                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            //MOVIMENT REINA
            else if(board[rowOriginOg][columnOriginOg] == 'Q' || board[rowOriginOg][columnOriginOg] == 'q'){
                if (queenMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)) {
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true;
                }

                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            //MOVIMENT REI
            else if(board[rowOriginOg][columnOriginOg] == 'K' || board[rowOriginOg][columnOriginOg] == 'k'){
                if (kingMovement(board, rowOriginOg, columnOriginOg, rowDestOg, columnDestOg, turnWhites)) {
                    board[rowDestOg][columnDestOg] = board[rowOriginOg][columnOriginOg];
                    board[rowOriginOg][columnOriginOg] = '.';
                    showBoard(board);
                    validMovement = true;
                }

                else{
                    System.out.println("MOVIMENT NO PERMÈS");
                }
            }

            else{
                System.out.println("MOVIMENT NO PERMÈS. No hi ha cap peça a la casella d'origen.");
            }




            //Cada cop que es mou una peca es comprova si el rei blanc i el negre segueixen vius
            if (pieceMoved) {
                showBoard(board);//Mostrem el tauler actualitzat després de cada moviment
                validMovement = true;

                String player; //String que guarda el nom del jugador actual, per saber a qui li toca
                if (turnWhites) {
                    player = whitesPlayer;
                }
                else{
                    player = blacksPlayer;
                }


                boolean whiteKingExists = false;
                boolean blackKingExists = false;

                for(int i = 0; i < 8; i ++){
                    for(int j = 0; j < 8; j ++){
                        if (board[i][j] == 'K') {
                            whiteKingExists = true;
                        }
                        if (board[i][j] == 'k') {
                            blackKingExists = true;
                        }
                    }
                }

                //Si no existeix el rei blanc vol dir que l'han matat i guanyen les negres
                if (whiteKingExists == false) {
                    System.out.println(blacksPlayer.toUpperCase() + " HA MATAT AL REI DE " + whitesPlayer.toUpperCase());
                    System.out.println("-------------------------");
                    System.out.println(blacksPlayer.toUpperCase() + " ÉS EL GUANYADOR!!!");
                    System.out.println("-------------------------");
                    lastWinner = blacksPlayer;
                    return false; //Acaba la partida
                }

                //Si no existeix el rei negre vol dir que l'han matat i guanyen les blanques
                if (blackKingExists == false) {
                    System.out.println(whitesPlayer.toUpperCase() + " HA MATAT AL REI DE " + blacksPlayer.toUpperCase());
                    System.out.println("-------------------------");
                    System.out.println(whitesPlayer.toUpperCase() + " ÉS EL GUANYADOR!!!");
                    System.out.println("-------------------------");
                    lastWinner = whitesPlayer;
                    return false; //Acaba la partida
                }
            }
        }

        return true;
    }

    
    public boolean pawnMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites) {
        
        //PEONS BLANCS
        if(turnWhites && board[rowOrig][colOrig] == 'P'){

            //Moviment normal (una casella)
            if(colOrig == colDest && rowDest == rowOrig - 1 && board[rowDest][colDest] == '.'){
                return true;
            }

            //Movimient primera tirada (dues caselles)
            else if(colOrig == colDest && rowOrig == 6 && rowDest == 4 && board[5][colDest] == '.' && board[4][colDest] == '.'){
                return true;
            }

            //Que es pugui moure diagonalment per matar
            else if(Math.abs(colDest - colOrig) == 1 && rowDest == rowOrig - 1 && Character.isLowerCase(board[rowDest][colDest])){
                return true;
            }
        } 

        //PEONS NEGRES
        else if(!turnWhites && board[rowOrig][colOrig] == 'p'){

            //Moviment normal (una casella)
            if(colOrig == colDest && rowDest == rowOrig + 1 && board[rowDest][colDest] == '.'){
                return true;
            }

            //Movimient primera tirada (dues caselles)
            else if(colOrig == colDest && rowOrig == 1 && rowDest == 3 && board[2][colDest] == '.' && board[3][colDest] == '.'){
                return true;
            }

            //Que es pugui moure diagonalment per matar
            else if(Math.abs(colDest - colOrig) == 1 && rowDest == rowOrig + 1 && Character.isUpperCase(board[rowDest][colDest])){
                return true;
            }
        } 

        return false;
    }

    public boolean horseMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites){

        //CAVALLS BLANCS
        if (turnWhites && board[rowOrig][colOrig] == 'C') {
            
            //Moviment en L:
            int rowDiff = Math.abs(rowDest - rowOrig); //2 files i una columna
            int colDiff = Math.abs(colDest - colOrig); // 2 columnes i 1 fila


            if ((rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2)) {
                char dest = board[rowDest][colDest];

                //La casella de destí ha d'estar buida (tenir un punt) o que hi hagi una negra
                if (board[rowDest][colDest] == '.' || Character.isLowerCase(board[rowDest][colDest])) {
                    return true;
                }
            }
        }

        //CAVALLS NEGRES
        else if (!turnWhites && board[rowOrig][colOrig] == 'c') {
                
                int rowDiff = Math.abs(rowDest - rowOrig);
                int colDiff = Math.abs(colDest - colOrig);

            if ((rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2)) {
                
                char dest = board[rowDest][colDest];

                //La casella de destí ha d'estar buida (tenir un punt) o que hi hagi una blanca
                if (board[rowDest][colDest] == '.' || Character.isUpperCase(board[rowDest][colDest])) {
                    return true;
                }
            }
        }

        return false;

    }

    public boolean bishopMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites){
        
        int rowDiff = rowDest - rowOrig;
        int colDiff = colDest - colOrig;

        //Moviment de l'alfil en diagonal
        //Amb el Math.abs mirem que la diferència de files i columnes sigui la mateixa
        if (Math.abs(rowDiff) != Math.abs(colDiff)) {
            return false; //Si no és diagonal el moviment no és vàlid
        }

        int rowStep;
        int colStep;

        //Es mou cap abaix
        if (rowDiff > 0) {
            rowStep = 1;
        }
        else{//Es mou cap a dalt
            rowStep = -1;
        }
        //Es mou cap a la dreta
        if (colDiff > 0) {
            colStep = 1;
        }
        else{//Es mou cap a l'esquerra
            colStep = -1;
        }

        //Comprova la primera casella després de l'origen
        int r = rowOrig + rowStep;
        int c = colOrig + colStep;

        //Bucle que es mou en diagonal fins arribar al destí
        while (r != rowDest && c != colDest) {
            if (board[r][c] != '.') {
                return false;
            }
            //Avança una casella en diagonal
            r = r + rowStep;
            c = c + colStep;
        }
    

    //ALFILS BLANCS
    if(turnWhites && board[rowOrig][colOrig] == 'A'){
        if (board[rowDest][colDest] == '.' || Character.isLowerCase(board[rowDest][colDest])) {
            return true;
        }
    }


    //ALFILS NEGRES
    else if(!turnWhites && board[rowOrig][colOrig] == 'a'){
        if (board[rowDest][colDest] == '.' || Character.isUpperCase(board[rowDest][colDest])) {
            return true;
        }
    }

    return false;


    }

    public boolean towerMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites){

        if (rowOrig != rowDest && colOrig != colDest) {
            return false;
        }

        int rowStep = 0;
        int colStep = 0;


        if (rowDest > rowOrig) {
            rowStep = 1;
        }
        else if(rowDest < rowOrig){
            rowStep = -1;
        }



        if (colDest > colOrig) {
            colStep = 1;
        }
        else if(colDest < colOrig){
            colStep = -1;
        }        


        int r = rowOrig + rowStep;
        int c = colOrig + colStep;


        while (r != rowDest || c != colDest) {
            if (board[r][c] != '.') {
                return false;
            }

            r = r + rowStep;
            c = c + colStep;
        }

        //TORRES BLANQUES
        if (turnWhites && board[rowOrig][colOrig] == 'T') {
            if (board[rowDest][colDest] == '.' || Character.isLowerCase(board[rowDest][colDest])) {
                return true;
            }
        }

        //TORRES NEGRES
        else if(!turnWhites && board[rowOrig][colOrig] == 't'){
            if (board[rowDest][colDest] == '.' || Character.isUpperCase(board[rowDest][colDest])) {
                return true;
            }
        }
        
        return false;
    }

    public boolean queenMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites){

        if (bishopMovement(board, rowOrig, colOrig, rowDest, colDest, turnWhites)) {
            return true;
        }

        if (towerMovement(board, rowOrig, colOrig, rowDest, colDest, turnWhites)) {
            return true;
        }

        return false;

    }

    public boolean kingMovement(char[][] board, int rowOrig, int colOrig, int rowDest, int colDest, boolean turnWhites){

        int rowDiff = Math.abs(rowDest - rowOrig);
        int colDiff = Math.abs(colDest - colOrig);


        if (rowDiff > 1 || colDiff > 1) {
            return false;
        }

        //REI BLANC
        if (turnWhites && board[rowOrig][colOrig] == 'K') {
            if (board[rowDest][colDest] == '.' || Character.isLowerCase(board[rowDest][colDest])) {
                return true;
            }
        }

        //REI NEGRE
        else if (!turnWhites && board[rowOrig][colOrig] == 'k') {
            if (board[rowDest][colDest] == '.' || Character.isUpperCase(board[rowDest][colDest])) {
                return true;
            }
        }

        return false;
    }
}