package org.example;

import net.minestom.server.command.CommandSender;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.CommandContext;
import net.minestom.server.command.builder.arguments.ArgumentType;
import net.minestom.server.command.builder.arguments.number.ArgumentDouble;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.Player;
import net.minestom.server.entity.metadata.golem.ShulkerMeta;

public class Shulker extends Command {

    public Shulker(){
        super("shulker");

        setDefaultExecutor((sender,context) -> {
            Player player = (Player) sender;
            player.sendMessage("/shulker <x> <y> <z>");
        });

        ArgumentDouble xArg = ArgumentType.Double("x");
        ArgumentDouble yArg = ArgumentType.Double("y");
        ArgumentDouble zArg = ArgumentType.Double("z");

        addSyntax(this::execute, xArg, yArg, zArg);

    }

    private void execute(CommandSender sender, CommandContext context){
        Double x = context.get("x");
        Double y = context.get("y");
        Double z = context.get("z");
        Player player = (Player) sender;
        Entity entity = new Entity(EntityType.SHULKER);
        ShulkerMeta meta = (ShulkerMeta) entity.getEntityMeta();
//        meta.setInvisible(true);
        meta.setShieldHeight((byte) 200);
        entity.setNoGravity(true);
        entity.setInstance(player.getInstance(), new Pos(x,y,z));
    }

}
