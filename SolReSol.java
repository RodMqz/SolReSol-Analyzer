import java.util.Scanner;

public class SolReSol {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SolReSol project = new SolReSol();
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n=== SOLRESOL MENU ===");
            System.out.println("1. Confirm Word");
            System.out.println("2. Find Antonym");
            System.out.println("3. Abbreviated Notation");
            System.out.println("4. Complete Notation");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            String userOption = input.nextLine();
            String enteredWord;

            switch (userOption) {
                case "1":
                    System.out.print("Enter the word to verify: ");
                    enteredWord = input.nextLine();
                    System.out.println("Is it valid? " + project.isValidSolresol(enteredWord));
                    break;
                case "2":
                    System.out.print("Enter the word: ");
                    enteredWord = input.nextLine();
                    System.out.println("Antonym: " + project.getAntonym(enteredWord));
                    break;
                case "3":
                    System.out.print("Enter the complete word: ");
                    enteredWord = input.nextLine();
                    System.out.println("Abbreviated Notation: " + project.getAbbreviatedNotation(enteredWord));
                    break;
                case "4":
                    System.out.print("Enter the Abbreviation: ");
                    enteredWord = input.nextLine();
                    System.out.println("Complete Notation: " + project.getCompleteNotation(enteredWord));
                    break;
                case "5":
                    exit = true;
                    System.out.println("Exiting the SolReSol translator...");
                    break;
                default:
                    System.out.println("Error: That is not a valid option. Try again.");
                    break;
            }
        }
        input.close();
    }

    public boolean isValidSolresol(String inputWord) {
        if (inputWord == null || inputWord.isEmpty()) {
            return false;
        }
        inputWord = inputWord.toLowerCase();
        int i = 0;
        int length = inputWord.length();
        
        while (i < length) {
            // Check for 'sol' (3 letters)
            if (i + 2 < length && inputWord.charAt(i) == 's' && inputWord.charAt(i + 1) == 'o' && inputWord.charAt(i + 2) == 'l') {
                i += 3;
            } 
            // Check for valid 2-letter syllables: do, re, mi, fa, la, si
            else if (i + 1 < length) {
                String syllableTwo = inputWord.substring(i, i + 2);
                if (syllableTwo.equals("do") || syllableTwo.equals("re") || syllableTwo.equals("mi") || 
                    syllableTwo.equals("fa") || syllableTwo.equals("la") || syllableTwo.equals("si")) {
                    i += 2;
                } else {
                    // Invalid two-letter combination
                    return false;
                }
            } 
            // Single remaining letter or no match found
            else {
                return false;
            }
        }    
        // If index reached the end, the string is valid
        return i == length;
    }

    public String getAntonym(String word) {
        word = word.toLowerCase();
        String antonym = "";
        int i = 0;
        
        while (i < word.length()) {
            char current = word.charAt(i);
            
            if (current == 's') {
                if (i + 2 < word.length() && word.charAt(i + 1) == 'o' && word.charAt(i + 2) == 'l') {
                    antonym = "sol" + antonym;
                    i += 3;
                } else if (i + 1 < word.length() && word.charAt(i + 1) == 'o') {
                    antonym = "so" + antonym;
                    i += 2;
                } else if (i + 1 < word.length() && word.charAt(i + 1) == 'i') {
                    antonym = "si" + antonym;
                    i += 2;
                } else {
                    antonym = "s" + antonym;
                    i++;
                }
            } else if (current == 'd') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'o') {
                    antonym = "do" + antonym;
                    i += 2;
                } else {
                    antonym = "d" + antonym;
                    i++;
                }
            } else if (current == 'r') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'e') {
                    antonym = "re" + antonym;
                    i += 2;
                } else {
                    antonym = "r" + antonym;
                    i++;
                }
            } else if (current == 'm') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'i') {
                    antonym = "mi" + antonym;
                    i += 2;
                } else {
                    antonym = "m" + antonym;
                    i++;
                }
            } else if (current == 'f') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'a') {
                    antonym = "fa" + antonym;
                    i += 2;
                } else {
                    antonym = "f" + antonym;
                    i++;
                }
            } else if (current == 'l') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'a') {
                    antonym = "la" + antonym;
                    i += 2;
                } else {
                    antonym = "l" + antonym;
                    i++;
                }
            } else {
                // Keep the character as is if it doesn't match a rule
                antonym = current + antonym;
                i++;
            }
        }
        return antonym;
    }

    public String getAbbreviatedNotation(String word) {
        word = word.toLowerCase(); 
        String abbreviated = "";
        int i = 0;
        
        while (i < word.length()) {
            char current = word.charAt(i);
            
            if (current == 's') {
                if (i + 2 < word.length() && word.charAt(i + 1) == 'o' && word.charAt(i + 2) == 'l') {
                    abbreviated += "so"; 
                    i += 3; 
                } else if (i + 1 < word.length() && word.charAt(i + 1) == 'i') {
                    abbreviated += "s";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++; 
                }
            } else if (current == 'd') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'o') {
                    abbreviated += "d";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++;
                }
            } else if (current == 'r') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'e') {
                    abbreviated += "r";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++;
                }
            } else if (current == 'm') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'i') {
                    abbreviated += "m";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++;
                }
            } else if (current == 'f') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'a') {
                    abbreviated += "f";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++;
                }
            } else if (current == 'l') {
                if (i + 1 < word.length() && word.charAt(i + 1) == 'a') {
                    abbreviated += "l";
                    i += 2;
                } else {
                    abbreviated += current;
                    i++;
                }
            } else {
                abbreviated += current;
                i++;
            }
        }
        return abbreviated;
    }

    public String getCompleteNotation(String abbreviation) {
        abbreviation = abbreviation.toLowerCase();
        String complete = "";
        int i = 0;
        
        while (i < abbreviation.length()) {
            char current = abbreviation.charAt(i);
            
            if (current == 's') {
                if (i + 1 < abbreviation.length() && abbreviation.charAt(i + 1) == 'o') {
                    complete += "sol";
                    i += 2;
                } else {
                    complete += "si";
                    i++;
                }
            } else if (current == 'd') {
                complete += "do";
                i++;
            } else if (current == 'r') {
                complete += "re";
                i++;
            } else if (current == 'm') {
                complete += "mi";
                i++;
            } else if (current == 'f') {
                complete += "fa";
                i++;
            } else if (current == 'l') {
                complete += "la";
                i++;
            } else {
                complete += current;
                i++;
            }
        }
        return complete;
    }   
} 
