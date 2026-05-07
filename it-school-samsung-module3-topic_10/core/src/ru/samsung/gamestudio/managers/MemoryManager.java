package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.Json;

import java.util.ArrayList;

public class MemoryManager {

    private static Preferences getPreferences() {
        return Gdx.app.getPreferences("User saves");
    }

    public static void saveSoundSettings(boolean isOn) {
        Preferences preferences = getPreferences();
        preferences.putBoolean("isSoundOn", isOn);
        preferences.flush();
    }

    public static boolean loadIsSoundOn() {
        return getPreferences().getBoolean("isSoundOn", true);
    }

    public static void saveMusicSettings(boolean isOn) {
        Preferences preferences = getPreferences();
        preferences.putBoolean("isMusicOn", isOn);
        preferences.flush();
    }

    public static boolean loadIsMusicOn() {
        return getPreferences().getBoolean("isMusicOn", true);
    }

    public static void saveHighQualitySettings(boolean isOn) {
        Preferences preferences = getPreferences();
        preferences.putBoolean("isHighQualityOn", isOn);
        preferences.flush();
    }

    public static boolean loadIsHighQualityOn() {
        return getPreferences().getBoolean("isHighQualityOn", false);
    }

    public static void saveTableOfRecords(ArrayList<Integer> table) {
        Json json = new Json();
        String tableInString = json.toJson(table);
        Preferences preferences = getPreferences();
        preferences.putString("recordTable", tableInString);
        preferences.flush();
    }

    public static ArrayList<Integer> loadRecordsTable() {
        Preferences preferences = getPreferences();
        if (!preferences.contains("recordTable"))
            return null;

        String scores = preferences.getString("recordTable");
        Json json = new Json();
        ArrayList<Integer> table = json.fromJson(ArrayList.class, scores);
        return table;
    }

}