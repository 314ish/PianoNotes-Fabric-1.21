package com.blazingblaze8.pianonotes;

import com.blazingblaze8.pianonotes.block.AllBlocks;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PianoNotes implements ModInitializer {
	public static final String MOD_ID = "pianonotes";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		AllBlocks.registerAllBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
