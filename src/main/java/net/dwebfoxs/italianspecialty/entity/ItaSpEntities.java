package net.dwebfoxs.italianspecialty.entity;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.entity.custom.TunaEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItaSpEntities {
    public static final EntityType<TunaEntity> TUNA = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(ItaliansSpecialty.MOD_ID, "tuna"),
            EntityType.Builder.create(TunaEntity::new, SpawnGroup.WATER_AMBIENT)
                    .dimensions(1f, 0.8f).build());

    public static void registerEntities() {
        ItaliansSpecialty.LOGGER.info("Registering Entities for " + ItaliansSpecialty.MOD_ID);
    }
}
