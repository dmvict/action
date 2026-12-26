package net.bdew.wurm.action;

import com.wurmonline.client.comm.ServerConnectionListenerClass;
import com.wurmonline.client.game.inventory.InventoryMetaItem;
import com.wurmonline.client.renderer.PickableUnit;
import com.wurmonline.client.renderer.cell.CellRenderable;
import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
import com.wurmonline.client.renderer.gui.PaperDollSlot;
import com.wurmonline.mesh.Tiles;
import com.wurmonline.shared.constants.PlayerAction;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ActionHandler {
    public static boolean showActionNums = false;

    public static boolean handleInput(final String cmd, final String[] data) {
        if (cmd.equals("act_show")) {
            if (data.length == 2) {
                if (data[1].equals("on")) {
                    ActionMod.hud.consoleOutput("Action numbers on");
                    showActionNums = true;
                    return true;
                } else if (data[1].equals("off")) {
                    ActionMod.hud.consoleOutput("Action numbers off");
                    showActionNums = false;
                    return true;
                }
            }
            ActionMod.hud.consoleOutput("Usage: act_show {on|off}");
            return true;
        } else if (cmd.equals("act_default")) {
            if (data.length == 2) {
                try {
                    if (data[1].equals("save")) {
                        ActionMod.defaultAction.saveProperties(DefaultAction.CONFIG_PATH.toString());
                        ActionMod.hud.consoleOutput("Saved default actions to file " + DefaultAction.CONFIG_PATH.toString());
                        return true;
                    } else if (data[1].equals("load")) {
                        ActionMod.defaultAction.defaultProps = new HashMap<>();
                        ActionMod.defaultAction.patterns = new HashMap<>();
                        DefaultAction.loadDefaultActios(ActionMod.defaultAction);
                        ActionMod.hud.consoleOutput("Loaded default actions from file " + DefaultAction.CONFIG_PATH.toString());
                        return true;
                    } else if (data[1].equals("print")) {
                        System.out.println(ActionMod.defaultAction.toString());
                        return true;
                    }
                } catch (Throwable e) {
                    ActionMod.hud.consoleOutput("act: cannot handle default properties");
                    ActionMod.hud.consoleOutput(e.toString());
                }
            }
            ActionMod.hud.consoleOutput("Usage: act_default {load|save}");
            return true;
        } else if (cmd.equals("act")) {
            // Stitch it back together with spaces, without the leading 'act' and get a list of strings split by |
            final String[] commands = String.join(" ", Arrays.copyOfRange(data, 1, data.length)).split("\\|");
            for (String nextCmd : commands) {
                // Remove leading/trailing whitespace, then split it apart and parse it
                final String[] nextCmdSplit = nextCmd.trim().split(" ");
                try {
                    if (nextCmdSplit.length == 2)
                        parseAct(nextCmdSplit[0], nextCmdSplit[1]);
                    else
                        ActionMod.hud.consoleOutput("Usage: act <id> <modifier>[|<id> <modifier>|...]");
                } catch (Throwable roe) {
                    throw new RuntimeException(roe);
                }
            }
            return true;
        }
        return false;
    }

    private static void sendAreaAction(final PlayerAction action, final Predicate<Long> filter) {
        sendLocalAction(action, +1, +1, filter);
        sendLocalAction(action, +1, +0, filter);
        sendLocalAction(action, +1, -1, filter);

        sendLocalAction(action, +0, +1, filter);
        sendLocalAction(action, +0, +0, filter);
        sendLocalAction(action, +0, -1, filter);

        sendLocalAction(action, -1, +1, filter);
        sendLocalAction(action, -1, +0, filter);
        sendLocalAction(action, -1, -1, filter);
    }

    private static void sendLocalAction(final PlayerAction action, int xo, int yo, final Predicate<Long> filter) {
        int x = ActionMod.hud.getWorld().getPlayerCurrentTileX();
        int y = ActionMod.hud.getWorld().getPlayerCurrentTileY();
        long tid = Tiles.getTileId(x + xo, y + yo, 0);
        if (filter == null || filter.test(tid)) {
            ActionMod.hud.sendAction(action, tid);
        }
    }

    private static boolean isTreeTile(final long tileId) {
        int x = Tiles.decodeTileX(tileId);
        int y = Tiles.decodeTileY(tileId);
        Tiles.Tile tileType = ActionMod.hud.getWorld().getNearTerrainBuffer().getTileType(x, y);
        return tileType.isTree() || tileType.isBush();
    }

    private static void parseAct(final String strId, final String target) throws ReflectiveOperationException {
        final Optional<Target> targetOptE = Target.parseTargetSafe(target);

        if (targetOptE.isPresent()) {
            Target targetE = targetOptE.get();

            if (strId.equals(DefaultAction.ActionKind.DEFAULT.name().toLowerCase())) {
                Short default_id = ActionMod.defaultAction.getAction(targetE, DefaultAction.ActionKind.DEFAULT, ActionMod.hud);
                act(default_id, targetE, target);
            } else if (strId.equals(DefaultAction.ActionKind.ALT.name().toLowerCase())) {
                Short alt_id = ActionMod.defaultAction.getAction(targetE, DefaultAction.ActionKind.ALT, ActionMod.hud);
                act(alt_id, targetE, target);
            } else {
                try {
                    final short id = Short.parseShort(strId);
                    act(id, targetE, target);
                } catch (NumberFormatException nfe) {
                    ActionMod.hud.consoleOutput("act: Error parsing id '" + strId + "'");
                    return;
                }
            }
        }
    }

    private static void act(final short id, final Target targetE, final String targetStr) {
        final PlayerAction act = new PlayerAction(id, PlayerAction.ANYTHING, "", false);

        switch (targetE) {
            case HOVER:
                ActionMod.hud.getWorld().sendHoveredAction(act);
                break;
            case BODY:
                // Original logic also unwrapped the fetched value
                ActionMod.hud.sendAction(act, Reflect.getBodyItem(ActionMod.hud.getPaperDollInventory()).get().getId());
                break;
            case TILE:
                ActionMod.hud.getWorld().sendLocalAction(act);
                break;
            case TILE_N:
                sendLocalAction(act, 0, -1, null);
                break;
            case TILE_W:
                sendLocalAction(act, -1, 0, null);
                break;
            case TILE_NW:
                sendLocalAction(act, -1, -1, null);
                break;
            case TILE_NE:
                sendLocalAction(act, 1, -1, null);
                break;
            case TILE_S:
                sendLocalAction(act, 0, 1, null);
                break;
            case TILE_E:
                sendLocalAction(act, 1, 0, null);
                break;
            case TILE_SE:
                sendLocalAction(act, 1, 1, null);
                break;
            case TILE_SW:
                sendLocalAction(act, -1, 1, null);
                break;
            case ACTIVATED:
                Optional<InventoryMetaItem> t = Reflect.getActiveToolItem(ActionMod.hud);
                if (t.isPresent())
                    ActionMod.hud.sendAction(act, t.get().getId());
                else
                    ActionMod.hud.consoleOutput("act: tool modifier requires an active tool selected");
                break;
            case SELECTED:
                Optional<PickableUnit> p = Reflect.getSelectedUnit(ActionMod.hud.getSelectBar());
                if (p.isPresent())
                    ActionMod.hud.sendAction(act, p.get().getId());
                break;
            case AREA:
                sendAreaAction(act, null);
                break;
            case TOOLBELT:
                if (id >= 1 && id <= 10)
                    ActionMod.hud.setActiveTool(id - 1);
                else
                    ActionMod.hud.consoleOutput("act: Invalid toolbelt slot '" + id + "'");
                break;
            case TB:
                int slotT = targetE.getId();
                if (slotT >= 1 && slotT <= 10 && ActionMod.hud.getToolBelt().getItemInSlot(slotT - 1) != null)
                    ActionMod.hud.sendAction(act, ActionMod.hud.getToolBelt().getItemInSlot(slotT - 1).getId());
                else
                    ActionMod.hud.consoleOutput("act: Invalid toolbelt slot '" + slotT + "'");
                break;
            case EQ:
                byte slotE = (byte) targetE.getId();
                Optional<PaperDollSlot> obj = Reflect.getFrameFromSlotnumber(ActionMod.hud.getPaperDollInventory(), slotE);
                if (!obj.isPresent()) {
                    ActionMod.hud.consoleOutput("act: Invalid equipment slot " + slotE);
                } else if (obj.get().getEquippedItem() == null) {
                    ActionMod.hud.consoleOutput("act: No item in equipment slot " + slotE);
                } else {
                    ActionMod.hud.sendAction(act, obj.get().getEquippedItem().getId());
                }
                break;
            case NEARBY:
                float range = (float) targetE.getId();
                final float rangeSq = range * range;
                ServerConnectionListenerClass conn = ActionMod.hud.getWorld().getServerConnection().getServerConnectionListener();
                // Original logic also unwrapped the fetched value
                Collection<GroundItemCellRenderable> items = Reflect.getGroundItems(conn).get().values();
                Collection<CreatureCellRenderable> creatures = conn.getCreatures().values();
                Stream.concat(items.stream(), creatures.stream())
                        .filter(x -> x.getSquaredLengthFromPlayer() < rangeSq)
                        .mapToLong(CellRenderable::getId)
                        .forEach(tid -> ActionMod.hud.sendAction(act, tid));
                break;
            default:
                ActionMod.hud.consoleOutput("act: Invalid target keyword '" + targetStr + "'");
        }
    }
}
