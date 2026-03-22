package net.luipy.endalite.world;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Same JSON shape as {@code minecraft:scattered_ore} / {@link OreFeatureConfig}, but each ore block is
 * only placed if it replaces a valid target and touches air (including void air), so veins stick to
 * exposed undersides instead of buried pockets.
 */
public final class ExposedEndStoneOreFeature extends Feature<OreFeatureConfig> {

	public ExposedEndStoneOreFeature() {
		super(OreFeatureConfig.CODEC);
	}

	@Override
	public boolean generate(FeatureContext<OreFeatureConfig> context) {
		StructureWorldAccess world = context.getWorld();
		Random random = context.getRandom();
		BlockPos origin = context.getOrigin();
		OreFeatureConfig config = context.getConfig();

		BlockPos.Mutable mutable = new BlockPos.Mutable();
		int placed = 0;
		int size = Math.max(1, config.size);

		while (placed < size) {
			if (placed == 0) {
				mutable.set(
						origin.getX() + random.nextInt(4) - random.nextInt(4),
						origin.getY(),
						origin.getZ() + random.nextInt(4) - random.nextInt(4));
			} else {
				BlockPos offset = mutable.offset(Direction.random(random));
				mutable.set(offset);
			}

			BlockState state = world.getBlockState(mutable);
			OreFeatureConfig.Target target = null;
			for (OreFeatureConfig.Target t : config.targets) {
				if (t.target.test(state, random)) {
					target = t;
					break;
				}
			}
			if (target == null) {
				continue;
			}

			if (!touchesAir(world, mutable)) {
				continue;
			}

			if (config.discardOnAirChance > 0.0F && random.nextFloat() < config.discardOnAirChance) {
				continue;
			}

			world.setBlockState(mutable, target.state, 2);
			placed++;
		}

		return placed > 0;
	}

	private static boolean touchesAir(StructureWorldAccess world, BlockPos pos) {
		for (Direction dir : Direction.values()) {
			BlockState neighbor = world.getBlockState(pos.offset(dir));
			if (neighbor.isAir() || neighbor.isOf(Blocks.CAVE_AIR) || neighbor.isOf(Blocks.VOID_AIR)) {
				return true;
			}
		}
		return false;
	}
}
