package com.ark.nimonscooked.World.Maps;

import com.ark.nimonscooked.Game.Order.Recipe;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.IngredientState;
import com.ark.nimonscooked.Item.Items.Utensil.*;
import com.ark.nimonscooked.World.Environment.Wall;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Tile;
import com.ark.nimonscooked.World.World;
import com.ark.nimonscooked.World.Station.*;
import com.ark.nimonscooked.World.WorldManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

public class SushiMap extends World implements Map {
    public static final int MAP_WIDTH = 14;
    public static final int MAP_HEIGHT = 10;
    private static final String LAYOUT_RESOURCE = "/maps/sushi_map.layout";
    private final List<Position> chefSpawnPoints;
    private final java.util.Map<WorkstationType, List<StationEntity>> stationsByType;

    public SushiMap(WorldManager worldManager) {
        this(worldManager, MAP_WIDTH, MAP_HEIGHT);
    }

    public SushiMap(WorldManager worldManager, int width, int height) {
        chefSpawnPoints = new ArrayList<>();
        stationsByType = new EnumMap<>(WorkstationType.class);
        super(worldManager, width, height);
        name = "SushiMap";

        addRecipes();
    }

    private void addRecipes(){
        allowedRecipes.add(new Recipe("Kappa Maki", new ArrayList<>(Arrays.asList(
                new Ingredient("nori", IngredientState.RAW),
                new Ingredient("rice", IngredientState.COOKED),
                new Ingredient("cucumber", IngredientState.CHOPPED)
        ))));
        allowedRecipes.add(new Recipe("Sakana Maki", new ArrayList<>(Arrays.asList(
                new Ingredient("nori", IngredientState.RAW),
                new Ingredient("rice", IngredientState.COOKED),
                new Ingredient("fish", IngredientState.RAW)
        ))));
        allowedRecipes.add(new Recipe("Ebi Maki", new ArrayList<>(Arrays.asList(
                new Ingredient("nori", IngredientState.RAW),
                new Ingredient("rice", IngredientState.COOKED),
                new Ingredient("shrimp", IngredientState.COOKED)
        ))));
        allowedRecipes.add(new Recipe("Fish Cucumber Roll", new ArrayList<>(Arrays.asList(
                new Ingredient("nori", IngredientState.RAW),
                new Ingredient("rice", IngredientState.COOKED),
                new Ingredient("fish", IngredientState.RAW),
                new Ingredient("cucumber", IngredientState.CHOPPED)
        ))));
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Tile[][] getLayout() {
        Tile[][] array = new Tile[WIDTH][HEIGHT];
        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                array[i][j] = layout.get(i).get(j);
            }
        }
        return array;
    }

    @Override
    public Recipe[] getAllowedRecipes() {
        return allowedRecipes != null ? allowedRecipes.toArray(new Recipe[0]) : new Recipe[0];
    }

    @Override
    public void importLayout(String json) {
        // For now, use the file-based import
        importLayout();
    }

    @Override
    public void load() {
        importLayout();
    }

    @Override
    public void unload() {
        chefSpawnPoints.clear();
        stationsByType.clear();
    }

    @Override
    public void importLayout() {
        List<String> lines = readLayoutFile();
        int rowCount = 0;
        for (String line : lines) {
            if (line.matches("^[\\s+\\-|]+$")) {
                continue;
            }
            if (line.contains("|") && !line.trim().startsWith("+")) {
                String[] parts = line.split("\\|");
                int colCount = 0;
                for (int i = 1; i < parts.length && colCount < WIDTH; i++) {
                    String cell = parts[i].trim();
                    if (!cell.isEmpty()) {
                        char symbol = cell.charAt(0);
                        String argument = cell.substring(1);
                        Position pos = new Position(colCount, rowCount);
                        spawnEntityForSymbol(symbol, pos, argument);
                        colCount++;
                    }
                }
                rowCount++;
                if (rowCount >= HEIGHT) {
                    break;
                }
            }
        }
        if (rowCount != HEIGHT) {
            System.err.println("Warning: Layout height mismatch. Expected " + HEIGHT + ", got " + rowCount);
        }
    }
    private List<String> readLayoutFile() {
        List<String> lines = new ArrayList<>();
        try (InputStream stream = getClass().getResourceAsStream(LAYOUT_RESOURCE)) {
            if (stream == null) {
                System.err.println("Layout resource not found: " + LAYOUT_RESOURCE);
                return lines;
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty() && !line.startsWith("#")) {
                        lines.add(line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading layout: " + e.getMessage());
        }
        return lines;
    }
    private void spawnEntityForSymbol(char symbol, Position pos, String argument) {
        com.ark.nimonscooked.World.Entity entity = null;

        switch (symbol) {
            case 'X':
                entity = new Wall(pos);
                break;
            case 'A':
                entity = registerStation(new AssemblyStation(pos));
                break;
            case 'C':
                entity = registerStation(new CuttingStation(pos));
                break;
            case 'R':
                if(!argument.isBlank()){
                    CookingDevice utensil;
                    if(argument.equals("pot")){
                        utensil = new BoilingPot();
                    }else if(argument.equals("pan")){
                        utensil = new FryingPan();
                    }else if(argument.equals("oven")){
                        utensil = new Oven();
                    }else {
                        System.out.println("ERR utensil undefined");
                        utensil = new Oven();
                    }
                    entity = registerStation(new CookingStation(pos, utensil));
                }else{
                    entity = registerStation(new CookingStation(pos));
                }
                break;
            case 'S':
                entity = registerStation(new ServingCounter(pos));
                break;
            case 'W':
                entity = registerStation(new WashingStation(pos));
                break;
            case 'I':
                String ingredientName = "rice";
                if(!argument.isBlank()) ingredientName = argument;
                entity = registerStation(new IngredientStorage(ingredientName, pos));
                break;
            case 'P':
                int initialPlates = 5;
                if(!argument.isBlank()) initialPlates = Integer.parseInt(argument);
                entity = registerStation(new PlateStorage(pos, initialPlates));
                setPlateStorage((PlateStorage) entity);
                break;
            case 'T':
                entity = registerStation(new TrashStation(pos));
                break;
            case 'V':
                chefSpawnPoints.add(new Position(pos));
                break;
            case '.':
                break;
            default:
                System.err.println("Unknown symbol in layout: " + symbol);
        }

        if (entity != null) {
            int x = (int) pos.x;
            int y = (int) pos.y;
            if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                Class<com.ark.nimonscooked.World.Entity> entityClass =
                        (Class<com.ark.nimonscooked.World.Entity>) entity.getClass();
                layout.get(x).get(y).setEntity(entityClass, entity);
            }
        }
    }

    private StationEntity registerStation(StationEntity station) {
        stationsByType.computeIfAbsent(station.getStationType(), k -> new ArrayList<>()).add(station);
        return station;
    }

    public List<Position> getChefSpawnPoints() {
        return Collections.unmodifiableList(chefSpawnPoints);
    }

    public List<StationEntity> getStationsByType(WorkstationType type) {
        List<StationEntity> stations = stationsByType.get(type);
        return stations != null ? Collections.unmodifiableList(stations) : Collections.emptyList();
    }
}