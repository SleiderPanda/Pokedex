package org.example;
import java.net.*;
import java.io.*;
import org.json.*;
import javax.swing.JOptionPane;
import java.awt.Image;
import javax.swing.ImageIcon;
public class Main {
    public static void main(String[] args) throws Exception {
        int option = 0;
        StringBuilder menu = new StringBuilder();
        menu.append("--------------MENU---------------\n");
        menu.append("1.Buscar Pokemon\n");
        menu.append("2.Salida\n");
        StringBuilder menuSalida = new StringBuilder();
        menuSalida.append("--------------MENU---------------\n");
        menuSalida.append("1.Buscar Otro Pokemon\n");
        menuSalida.append("2.Salida\n");
        option = Integer.parseInt(JOptionPane.showInputDialog(null, menu.toString(), "Menú", JOptionPane.QUESTION_MESSAGE));
        do {
            if (option == 1) {

                System.out.println("Escribe el numero de la pokedex");
                String infoAbuscarPokedex = JOptionPane.showInputDialog(null, "Escribe el numero de la pokedex", "pedir pokemon a buscar", JOptionPane.QUESTION_MESSAGE);
                URL pokedex = new URL("https://pokeapi.co/api/v2/pokemon/" + infoAbuscarPokedex);
                HttpURLConnection conexion = (HttpURLConnection) pokedex.openConnection();
                conexion.setRequestMethod("GET");
                BufferedReader lector = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
                StringBuilder mostrarInfoPokedex = new StringBuilder();
                String linea;
                while ((linea = lector.readLine()) != null) {
                    mostrarInfoPokedex.append(linea);
                }
                lector.close();
                JSONObject json = new JSONObject(mostrarInfoPokedex.toString());
                StringBuilder pokedexPantalla = new StringBuilder();
                pokedexPantalla.append("Nombre: ").append(json.getString("name")).append("\n");
                pokedexPantalla.append("Altura: ").append(json.getInt("height")).append("\n");
                pokedexPantalla.append("Peso: ").append(json.getInt("weight")).append("\n");
                String imagenurl = json.getJSONObject("sprites").getJSONObject("other").getJSONObject("official-artwork").getString("front_default");
                ImageIcon imagenPokemon = new ImageIcon(new URL(imagenurl));
                Image escalada = imagenPokemon.getImage().getScaledInstance(150, 150,Image.SCALE_SMOOTH);
                ImageIcon imagenEscalada = new ImageIcon(escalada);
                JOptionPane.showMessageDialog(null, pokedexPantalla.toString(), "Pokédex", JOptionPane.PLAIN_MESSAGE,imagenEscalada);
            }
            option = Integer.parseInt(JOptionPane.showInputDialog(null, menu.toString(), "Menú", JOptionPane.QUESTION_MESSAGE));
        } while (option != 2);
        JOptionPane.showMessageDialog(null, "Pokedex Apagada", "Salida", JOptionPane.INFORMATION_MESSAGE);
    }
}