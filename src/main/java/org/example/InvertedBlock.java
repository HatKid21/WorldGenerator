package org.example;

import net.kyori.adventure.text.Component;
import net.minestom.server.command.CommandSender;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.CommandContext;
import net.minestom.server.command.builder.arguments.ArgumentType;
import net.minestom.server.command.builder.arguments.minecraft.ArgumentBlockState;
import net.minestom.server.command.builder.arguments.number.ArgumentDouble;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.Player;
import net.minestom.server.entity.metadata.display.BlockDisplayMeta;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.block.Block;

public class InvertedBlock extends Command {

    public InvertedBlock(){
        super("invert");

        setDefaultExecutor((sender,context) -> sender.sendMessage("/invert <x> <y> <z> + <block>"));

        ArgumentDouble xArg = ArgumentType.Double("x");
        ArgumentDouble yArg = ArgumentType.Double("y");
        ArgumentDouble zArg = ArgumentType.Double("z");
        ArgumentBlockState blockArg = ArgumentType.BlockState("block");

        addSyntax(this::execute, xArg,yArg,zArg,blockArg);

    }

    private void execute(CommandSender sender, CommandContext context){
        Double x = context.get("x");
        Double y = context.get("y");
        Double z = context.get("z");
        Block block = context.get("block");
        Player player = (Player) sender;
        Instance instance = player.getInstance();
        Entity entity = new Entity(EntityType.BLOCK_DISPLAY);
        BlockDisplayMeta meta = (BlockDisplayMeta) entity.getEntityMeta();
        meta.setBlockState(block);
        entity.setNoGravity(true);
        meta.setWidth(0.5f);
        meta.setScale(new Vec(-0.5,-0.5,-0.5));
        entity.setInstance(instance, new Pos(x,y,z));
        player.sendMessage(Component.text(x + " " + y + " " + z + " " + block));
    }

}
