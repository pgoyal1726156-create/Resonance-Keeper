import java.util.Scanner;
public class Main {
    //clamp value between -5 and +5
    static int clamp(int value) {
        if (value > 5) return 5;
        if (value < -5) return -5;
        return value;
    }

    public static void main(String[] args) {
        System.out.println("************************************************");
        System.out.println("      WELCOME TO THE RESONANCE KEEPER GAME      ");
        System.out.println("************************************************");
        System.out.println("Atlo the Stone Golem is sleeping, but his spirit is restless.");
        System.out.println("As the Guardian, use the stones to balance his energy.");
        System.out.println("Goal: Reach 20 Mind Points to wake Atlo and win!");
        System.out.println("************************************************");

        int heat = 0;              //-5 to +5
        int weight = 0;            //-5 to +5
        int flow = 0;              //-5 to +5
        int mindScore = 0;         // New: tracks balanced moves
        int powerUpTurns = 0;
        int turns = 45;           //clock
        int combo = 0;                //to track streak
        int p = 1;        //power of stone

        Scanner input = new Scanner(System.in);
        //to subtract the turns
        System.out.println("\n--- [TURNS: " + (45 - turns) + "/45] [STREAK: " + combo + "] ---");
        // --- NEW: THE STRESS TIMER ---
// As time runs out (turns get lower), Atlo loses focus more easily.
        if (turns < 15) {
            System.out.println("⚠️ TURNS RUNNING LOW: Atlo is getting tired! Stress is increasing.");
            weight = clamp(weight + 1); // He feels heavier naturally
            heat = clamp(heat - 1);    // He loses warmth naturally
        }

        while (true) {
            // WIN CONDITION CHECK
            if (mindScore >= 20) {
                System.out.println("\n🌟 VICTORY! Atlo wakes and the forest blooms!");
                System.out.println("final score: " + mindScore);
                break; // Ends the game
            }

            if (turns <= 0) {
                System.out.println("out of time!atlo remains in slumber.GAME OVER! ");
                break;
            }

            // 3. BOSS PHASE TRIGGER (Activates the 'p' variable power)
            if (mindScore >= 15) {
                p = 2;
            }
            System.out.println("\nChoose an action");
            System.out.println("Touch stone A");
            System.out.println("Touch stone B");
            System.out.println("Touch stone C");
            System.out.println("Remain still");
            System.out.println("Exit Game!😊");

            int choice = input.nextInt();
            turns--;
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("1.Touch stone A");
                    if (heat <= 0) {
                        //increase heat
                        heat = clamp(heat + p);
                        System.out.println("WARMTH FLOWS THROUGH ATLO");
                    } else {
                        //increase weight
                        weight = clamp(weight + p);
                        System.out.println("ATLO FEELS HEAVIER");
                    }
                    break;
                case 2:
                    System.out.println("2.Touch stone B");
                    if (weight > 0) {
                        //decrease weight
                        weight = clamp(weight - p);
                        System.out.println("ATLO FEELS LIGHTER");
                    } else {
                        flow = clamp(flow + p);
                        System.out.println("A GENTLE MAN FLOW MOVES THROUGH ATLO'S LIMBS");
                    }
                    break;
                case 3:
                    System.out.println("3.Touch stone C");
                    if (flow < 0) {
                        //increase flow
                        flow = clamp(flow + p);
                        System.out.println("ATLO'S MOVEMENT FEEL FREER");
                    } else {
                        heat = clamp(heat + p);
                        System.out.println("A SPARK OF WARMTH SPREADS THROUGH ATLO");
                    }
                    break;
                case 4:
                    System.out.println("4.Remain still");
                    if (heat > 0) {
                        heat--;
                    } else if (heat < 0) {
                        heat++;
                    } else if (weight > 0) {
                        weight--;
                    } else if (weight < 0) {
                        weight++;
                    } else if (flow > 0) {
                        flow--;
                    } else if (flow < 0) {
                        flow++;
                    }
                    break;
                case 5:
                    System.out.println("Thank You for playing Guardian! ");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            if (powerUpTurns > 0) {
                flow = clamp(flow + p);
                powerUpTurns--;
                System.out.println("💫 Power-Up Active! Flow increased temporarily.");
            }


            System.out.println("\nCurrent feeling of atlo");

            // Heat feedback
            if (heat > 3) {
                System.out.println("Atlo is full of energy! Too much excitement can make focusing hard.");
            } else if (heat < -3) {
                System.out.println("Atlo feels cold and quiet. Calmness helps learning.");
            } else {
                System.out.println("Energy level is balanced.");
            }

            // Weight feedback
            if (weight > 3) {
                System.out.println("Atlo feels heavy. Too much responsibility can tire your mind.");
            } else if (weight < -3) {
                System.out.println("Atlo feels light. Great for creativity, but stay focused!");
            } else {
                System.out.println("Focus level is balanced.");
            }

            // Flow feedback
            if (flow > 3) {
                System.out.println("Ideas flow freely! Keep up the momentum.");
            } else if (flow < -3) {
                System.out.println("Movement is blocked. Sometimes pause to reset your mind.");
            } else {
                System.out.println("Flow level is balanced.");
            }
            // Visual Balance Bars
            System.out.print("Heat: ");
            for (int i = 0; i < heat + 5; i++) System.out.print("🔥");
            System.out.println();

            System.out.print("Weight: ");
            for (int i = 0; i < weight + 5; i++) System.out.print("⚖️");
            System.out.println();

            System.out.print("Flow: ");
            for (int i = 0; i < flow + 5; i++) System.out.print("🌊");
            System.out.println();

            // Overall
            if ((heat >= -2 && heat <= 2) && (weight >= -2 && weight <= 2) && (flow >= -2 && flow <= 2)) {
                System.out.println("Overall, Atlo feels calm, focused, and ready to learn!");
                mindScore++; // New: increment mind score when balanced
                combo++;
                if (combo == 3) {
                    mindScore += 3;
                    combo = 0;
                } else {
                    combo = 0;
                }
            }
            if (Math.abs(heat) == 5 || Math.abs(weight) == 5) {
                System.out.println("⚠️ STRESS! Atlo is unstable. -1 Point.");
                mindScore = Math.max(0, mindScore - 1);
            }


            // Mind score display (added)
            System.out.println("🧠 Mind score:"+mindScore+"/20");

            // Random
            if (mindScore == 5) {
                System.out.println("🥳LEVEL UP!Atlo is now an explorer");
                if (powerUpTurns == 0) { // Give power-up reward once
                    System.out.println("💫 REWARD: Flow Boost unlocked for 3 turns!");
                    powerUpTurns = 3;
                }
            } else if (mindScore == 10) {
                System.out.println("🏆 LEVEL UP! Atlo is a Mind Master!");
            } else if (mindScore == 15) {
                System.out.println("🌟 ULTIMATE LEVEL! Atlo has mastered mind balance!");
            }

            // Random Tip
            if (Math.random() < 0.15) {
                heat = clamp(heat - 2);
                System.out.println("🌧️🌈A cold rain falls!Heat dropped");
                System.out.println("💡 Tip: Use 'Remain Still' if Atlo becomes too chaotic.");
            }
        }
    }
}
