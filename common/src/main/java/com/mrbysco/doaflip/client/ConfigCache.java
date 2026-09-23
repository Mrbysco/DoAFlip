package com.mrbysco.doaflip.client;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ConfigCache {
	public static float flipChance = 0.2F;
	public static boolean invertMobs = true;
	public static final List<EntityType<?>> mobs = new ArrayList<>();
	public static int minimumFallDistance = 3;

	public static void setMinimumFallDistance(int value) {
		minimumFallDistance = value;
	}

	public static void setFlipChance(float value) {
		flipChance = value;
	}

	public static void setInvertMobs(boolean value) {
		invertMobs = value;
	}

	public static void generateEntityList(List<? extends String> configValues) {
		mobs.clear();

		for (String configValue : configValues) {
			byString(configValue).ifPresent(mobs::add);
		}
	}

	public static Optional<EntityType<?>> byString(String id) {
		return BuiltInRegistries.ENTITY_TYPE.getOptional(Identifier.tryParse(id));
	}
}
