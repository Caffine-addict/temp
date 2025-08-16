import java.util.*;

class Player {
    int id;
    int points;

    Player(int id) {
        this.id = id;
        this.points = 0;
    }
}

public class ChessTournament2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input number of players and rounds
        System.out.print("Enter the number of players: ");
        int numPlayers = scanner.nextInt();
        System.out.print("Enter the number of rounds: ");
        int numRounds = scanner.nextInt();

        // Create players
        List<Player> players = new ArrayList<>();
        for (int i = 1; i <= numPlayers; i++) {
            players.add(new Player(i));
        }

        // Tournament rounds
        for (int round = 1; round <= numRounds; round++) {
            System.out.printf("%n--- Round %d ---%n", round);
            List<Player> pairs = new ArrayList<>();

            // Pairing logic
            if (round == 1) {
                Collections.shuffle(players); // Random pairing for the first round
            } else {
                // Sort players by points (desc) and then by ID (asc)
                players.sort((p1, p2) -> {
                    if (p1.points != p2.points) return Integer.compare(p2.points, p1.points);
                    return Integer.compare(p1.id, p2.id);
                });
            }

            for (int i = 0; i < players.size() - 1; i += 2) {
                pairs.add(players.get(i));
                pairs.add(players.get(i + 1));
            }

            // If odd number of players, last player gets a bye (automatic 2 points)
            if (players.size() % 2 != 0) {
                Player byePlayer = players.get(players.size() - 1);
                System.out.printf("Player %d gets a bye (1 points).%n", byePlayer.id);
                byePlayer.points += 1;
            }

            // Print pairings with alternating colors
            System.out.println("Match Pairings:");
            for (int i = 0; i < pairs.size(); i += 2) {
                Player player1 = pairs.get(i);
                Player player2 = pairs.get(i + 1);
                String color1 = "W"; // First player White
                String color2 = "B"; // Second player Black
                System.out.printf("Player %d (%s) vs Player %d (%s)%n", player1.id, color1, player2.id, color2);
            }

            // Play matches
            for (int i = 0; i < pairs.size(); i += 2) {
                Player player1 = pairs.get(i);
                Player player2 = pairs.get(i + 1);
                System.out.print("Enter result (W for " + player1.id + ", D for Draw, L for " + player2.id + "): ");
                String result = scanner.next().trim().toUpperCase();

                switch (result) {
                    case "W":
                        player1.points += 2;
                        break;
                    case "D":
                        player1.points += 1; 
                        player2.points += 1;
                        break;
                    case "L":
                        player2.points += 2;
                        break;
                    default:
                        System.out.println("Invalid input, please enter W, D, or L.");
                }
            }
        }

        // Final standings
        System.out.println("\nFinal Standings:");
        players.sort((p1, p2) -> {
            if (p1.points != p2.points) return Integer.compare(p2.points, p1.points);
            return Integer.compare(p1.id, p2.id);
        });

        for (Player player : players) {
            System.out.printf("Player %d - Points: %d%n", player.id, player.points);
        }

        scanner.close();
    }
}
