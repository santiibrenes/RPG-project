package com.yourgame;
import com.google.gson.Gson;
import java.io.*;

public class SaveManager {
    private static final String SAVE_FILE = "save.json";

    public static void savePlayer(Player player) {
        String json = new Gson().toJson(player);
        try (FileWriter writer = new FileWriter(SAVE_FILE)) {
            writer.write(json);
        } catch (IOException e) {
            System.out.println("Error saving game: " + e.getMessage());
        }
    }

    public static Player loadPlayer() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            String json = reader.readLine();
            Player player = new Gson().fromJson(json, Player.class);
            return player;
        } catch (IOException e) {
            System.out.println("No saved file found.");
            return null;
        }
    }
}
