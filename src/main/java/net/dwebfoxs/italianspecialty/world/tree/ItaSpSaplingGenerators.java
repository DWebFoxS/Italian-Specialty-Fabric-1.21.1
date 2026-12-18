package net.dwebfoxs.italianspecialty.world.tree;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.world.ItaSpConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class ItaSpSaplingGenerators {
    public static final SaplingGenerator OLIVE = new SaplingGenerator(ItaliansSpecialty.MOD_ID + ":olive",
            Optional.empty(), Optional.of(ItaSpConfiguredFeatures.OLIVE_KEY), Optional.empty());
}
