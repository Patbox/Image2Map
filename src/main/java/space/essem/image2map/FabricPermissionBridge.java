package space.essem.image2map;

import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

public class FabricPermissionBridge {
    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level, BooleanSupplier supplier) {
        return PermissionPredicates.custom(x -> x.checkPermission(permission, level) && supplier.getAsBoolean(), false);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }
}