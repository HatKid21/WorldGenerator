package org.example.CustomTorch;

import net.minestom.server.coordinate.Point;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.metadata.display.BlockDisplayMeta;
import net.minestom.server.instance.block.Block;
import net.minestom.server.instance.block.BlockHandler;
import net.minestom.server.utils.NamespaceID;
import org.jetbrains.annotations.NotNull;


public class TorchHandler implements BlockHandler {

    private Entity customTorch;
    private final Block block;

    public TorchHandler(Block block){
        this.block = block;
    }

    private Entity customTorch(){
        Entity entity = new Entity(EntityType.BLOCK_DISPLAY);
        BlockDisplayMeta meta = (BlockDisplayMeta) entity.getEntityMeta();
        assert block != null;
        if (block.compare(Block.TORCH)){
            meta.setBlockState(Block.GOLD_BLOCK);
        } else if (block.compare(Block.REDSTONE_TORCH)){
            meta.setBlockState(Block.REDSTONE_BLOCK);
        } else if (block.compare(Block.SOUL_TORCH)) {
            meta.setBlockState(Block.DIAMOND_BLOCK);
        }
        entity.setNoGravity(true);
        meta.setScale(new Vec(0.2,0.2,0.2));
        return entity;
    }

    @Override
    public void onPlace(@NotNull Placement placement) {
        Point pos = placement.getBlockPosition();
        pos = pos.withX(pos.x()+0.4).withY(pos.y()+0.45).withZ(pos.z()+0.4);
        this.customTorch = customTorch();
        customTorch.setInstance(placement.getInstance(), pos);
    }

    @Override
    public void onDestroy(@NotNull Destroy destroy) {
        customTorch.remove();
    }

    @Override
    public @NotNull NamespaceID getNamespaceId() {
        return NamespaceID.from("minecraft:torch");
    }
}
