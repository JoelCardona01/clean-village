package dev.cleanvillage.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;

/** Reads NBT with explicit defaults (Minecraft 1.21.1 has no getIntOr / getListOrEmpty yet). */
public final class Nbt {
    private Nbt() {}

    public static int intOr(CompoundTag t, String key, int def) {
        return t.get(key) instanceof NumericTag n ? n.getAsInt() : def;
    }

    public static long longOr(CompoundTag t, String key, long def) {
        return t.get(key) instanceof NumericTag n ? n.getAsLong() : def;
    }

    public static float floatOr(CompoundTag t, String key, float def) {
        return t.get(key) instanceof NumericTag n ? n.getAsFloat() : def;
    }

    public static boolean booleanOr(CompoundTag t, String key, boolean def) {
        return t.get(key) instanceof NumericTag n ? n.getAsByte() != 0 : def;
    }

    public static String stringOr(CompoundTag t, String key, String def) {
        return t.contains(key, Tag.TAG_STRING) ? t.getString(key) : def;
    }

    public static ListTag listOrEmpty(CompoundTag t, String key) {
        return t.get(key) instanceof ListTag l ? l : new ListTag();
    }

    public static int[] intArrayOr(CompoundTag t, String key, int[] def) {
        return t.contains(key, Tag.TAG_INT_ARRAY) ? t.getIntArray(key) : def;
    }
}
