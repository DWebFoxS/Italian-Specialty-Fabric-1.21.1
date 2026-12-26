package net.dwebfoxs.italianspecialty.world.gen;

public class ItaSpWorldGeneration {
    public static void generateItaSpWorldGen() {
        ItaSpOreGeneration.generateOres();

        ItaSpVegetationGeneration.generateVegetation();

        ItaSpEntitySpawns.addSpawns();
    }
}
