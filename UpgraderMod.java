package com.upgrader;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class UpgraderMod {
    static final String P = "com.fsilva.marcelo.lostminer.mods.";
    // Narxlar: o'yindagi ichki nom = narx. Birinchi mos kelgan qator ishlaydi.
    static final String[][] ITEM_PRICES = {
        {"PICARETA_GOD", "100000"},
        {"IGRAIL.*", "60000"},
        {"RELIC.*", "12000"},
        {"TREASURE", "6000"},
        {"PEDRA_DIAMANTE", "1000"},
        {"RUBY_GEM", "1000"},
        {"EMERALD_GEM", "950"},
        {"BARRA_GOLD", "200"},
        {"BARRA_IRON", "60"},
        {"BARRA_BRONZE", "40"},
        {"CARVAO_CRU", "15"},
        {"COIN", "10"},
        {"OVO_.*(BOSS|REAPER|BIGFAT).*", "30000"},
        {"OVO_(MOB|CRAB|SNAIL|TURTLE|SAPO|UND|CORPSE|MIMIC|CYCLOPE|CAVEOGRE|CURUPIRA|BIGRATO|CAPIVARA|ZOMBIE).*", "6000"},
        {"OVO|OVO_FRITO|OVOAVESTRUZ.*", "100"},
        {"CABECA_.*BOSS.*", "15000"},
        {"CABECA_.*", "3000"},
        {"CAIXAMOB_.*", "2000"},
        {"JETPACK1", "6000"},
        {"JETPACK2", "9000"},
        {"FLAPPY_WINGS", "12000"},
        {"TRAIL.*", "200"},
        {"MOONGLEGGING|RUNNINGLEGGING", "7000"},
        {"TELEPORTE.*", "6000"},
        {"ARCO", "30"},
        {"ARCO_PEDRA", "60"},
        {"ARCO_COBRE", "150"},
        {"ARCO_STEEL", "600"},
        {"ARCO_GOLDEN", "1500"},
        {"ARCO_ESMERALDA", "4000"},
        {"ARCO_RUBI", "6000"},
        {"ARCO_DIMA", "8000"},
        {"ARCO_WUT", "15000"},
        {"ESCUDO_0", "50"},
        {"ESCUDO_1", "150"},
        {"ESCUDO_2", "350"},
        {"ESCUDO_3", "800"},
        {"ESCUDO_4", "3000"},
        {"ESCUDO_4b", "4500"},
        {"ESCUDO_4c", "6000"},
        {"ESCUDO_5", "9000"},
        {"FLECHA_[12]", "5"},
        {"FLECHA_[345]", "20"},
        {"FLECHA_.*", "50"},
        {"MAGIC_.*", "6000"},
        {"ESPADA_LEG1", "30000"},
        {"SERRA_ORC", "6000"},
        {"HAMMER_1", "600"},
        {"HAMMER_2", "2000"},
        {"HAMMER_3", "5000"},
        {"HOE|SHEAR|FISHINGROD|FLINTNSTEEL|ANZOL", "100"},
        {"FISHINGROD2", "300"},
        {"BESTA", "2500"},
        {"BESTAPLUS", "7000"},
        {"MININGHELMET|CAP_MERGULHO", "500"},
        {"NEWHAT.*|OCULOS_SOL|CREEPERMASK|HEAD.", "400"},
        {"MOCHILA.*P", "400"},
        {"MOCHILA.*", "800"},
        {"MINECART.*|BOATCART_EGG", "1500"},
        {"BOAT_EGG.*", "600"},
        {"POCAO.*|ANTIVENOM|antivenom_aux", "300"},
        {"SPIDER_BOTTLE.*|SLIME_GARRAFA.*|XAROPE_SONO", "150"},
        {"PIZZA.*|HAMBURGUER|XBURGUER|BOLO[0-9]", "120"},
        {"SANDUBA.*|SALADA|SASHIMI|SCARGOUT|MACARRAO.*|SOPA.*", "80"},
        {"SUCO_.*|COFFEE.*|CRUDED_MILK.*|CHEESE.*", "50"},
        {".*(CRU|_PREP|MASSA).*", "25"},
        {"CARNE.*|FRANGO|PORCO|COOKED.*", "50"},
        {"FISH.*|.*CRAB.*|.*SNAIL.*|PERNA_SAPO.*", "30"},
        {"PAO.*|COOKIES.*|BAKEDPOTATO", "30"},
        {"APPLE|BLUEBERRY|LEMON|ORANGE|TOMATE|CENOURA|POTATO|CEBOLA|ALFACE", "15"},
        {"SEMENTE.*|SAPLING.*|ARBSAPLING|COGU.|TREVO|DAFODILSFLOWER|SUGARKANE", "12"},
        {"STICK|PALHA|PAPEL", "3"},
        {"BONE|STRING|PENA|FLINT|SLIMEBALL", "15"},
        {"ARGILA|LAMA|TIJOLO|BONE_MEAL|SUGAR|POLPA", "8"},
        {"COURO.*", "30"},
        {"WOOL", "20"},
        {"SLIMEGLUE|POLVORA|ENXOFRE|.*RUBBER.*", "40"},
        {"CHIP|VIDEO|GPS|MOON_CARD|SUN_CARD", "1500"},
        {"TNT.*|GRENADE.*|BOMB.*", "200"},
        {"BUCKET", "250"},
        {"BUCKET_.*|GARRAFA.*", "280"},
        {"CHAVE1", "1500"},
        {"SELA|COLEIRA.*", "200"},
        {"ENVIL", "800"},
        {"FORNOAC.*", "900"},
        {"FORNO.*", "150"},
        {"BAU.*", "100"},
        {"COFRE|ORESELLER|COPYER", "1500"},
        {"LIVRO.*", "150"},
        {"VIDRO.*|JANELA.*", "30"},
        {"TOCHA.*|L_.", "5"},
        {"ESCADA.*", "10"},
        {"(CAMA|SLEEPINGBAG|SOFA|PORTA|ARMARIO|BIBLIOTECA|ESTATUA|GALINHEIRO).*", "120"},
        {"(CADEIRA|MESA|FENCE|PLAT|VASO|NEW_VASO|QUADRO|LUMINARIA|LAREIRA|POSTE|ARANDELA|ESTANDE|ROLO|CASA_PALHA|CEMI|RELOGIO|CAMPFIRE|COCHO|PIER|PLACA|ROCKPLAT|WOODPLAT|MOLDURA|CABIDE|PRATO|SUPORTETOMATE).*", "60"},
    };
    static final String[][] BLOCK_PRICES = {
        {"BEDROCK.*", "25000"},
        {"BLOCAO_DIAMANTE", "9000"},
        {"BLOCAO_RUBY", "9000"},
        {"BLOCAO_EMERALD", "8550"},
        {"BLOCAO_GOLD", "1800"},
        {"BLOCAO_IRON", "720"},
        {"BLOCAO_BRONZE", "360"},
        {"BLOCAO_CARVAO", "135"},
        {"DIAMANTE.*", "900"},
        {"RUBY.*", "600"},
        {"EMERALD.*", "450"},
        {"GOLD.*", "180"},
        {"IRON.*", "70"},
        {"BRONZE.*", "35"},
        {"CARVAO.*", "15"},
        {"BONE_STONE", "25"},
        {"ESCADA_(TERRA|PEDRA|COBLESTONE|PALHA|WOODPLANKS).*", "8"},
        {"ESCADA_.*", "18"},
        {"EXPLOSIVE_BLOCK", "250"},
        {"(STICKY|SLIP)_BLOCK|TRAMPOLINE|SPONGE.*", "100"},
        {"GLOW_STONE|MAGMA", "60"},
        {"BLOCO_MADEIRA.*", "20"},
        {"(PROC_WOOL|PAREDE).*", "20"},
        {"(WOODPLANKS|BLOCO_PEDRA_LISO|BLOCO_ARGILA).*", "10"},
        {"(AREIA|SAND|BLACK_SAND|TERRA|GRAMA|BLOCO_TERRA|BLOCO_LAMA|DETALHE|FARMLAND).*", "2"},
        {".*", "6"},
    };

    // asbob va sovutlar: material narxi (daraja bo'yicha) x sarflanadigan dona
    static final String[] TOOL_TIERS = {"0", "1", "2", "3", "4", "4b", "4c", "5"};
    static final int[] TOOL_UNIT = {10, 20, 40, 80, 200, 500, 700, 1000};
    static final String[] ARMOR_TIERS = {"0", "1", "2", "3", "3b", "3c", "4"};
    static final int[] ARMOR_UNIT = {20, 40, 80, 200, 500, 700, 1000};

    // noyoblik: narx chegarasi, nom, rang, ehtimol ko'paytmasi
    static final double[] RARITY_FROM = {0, 500, 1000, 2000, 10000, 30000};
    static final String[] RARITY_NAME = {"COMMON", "RARE", "SUPER RARE", "EPIC", "LEGENDARY", "MYTHIC"};
    static final int[] RARITY_COLOR = {0xffaab0c0, 0xff4aa3ff, 0xff35d6c4, 0xffc15cff, 0xffffb020, 0xffff4d5e};
    static final double[] RARITY_CHANCE = {1.0, 0.8, 0.7, 0.6, 0.4, 0.25};

    static int rarity(Item i) {
        int r = 0;
        for (int k = 0; k < RARITY_FROM.length; k++) if (i.cost >= RARITY_FROM[k]) r = k;
        return r;
    }

    static class Item {
        int id, col, row, maxDur; double value, cost; boolean stair; int cat; boolean block; String name;
    }
    static class Cell {
        Object slot; Item item; int qty;
    }

    Activity act;
    Object game;
    ClassLoader cl;
    int blockId = -1;
    boolean ready, errorShown;
    volatile boolean open;
    final List<Item> items = new ArrayList<Item>();
    final ConcurrentLinkedQueue<Runnable> gameQueue = new ConcurrentLinkedQueue<Runnable>();
    Bitmap terrain, itemAtlas;
    Screen screen;
    Item prize;
    int prizeQty;
    long prizeAt;

    public void onLoad(Activity a) { act = a; }

    public void onWorldEnter(Object renderer) {
        gameQueue.clear();
        prize = null;
    }

    public void onTick(Object renderer) {
        try {
            game = renderer;
            if (!ready) init();
            Runnable r;
            while ((r = gameQueue.poll()) != null) r.run();
            if (prize != null && System.currentTimeMillis() >= prizeAt) deliver();
            if (!open && tapped()) show();
        } catch (Throwable t) {
            fail(t);
        }
    }

    // ---------- reflection ----------
    static Field field(Class<?> c, String n) throws Exception {
        for (; c != null; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(n);
                f.setAccessible(true);
                return f;
            } catch (NoSuchFieldException e) { }
        }
        throw new NoSuchFieldException(n);
    }
    static Object get(Object o, String n) throws Exception {
        return field(o.getClass(), n).get(o);
    }
    Object call(String cls, String name, Object... args) throws Exception {
        for (Method m : cl.loadClass(P + cls).getDeclaredMethods()) {
            if (m.getName().equals(name) && m.getParameterTypes().length == args.length) {
                m.setAccessible(true);
                return m.invoke(null, args);
            }
        }
        throw new NoSuchMethodException(name);
    }

    void init() throws Exception {
        cl = game.getClass().getClassLoader();
        call("ModLoader", "ensure");
        Map<?, ?> byKey = (Map<?, ?>) field(cl.loadClass(P + "ModLoader"), "byKey").get(null);
        for (Object t : byKey.values()) {
            if ("upgrader".equals(get(t, "key")) && "upgrader".equals(get(t, "mod")))
                blockId = (Integer) get(t, "id");
        }
        for (Object id : (List<?>) call("ModCreative", "itemIds")) add((Integer) id, false);
        for (Object id : (List<?>) call("ModCreative", "blockIds")) add((Integer) id, true);
        for (Object t : byKey.values()) add((Integer) get(t, "id"), (Boolean) get(t, "block"));
        Collections.sort(items, new Comparator<Item>() {
            public int compare(Item a, Item b) { return Double.compare(a.cost, b.cost); }
        });
        Constructor<?> c = cl.loadClass(P + "StorageUI")
                .getDeclaredConstructor(Activity.class, int.class, int.class);
        c.setAccessible(true);
        Object ui = c.newInstance(act, 0, 0);
        Method atlas = ui.getClass().getDeclaredMethod("loadAtlas", boolean.class);
        atlas.setAccessible(true);
        terrain = (Bitmap) atlas.invoke(ui, true);
        itemAtlas = (Bitmap) atlas.invoke(ui, false);
        ready = true;
    }

    // narx: o'yin do'konining sotish narxi
    Item add(int id, boolean block) {
        Item old = find(id, block);
        if (old != null || id == 0) return old;
        try {
            Item it = new Item();
            it.id = id;
            it.block = block;
            it.value = it.cost = price(id, block);
            Object row = call("StorageUI$Row", "raw", id, block, 1, 0, true);
            it.col = (Integer) get(row, "col");
            it.row = (Integer) get(row, "row");
            it.name = (String) get(row, "name");
            if ("locked chest".equalsIgnoreCase(it.name)) it.value = it.cost = 6000;
            it.cat = category(id, block);
            it.maxDur = (Integer) get(row, "maxDur");
            it.stair = block && (Boolean) get(row, "escada");
            items.add(it);
            return it;
        } catch (Exception e) {
            android.util.Log.w("Upgrader", "skip " + id, e);
            return null;
        }
    }

    final Map<String, Double> prices = new HashMap<String, Double>();
    final Map<Integer, Integer> cats = new HashMap<Integer, Integer>();

    // bo'limlar
    static final String[] TABS = {"ALL", "BLOCKS", "TOOLS", "ARMOR", "FOOD", "DECOR", "OTHER"};
    static final String[] CAT_RULES = {
        // TOOLS
        "(ESPADA|MACHADO|PICARETA|PA)([0-5_].*)?|ARCO.*|FLECHA.*|MAGIC.*|HAMMER.*|HOE|SHEAR|FISHINGROD.*|FLINTNSTEEL|SERRA_ORC|GRENADE.*|BOMB.*",
        // ARMOR
        "(CAPACETE|JAQUETA|CALCA|ESCUDO)[0-9_].*|NEWHAT.*|HEAD.|MOCHILA.*|MININGHELMET|CAP_MERGULHO|OCULOS_SOL|CREEPERMASK|JETPACK.*|FLAPPY_WINGS|.*LEGGING",
        // FOOD
        "PIZZA.*|HAMBURGUER|XBURGUER|BOLO.*|SANDUBA.*|SALADA|SASHIMI|SCARGOUT|MACARRAO.*|SOPA.*|SUCO.*|COFFEE.*|CRUDED_MILK.*|CHEESE.*|CARNE.*|FRANGO.*|PORCO.*|COOKED.*|FISH[0-9]|RAW_.*|PERNA_SAPO.*|PAO.*|COOKIES.*|BAKEDPOTATO|APPLE|BLUEBERRY|LEMON|ORANGE|TOMATE|CENOURA|POTATO|CEBOLA|ALFACE|SUGAR",
        // DECOR
        "(CAMA|SLEEPINGBAG|SOFA|PORTA|ARMARIO|BIBLIOTECA|ESTATUA|CADEIRA|MESA|FENCE|PLAT|VASO|NEW_VASO|QUADRO|LUMINARIA|LAREIRA|POSTE|ARANDELA|ESTANDE|JANELA|VIDRO|TOCHA|RELOGIO|BAU|FORNO|CAMPFIRE|COFRE|PLACA|ROLO|CEMI).*",
    };

    // TABS ichidagi raqam: 1 bloklar, 2..5 CAT_RULES, 6 boshqalar
    int category(int id, boolean block) {
        if (block) return 1;
        Integer c = cats.get(id);
        return c == null ? 6 : c;
    }

    double price(int id, boolean block) throws Exception {
        if (prices.isEmpty()) {
            loadPrices("OtherTipos", false);
            loadPrices("BlocosTipos", true);
            applyRecipes();
        }
        Double v = prices.get(block + ":" + id);
        if (v != null) return v;
        if (id == blockId) return 500;
        // ro'yxatda yo'q: o'yin narxi, 20 dan 500 gacha
        Method sell = cl.loadClass("com.fsilva.marcelo.lostminer.globalvalues.OtherTipos")
                .getDeclaredMethod("precoToSell", int.class, boolean.class, int.class);
        sell.setAccessible(true);
        return Math.max(20, Math.min(500, (Float) sell.invoke(null, id, block, 1)));
    }

    // xomashyo va siz aytgan narxlar: retsept bilan o'zgarmaydi
    static final String FIXED =
            "JETPACK1|JETPACK2|BARRA_.*|PEDRA_DIAMANTE|RUBY_GEM|EMERALD_GEM|CARVAO_CRU|CHAVE1|TREASURE";
    final Set<String> fixedKeys = new HashSet<String>();

    // yasaladigan narsa narxi = ingredientlar narxi yig'indisi / chiqadigan soni
    void applyRecipes() {
        try {
            List<Object> recipes = new ArrayList<Object>();
            addRecipes(recipes, "Recipes");
            addRecipes(recipes, "FornoRecipes");
            // bir necha marta: ingredientning o'zi ham yasaladigan bo'lishi mumkin
            for (int pass = 0; pass < 6; pass++) {
                Map<String, Double> made = new HashMap<String, Double>();
                for (Object r : recipes) {
                    boolean oven = r.getClass().getSimpleName().endsWith("Forno");
                    int product = (Integer) get(r, "idProduto");
                    boolean productBlock = (Boolean) get(r, "ehBoxProduto");
                    String key = productBlock + ":" + product;
                    if (product == 0 || fixedKeys.contains(key)) continue;
                    int out = (Integer) get(r, oven ? "quantidade" : "quantProduto");
                    double sum = 0;
                    for (int k = 1; k <= (oven ? 1 : 4); k++) {
                        int id = (Integer) get(r, "idIngrediente" + k);
                        int count = oven ? 1 : (Integer) get(r, "quant" + k);
                        if (id == 0 || count <= 0) continue;
                        sum += count * price(id, (Boolean) get(r, "ehBox" + k));
                    }
                    if (sum <= 0) continue;
                    double v = Math.max(1, sum / Math.max(1, out));
                    Double old = made.get(key);
                    // bir nechta retsept bo'lsa eng arzoni olinadi
                    if (old == null || v < old) made.put(key, v);
                }
                prices.putAll(made);
            }
        } catch (Throwable t) {
            fail(t);
        }
    }

    void addRecipes(List<Object> to, String cls) throws Exception {
        Class<?> c = cl.loadClass("com.fsilva.marcelo.lostminer.itens." + cls);
        Method instance = c.getDeclaredMethod("getIntancia");
        instance.setAccessible(true);
        Object book = instance.invoke(null);
        List<?> list = (List<?>) get(book, "listaToRecipeBook");
        if (list == null || list.isEmpty()) {
            Method init = c.getDeclaredMethod("inicializa");
            init.setAccessible(true);
            init.invoke(book);
            list = (List<?>) get(book, "listaToRecipeBook");
        }
        for (Object r : list) {
            to.add(r);
            List<?> other = (List<?>) get(r, "alternatives");
            if (other != null) to.addAll(other);
        }
    }

    void loadPrices(String cls, boolean block) throws Exception {
        Field[] fields = cl.loadClass("com.fsilva.marcelo.lostminer.globalvalues." + cls)
                .getDeclaredFields();
        for (Field f : fields) {
            if (f.getType() != int.class || !Modifier.isStatic(f.getModifiers())) continue;
            f.setAccessible(true);
            if (!block) {
                for (int k = 0; k < CAT_RULES.length; k++)
                    if (f.getName().matches(CAT_RULES[k])) cats.put(f.getInt(null), k + 2);
            }
            if (!block && f.getName().matches(FIXED)) fixedKeys.add("false:" + f.getInt(null));
            double v = priceOf(f.getName(), block);
            if (v <= 0) continue;
            String key = block + ":" + f.getInt(null);
            Double old = prices.get(key);
            if (old == null || v > old) prices.put(key, v);
        }
    }

    static double priceOf(String name, boolean block) {
        if (!block) {
            java.util.regex.Matcher m = java.util.regex.Pattern.compile(
                    "(ESPADA|MACHADO|PICARETA|PA|CAPACETE|JAQUETA|CALCA)([0-5][bc]?)(_UP)?(_BROKEN)?")
                    .matcher(name);
            if (m.matches()) {
                String kind = m.group(1);
                boolean armor = kind.equals("CAPACETE") || kind.equals("JAQUETA")
                        || kind.equals("CALCA");
                int tier = Arrays.asList(armor ? ARMOR_TIERS : TOOL_TIERS).indexOf(m.group(2));
                if (tier < 0) return 0;
                int units = kind.equals("JAQUETA") ? 8 : kind.equals("CALCA") ? 7
                        : kind.equals("CAPACETE") ? 5 : kind.equals("ESPADA") ? 2
                        : kind.equals("PA") ? 1 : 3;
                double v = units * (armor ? ARMOR_UNIT : TOOL_UNIT)[tier];
                if (m.group(3) != null) v *= 1.5;
                if (m.group(4) != null) v *= 0.3;
                return Math.round(v);
            }
        }
        for (String[] rule : block ? BLOCK_PRICES : ITEM_PRICES)
            if (name.matches(rule[0])) return Double.parseDouble(rule[1]);
        return 0;
    }

    static String num(double v) {
        return v == Math.rint(v) ? String.valueOf((long) v) : String.format(Locale.US, "%.1f", v);
    }

    // Upgrader atrofida necha katakdan turib ochiladi
    static final int OPEN_RADIUS = 1;

    boolean tapped() throws Exception {
        if (!(Boolean) get(game, "clique_upB") || !(Boolean) get(game, "um_clique")) return false;
        int[] p = (int[]) get(game, "last_pos");
        if (p[0] != (Integer) get(game, "last_interact_i")
                || p[1] != (Integer) get(game, "last_interact_j")) return false;
        int tipo = (Integer) get(game, "last_interact_tipo");
        if (tipo == blockId) return true;
        if (tipo != 0) return false;
        // bo'sh katak bosilgan: yonida Upgrader bormi
        for (Field f : game.getClass().getDeclaredFields()) {
            if (!f.getType().getName().endsWith(".chunk.AllChunks")) continue;
            f.setAccessible(true);
            Object world = f.get(game);
            Method item = world.getClass().getDeclaredMethod("getItem", int.class, int.class);
            item.setAccessible(true);
            for (int dx = -OPEN_RADIUS; dx <= OPEN_RADIUS; dx++)
                for (int dy = -OPEN_RADIUS; dy <= OPEN_RADIUS; dy++)
                    if ((Integer) item.invoke(world, p[0] + dx, p[1] + dy) == blockId) return true;
            break;
        }
        return false;
    }

    // ---------- inventory (faqat o'yin oqimida) ----------
    Item find(int id, boolean block) {
        for (Item i : items) if (i.id == id && i.block == block) return i;
        return null;
    }

    List<Cell> snapshot() throws Exception {
        Cell[] cells = new Cell[36];
        int bag = 0;
        for (Object s : (List<?>) call("StoragePlayer", "read", game, true)) {
            int index = (Integer) get(s, "index");
            int at = (Boolean) get(s, "hotbar") ? 27 + index : bag++;
            if (at < 0 || at >= 36) continue;
            Cell c = new Cell();
            c.slot = s;
            c.item = add((Integer) get(s, "id"), (Boolean) get(s, "block"));
            c.qty = (Integer) get(s, "qty");
            cells[at] = c;
        }
        return Arrays.asList(cells);
    }

    int total(Item it) throws Exception {
        int n = 0;
        for (Cell c : snapshot()) if (c != null && c.item == it) n += c.qty;
        return n;
    }

    void refresh() {
        try {
            final List<Cell> cells = snapshot();
            act.runOnUiThread(new Runnable() { public void run() {
                if (screen != null) { screen.cells = cells; screen.invalidate(); }
            }});
        } catch (Throwable t) { fail(t); }
    }

    void bet(final Item from, final int slotAt, final int count,
             final Item target, final int targetCount, final double chance) {
        gameQueue.add(new Runnable() { public void run() {
            try {
                if (prize != null) return;
                if (total(from) < count) { refresh(); return; }
                List<Cell> cells = snapshot();
                int left = count;
                // avval tanlangan katakdan, keyin boshqalaridan olinadi
                for (int k = -1; k < 36 && left > 0; k++) {
                    int at = k < 0 ? slotAt : k;
                    Cell c = cells.get(at);
                    if (c == null || c.item != from || (k >= 0 && at == slotAt)) continue;
                    left -= (Integer) call("StoragePlayer", "remove", game, c.slot,
                            Math.min(left, c.qty));
                }
                if (left > 0) {
                    give(from, count - left);
                    refresh();
                    return;
                }
                final boolean win = Math.random() < chance;
                if (win) {
                    prize = target;
                    prizeQty = targetCount;
                    prizeAt = System.currentTimeMillis() + 2600;
                }
                // yutsa strelka sariq yoyda, yutqazsa undan tashqarida to'xtaydi
                final float stop = (float) (win ? Math.random() * chance
                        : chance + Math.random() * (1 - chance));
                act.runOnUiThread(new Runnable() { public void run() {
                    if (screen != null) screen.spin(stop * 360f, win);
                }});
                refresh();
            } catch (Throwable t) { fail(t); }
        }});
    }

    void give(Item it, int count) throws Exception {
        if (count <= 0) return;
        int dur = it.maxDur > 0 ? it.maxDur : 0;
        int before = total(it);
        call("StoragePlayer", "give", game, it.id, it.block, count, dur, null);
        int left = count - (total(it) - before);
        if (left > 0)
            call("StoragePlayer", "dropOnGround", game, it.id, it.block, left, dur, null);
    }

    void deliver() throws Exception {
        Item it = prize;
        prize = null;
        give(it, prizeQty);
        refresh();
    }

    void fail(final Throwable t) {
        if (errorShown || act == null) return;
        errorShown = true;
        android.util.Log.e("Upgrader", "error", t);
        act.runOnUiThread(new Runnable() { public void run() {
            Toast.makeText(act, "Upgrader error: " + t, Toast.LENGTH_LONG).show();
        }});
    }

    void show() throws Exception {
        open = true;
        final List<Cell> cells = snapshot();
        act.runOnUiThread(new Runnable() { public void run() {
            Dialog d = new Dialog(act);
            d.requestWindowFeature(Window.FEATURE_NO_TITLE);
            screen = new Screen(act, d);
            screen.cells = cells;
            d.setContentView(screen);
            d.setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
                public void onDismiss(android.content.DialogInterface x) { open = false; screen = null; }
            });
            d.show();
            d.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            d.getWindow().setLayout(-1, -1);
        }});
    }

    // ---------- oyna ----------
    class Screen extends View {
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        final Dialog dialog;
        List<Cell> cells;
        Cell stake;
        Item target;
        float scale, ox, oy, angle, stop;
        long spinStart;
        double shownChance;
        String result = "";
        boolean picking;
        String query = "";
        int tab;
        float scroll, downX, downY, lastY;
        boolean dragged;
        int stakeQty = 1, targetQty = 1, stakeAt, stakeMax = 1;

        Screen(Context c, Dialog d) {
            super(c);
            dialog = d;
            p.setTypeface(Typeface.MONOSPACE);
        }

        double odds(Item t, int n) {
            double base = 0.9 * stake.item.value * stakeQty / (t.cost * n);
            return Math.max(0.001, Math.min(0.9, base) * RARITY_CHANCE[rarity(t)]);
        }

        double chance() {
            return stake == null || target == null ? 0 : odds(target, targetQty);
        }

        void stepper(Canvas c, float x, int count) {
            String[] labels = {"-10", "-", "" + count, "+", "+10"};
            for (int i = 0; i < 5; i++) {
                if (i != 2) box(c, x + 4 + i * 26, 164, 24, 26, 0xff2b3143, 0xff454c63);
                text(c, labels[i], x + 16 + i * 26, 182, i == 2 ? 15 : 11,
                        i == 2 ? 0xffffe27a : 0xffffffff);
            }
        }

        void spin(float deg, boolean win) {
            stop = deg;
            spinStart = System.currentTimeMillis();
            result = win ? "YOU WON!" : "YOU LOST";
            invalidate();
        }

        boolean spinning() { return System.currentTimeMillis() - spinStart < 2500; }

        void box(Canvas c, float l, float t, float w, float h, int fill, int line) {
            p.setStyle(Paint.Style.FILL); p.setColor(fill);
            c.drawRect(l, t, l + w, t + h, p);
            p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2); p.setColor(line);
            c.drawRect(l, t, l + w, t + h, p);
            p.setStyle(Paint.Style.FILL);
        }

        void text(Canvas c, String s, float x, float y, float size, int color) {
            p.setTextSize(size); p.setColor(color); p.setTextAlign(Paint.Align.CENTER);
            p.setFakeBoldText(true);
            c.drawText(s, x, y, p);
        }

        void icon(Canvas c, Item it, float x, float y, float size) {
            Bitmap b = it.block ? terrain : itemAtlas;
            if (b == null || it.col < 0 || it.row < 0) return;
            int t = b.getWidth() / (it.block ? 16 : 64);
            p.setFilterBitmap(false);
            p.setColor(0xffffffff);
            c.save();
            if (it.stair) {
                // zina shakli: yuqori o'ng chorak kesib tashlanadi
                Path shape = new Path();
                shape.moveTo(x, y);
                shape.lineTo(x + size / 2, y);
                shape.lineTo(x + size / 2, y + size / 2);
                shape.lineTo(x + size, y + size / 2);
                shape.lineTo(x + size, y + size);
                shape.lineTo(x, y + size);
                shape.close();
                c.clipPath(shape);
            }
            c.drawBitmap(b, new Rect(it.col * t, it.row * t, (it.col + 1) * t, (it.row + 1) * t),
                    new RectF(x, y, x + size, y + size), p);
            c.restore();
        }

        @Override
        protected void onDraw(Canvas c) {
            scale = Math.min(getWidth() / 488f, getHeight() / 409f) * 0.96f;
            ox = (getWidth() - 488 * scale) / 2;
            oy = (getHeight() - 409 * scale) / 2;
            c.translate(ox, oy);
            c.scale(scale, scale);

            box(c, 2, 2, 484, 405, 0xff202533, 0xff0d0f16);
            text(c, "ITEM UPGRADER", 244, 29, 24, 0xffffffff);
            text(c, "X", 468, 27, 20, 0xffaab0c0);

            for (int side = 0; side < 2; side++) {
                float x = side == 0 ? 16 : 336;
                box(c, x, 40, 136, 156, 0xff171b26, 0xff3a4054);
                Item it = side == 0 ? (stake == null ? null : stake.item) : target;
                if (it == null) {
                    text(c, side == 0 ? "Select item" : "Target", x + 68, 122, 14, 0xff777f95);
                } else {
                    int n = side == 0 ? stakeQty : targetQty;
                    icon(c, it, x + 50, 50, 36);
                    text(c, it.name, x + 68, 112, 12, 0xffffffff);
                    text(c, "Value: " + num((side == 0 ? it.value : it.cost) * n),
                            x + 68, 140, 15, 0xffaab0c0);
                    if (side == 1)
                        text(c, RARITY_NAME[rarity(it)], x + 68, 156, 11, RARITY_COLOR[rarity(it)]);
                    stepper(c, x, n);
                }
            }

            // g'ildirak
            double ch = spinStart > 0 ? shownChance : chance();
            RectF ring = new RectF(182, 58, 306, 182);
            p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(18); p.setColor(0xff151924);
            c.drawOval(ring, p);
            p.setColor(0xfff5b63c);
            c.drawArc(ring, -90, (float) (360 * ch), false, p);
            p.setStyle(Paint.Style.FILL);
            long dt = System.currentTimeMillis() - spinStart;
            if (spinStart > 0) {
                float k = Math.min(1f, dt / 2500f);
                float ease = 1 - (1 - k) * (1 - k) * (1 - k);
                angle = (1440 + stop) * ease;
            }
            c.save();
            c.rotate(angle, 244, 120);
            Path arrow = new Path();
            arrow.moveTo(236, 44); arrow.lineTo(252, 44); arrow.lineTo(244, 66); arrow.close();
            p.setColor(0xffffe27a);
            c.drawPath(arrow, p);
            c.restore();
            text(c, String.format(Locale.US, "%.2f%%", ch * 100), 244, 123, 22, 0xfff08a3c);
            text(c, "chance", 244, 142, 14, 0xffaab0c0);
            if (spinStart > 0 && !spinning()) text(c, result, 244, 201, 13, 0xffffe27a);

            box(c, 16, 207, 236, 37, stake != null && target != null && !spinning()
                    ? 0xffc9971f : 0xff5a5340, 0xfff5d060);
            text(c, "UPGRADE", 134, 232, 17, 0xff1b1b1b);
            String[] labels = {"x2", "x4", "x8", "30%", "50%", "70%"};
            int[] colors = {-1, -1, -1, 0xffef5b50, 0xfff5c542, 0xff5fd36a};
            for (int i = 0; i < 6; i++) {
                box(c, 262 + i * 35.5f, 207, 33, 37, 0xff2b3143, 0xff454c63);
                text(c, labels[i], 278.5f + i * 35.5f, 231, 13, colors[i]);
            }

            text(c, "Inventory", 148, 264, 14, 0xffaab0c0);
            for (int i = 0; i < 36; i++) {
                float x = 106 + (i % 9) * 30.5f;
                float y = 270 + (i / 9) * 31 + (i >= 27 ? 6 : 0);
                Cell cell = cells == null ? null : cells.get(i);
                box(c, x, y, 30, 30, 0xff161a25, stake != null && cell != null
                        && sameSlot(stake, cell) ? 0xfff5b63c : 0xff353b4f);
                if (cell == null) continue;
                if (cell.item == null) {
                    text(c, "?", x + 15, y + 20, 14, 0xff555c70);
                } else {
                    icon(c, cell.item, x + 4, y + 4, 22);
                    text(c, "" + cell.qty, x + 22, y + 28, 10, 0xffffffff);
                }
            }
            if (picking) drawPicker(c);
            if (spinStart > 0 && spinning()) postInvalidateDelayed(16);
        }

        // tikilgan buyumdan qimmatroq barcha buyumlar
        List<Item> targets() {
            List<Item> list = new ArrayList<Item>();
            if (stake == null) return list;
            String q = query.trim().toLowerCase();
            for (Item i : items)
                if ((tab == 0 || i.cat == tab)
                        && (q.length() == 0 || (i.name != null && i.name.toLowerCase().contains(q))))
                    list.add(i);
            return list;
        }

        float maxScroll(int count) {
            return Math.max(0, (count + 5) / 6 * 73 - 296);
        }

        void drawPicker(Canvas c) {
            box(c, 8, 40, 472, 361, 0xff171b26, 0xfff5b63c);
            box(c, 16, 45, 230, 25, 0xff2b3143, 0xff454c63);
            text(c, query.length() == 0 ? "Search..." : query, 121, 63, 13,
                    query.length() == 0 ? 0xff777f95 : 0xffffffff);
            if (query.length() > 0) text(c, "x", 232, 63, 15, 0xffef5b50);
            text(c, "Qty:", 288, 63, 13, 0xffaab0c0);
            String[] q = {"-10", "-", "" + targetQty, "+", "+10"};
            for (int k = 0; k < 5; k++) {
                if (k != 2) box(c, 314 + k * 31, 45, 29, 25, 0xff2b3143, 0xff454c63);
                text(c, q[k], 328.5f + k * 31, 63, 12, k == 2 ? 0xffffe27a : 0xffffffff);
            }

            List<Item> list = targets();
            scroll = Math.max(0, Math.min(maxScroll(list.size()), scroll));
            for (int k = 0; k < TABS.length; k++) {
                float tx = 16 + k * 65;
                box(c, tx, 74, 62, 22, k == tab ? 0xffc9971f : 0xff2b3143, 0xff454c63);
                text(c, TABS[k], tx + 31, 89, 11, k == tab ? 0xff1b1b1b : 0xffffffff);
            }
            c.save();
            c.clipRect(12, 100, 476, 396);
            for (int n = 0; n < list.size(); n++) {
                float x = 16 + (n % 6) * 75.5f, y = 100 + (n / 6) * 73 - scroll;
                if (y > 396 || y + 70 < 100) continue;
                Item i = list.get(n);
                box(c, x, y, 72, 70, 0xff202533, i == target ? 0xffffffff : RARITY_COLOR[rarity(i)]);
                icon(c, i, x + 22, y + 4, 28);
                text(c, num(i.cost * targetQty), x + 36, y + 48, 12, 0xffaab0c0);
                text(c, String.format(Locale.US, "%.1f%%", odds(i, targetQty) * 100),
                        x + 36, y + 64, 13, 0xfff08a3c);
            }
            c.restore();
            if (list.isEmpty()) text(c, "Nothing found", 244, 220, 15, 0xff777f95);
            float max = maxScroll(list.size());
            if (max > 0) box(c, 470, 100 + (scroll / max) * 256, 4, 40, 0xfff5b63c, 0xfff5b63c);
        }

        void search() {
            final android.widget.EditText input = new android.widget.EditText(getContext());
            input.setSingleLine(true);
            input.setText(query);
            new android.app.AlertDialog.Builder(getContext())
                    .setTitle("Search item")
                    .setView(input)
                    .setPositiveButton("OK", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(android.content.DialogInterface d, int w) {
                            query = input.getText().toString();
                            scroll = 0;
                            invalidate();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        }

        boolean sameSlot(Cell a, Cell b) {
            try {
                return get(a.slot, "index").equals(get(b.slot, "index"))
                        && get(a.slot, "hotbar").equals(get(b.slot, "hotbar"));
            } catch (Exception e) { return false; }
        }

        // goal: umumiy qiymati shunga eng yaqin nishon
        void pick(double goal) {
            if (stake == null) return;
            double best = Double.MAX_VALUE;
            for (Item i : items) {
                if (i.cost * targetQty <= stake.item.value * stakeQty) continue;
                double diff = Math.abs(Math.log(i.cost * targetQty / goal));
                if (diff < best) { best = diff; target = i; }
            }
        }

        void pickChance(double wanted) {
            if (stake == null) return;
            double best = Double.MAX_VALUE;
            for (Item i : items) {
                if (i.cost * targetQty <= stake.item.value * stakeQty) continue;
                double diff = Math.abs(odds(i, targetQty) - wanted);
                if (diff < best) { best = diff; target = i; }
            }
        }

        // bosilgan -10, -, +, +10 tugmasi bo'yicha yangi son
        int step(int count, int button, int max) {
            int[] by = {-10, -1, 0, 1, 10};
            return Math.max(1, Math.min(max, count + by[Math.max(0, Math.min(4, button))]));
        }

        @Override
        public boolean onTouchEvent(MotionEvent e) {
            float x = (e.getX() - ox) / scale, y = (e.getY() - oy) / scale;
            if (e.getAction() == MotionEvent.ACTION_DOWN) {
                downX = x;
                downY = lastY = y;
                dragged = false;
                return true;
            }
            if (e.getAction() == MotionEvent.ACTION_MOVE) {
                if (Math.abs(x - downX) > 8 || Math.abs(y - downY) > 8) dragged = true;
                if (picking && dragged && downY >= 100) {
                    scroll += lastY - y;
                    invalidate();
                }
                lastY = y;
                return true;
            }
            if (e.getAction() != MotionEvent.ACTION_UP || dragged) return true;
            if (x > 445 && y < 40) {
                if (picking) { picking = false; invalidate(); }
                else dialog.dismiss();
                return true;
            }
            if (spinStart > 0 && spinning()) return true;
            if (picking) {
                if (y < 72) {
                    if (x >= 314 && x < 469) targetQty = step(targetQty, (int) ((x - 314) / 31), 64);
                    else if (query.length() > 0 && x >= 218 && x < 250) { query = ""; scroll = 0; }
                    else if (x >= 16 && x < 218) search();
                } else if (y < 98) {
                    if (x >= 16 && x < 471) {
                        tab = Math.min(TABS.length - 1, (int) ((x - 16) / 65));
                        scroll = 0;
                    }
                } else if (x >= 16 && x < 469 && y >= 100 && y < 396) {
                    List<Item> list = targets();
                    int n = (int) ((y - 100 + scroll) / 73) * 6 + Math.min(5, (int) ((x - 16) / 75.5f));
                    if (n < list.size()) {
                        target = list.get(n);
                        spinStart = 0;
                        angle = 0;
                        picking = false;
                    }
                }
            } else if (stake != null && y >= 160 && y < 196 && x > 16 && x < 152) {
                stakeQty = step(stakeQty, (int) ((x - 20) / 26), stakeMax);
                spinStart = 0;
                angle = 0;
            } else if (target != null && y >= 160 && y < 196 && x > 336 && x < 472) {
                targetQty = step(targetQty, (int) ((x - 340) / 26), 64);
                spinStart = 0;
                angle = 0;
            } else if (x > 336 && x < 472 && y > 40 && y < 196) {
                picking = stake != null;
                query = "";
                tab = 0;
                scroll = 0;
            } else if (y > 207 && y < 244) {
                if (x > 16 && x < 252 && stake != null && target != null) {
                    shownChance = chance();
                    spinStart = 0;
                    bet(stake.item, stakeAt, stakeQty, target, targetQty, shownChance);
                    stake = null;
                } else if (x >= 262 && x < 475 && stake != null) {
                    int i = Math.min(5, (int) ((x - 262) / 35.5f));
                    double v = stake.item.value * stakeQty;
                    double[] goals = {v * 2, v * 4, v * 8};
                    double[] percents = {0.3, 0.5, 0.7};
                    if (i < 3) pick(goals[i]);
                    else pickChance(percents[i - 3]);
                }
            } else if (y > 270 && x > 106 && x < 381 && cells != null) {
                int col = (int) ((x - 106) / 30.5f);
                int row = y >= 369 ? 3 : (int) ((y - 270) / 31);
                int at = row * 9 + col;
                if (col < 9 && at < 36 && cells.get(at) != null && cells.get(at).item != null) {
                    stake = cells.get(at);
                    spinStart = 0;
                    angle = 0;
                    stakeAt = at;
                    stakeQty = 1;
                    int have = 0;
                    for (Cell k : cells) if (k != null && k.item == stake.item) have += k.qty;
                    stakeMax = Math.max(1, Math.min(64, have));
                }
            }
            invalidate();
            return true;
        }
    }
}
