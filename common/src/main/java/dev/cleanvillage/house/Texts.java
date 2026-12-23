package dev.cleanvillage.house;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

/** Villager names, the story book and the thank-you letter (texts live in the lang files, T7). */
public final class Texts {
    private Texts() {}

    public static final String[] NAMES = {
            "Marta", "Tom", "Lucía", "Pablo", "Elena", "Hugo", "Nora", "Bruno", "Clara", "Iván",
            "Sofía", "Leo", "Alba", "Teo", "Vera", "Dani", "Rosa", "Mateo", "Inés", "Gael",
            "Julia", "Óscar", "Lola", "Simón", "Carmen", "Félix", "Irene", "Marco", "Paula", "Rufo"
    };
    public static final int STORIES = 6;
    public static final int STORY_PAGES = 3;
    public static final int LETTER_PAGES = 2;
    public static final int SAD_LINES = 10;
    public static final int WAITING_LINES = 4;

    public static String randomName(RandomSource rnd) {
        return NAMES[rnd.nextInt(NAMES.length)];
    }

    /** Minecraft 1.20.1 keeps book pages in NBT as JSON text components (translated on the client). */
    private static ItemStack writtenBook(Component title, String author, List<Component> pages) {
        ItemStack stack = new ItemStack(Items.WRITTEN_BOOK);
        CompoundTag tag = stack.getOrCreateTag();
        ListTag list = new ListTag();
        for (Component page : pages) list.add(StringTag.valueOf(Component.Serializer.toJson(page)));
        tag.put("pages", list);
        tag.putString("author", author);
        tag.putString("title", author);
        tag.putBoolean("resolved", true);
        stack.setHoverName(title);
        return stack;
    }

    /** Adds lore lines (item tooltip) the 1.20.1 way: display.Lore as JSON strings. */
    public static void setLore(ItemStack stack, List<Component> lines) {
        ListTag lore = new ListTag();
        for (Component line : lines) lore.add(StringTag.valueOf(Component.Serializer.toJson(line)));
        stack.getOrCreateTagElement("display").put("Lore", lore);
    }

    private static ItemStack book(String titleKey, String author, String prefix, int pages, String name) {
        List<Component> list = new ArrayList<>();
        for (int i = 1; i <= pages; i++) list.add(Component.translatable(prefix + ".page" + i, name));
        return writtenBook(Component.translatable(titleKey, name), author, list);
    }

    /** The book in the chest: what happened to the house. */
    public static ItemStack storyBook(int story, String name) {
        return book("book.cleanvillage.story.title", name, "book.cleanvillage.story." + story, STORY_PAGES, name);
    }

    /** The signed thank-you letter thrown to every helper. */
    public static ItemStack thankYouLetter(int story, String name, String playerName) {
        List<Component> list = new ArrayList<>();
        for (int i = 1; i <= LETTER_PAGES; i++) {
            list.add(Component.translatable("book.cleanvillage.letter." + story + ".page" + i, name, playerName));
        }
        return writtenBook(Component.translatable("book.cleanvillage.letter.title", name), name, list);
    }

    public static Component sadLine(RandomSource rnd, String name) {
        return Component.translatable("villager.cleanvillage.sad." + (1 + rnd.nextInt(SAD_LINES)), name);
    }

    public static Component waitingLine(RandomSource rnd, String name) {
        return Component.translatable("villager.cleanvillage.waiting." + (1 + rnd.nextInt(WAITING_LINES)), name);
    }
}
