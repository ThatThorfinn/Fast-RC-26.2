package com.rightclickmod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class RightClickConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "rightclickmod.json");
    public static RightClickConfig INSTANCE = new RightClickConfig();

    public boolean enableFastRightClick = true;
    public int clickDelayTicks = 1;
    public boolean workInScreens = false;

    public static void load() {
        INSTANCE = new RightClickConfig();
        if (!CONFIG_FILE.exists()) { save(); return; }
        try (FileReader r = new FileReader(CONFIG_FILE)) {
            JsonObject o = GSON.fromJson(r, JsonObject.class);
            if (o == null) { save(); return; }
            INSTANCE.enableFastRightClick = getBool(o, "enableFastRightClick", INSTANCE.enableFastRightClick);
            INSTANCE.clickDelayTicks = Math.max(1, Math.min(10, getInt(o, "clickDelayTicks", INSTANCE.clickDelayTicks)));
            INSTANCE.workInScreens = getBool(o, "workInScreens", INSTANCE.workInScreens);
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void save() {
        JsonObject o = new JsonObject();
        o.addProperty("enableFastRightClick", INSTANCE.enableFastRightClick);
        o.addProperty("clickDelayTicks", Math.max(1, Math.min(10, INSTANCE.clickDelayTicks)));
        o.addProperty("workInScreens", INSTANCE.workInScreens);
        try (FileWriter w = new FileWriter(CONFIG_FILE)) { GSON.toJson(o, w); }
        catch (IOException e) { e.printStackTrace(); }
    }

    public static void resetDefaults() { INSTANCE = new RightClickConfig(); save(); }

    private static boolean getBool(JsonObject o, String k, boolean d) { return o.has(k) ? o.get(k).getAsBoolean() : d; }
    private static int getInt(JsonObject o, String k, int d) { return o.has(k) ? o.get(k).getAsInt() : d; }
}
