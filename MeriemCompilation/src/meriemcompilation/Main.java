/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package meriemcompilation;

/**
 *
 * @author HP
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
         String code = """
            if(a<n){
              x=x+1
                     } 
        """;

        // ==============================
        //  ANALYSE LEXICALE (optionnel)
        // ==============================
        System.out.println("ANALYSE LEXICALE ");
        Lexer lex1 = new Lexer(code);
        Token tok;
        do {
            tok = lex1.nextToken();
            System.out.println(tok);   // <TYPE, valeur>
        } while (!tok.type.equals(TokenTypes.EOF.name()));

        // ==============================
        //  ANALYSE SYNTAXIQUE
        // ==============================
        System.out.println("\nANALYSE SYNTAXIQUE");

        // Nouveau lexer, car le premier est déjà allé jusqu'à EOF
        Lexer lex2 = new Lexer(code);

        // Création du parser récursif en lui donnant le lexer
        Parser parser = new Parser(lex2);

        // IMPORTANT : ajouter '#' à la fin, car ton parser le teste
        parser.analyser(code + "#");
    } 
    }
    

