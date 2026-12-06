package net.subthy.baersadditions.sound;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.JukeboxSong;
import net.subthy.baersadditions.BaersAdditions;

// Music discs are data driven since 1.21: the song itself lives in
// data/baersadditions/jukebox_song/<name>.json
public class ModJukeboxSongs {
    public static final ResourceKey<JukeboxSong> Rainbow_Road = createKey("rainbow_road");

    private static ResourceKey<JukeboxSong> createKey(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(BaersAdditions.MOD_ID, name));
    }
}
