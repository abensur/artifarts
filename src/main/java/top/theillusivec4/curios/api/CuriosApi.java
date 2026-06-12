package top.theillusivec4.curios.api;

import net.minecraft.world.entity.LivingEntity;
import top.theillusivec4.curios.api.type.ISlotType;
import java.util.Optional;

/**
 * Stub for Curios API - actual implementation from Curios mod.
 * This stub allows compilation in offline environments.
 */
public class CuriosApi {

    /**
     * Registers a slot type with Curios API.
     * @param slotId the ID of the slot
     * @param slotType the slot type implementation
     */
    public static void registerSlotType(String slotId, ISlotType slotType) {
        // Stub implementation - actual registration happens in the Curios mod
    }

    /**
     * Gets the Curios helper instance.
     */
    public static ICuriosHelper getCuriosHelper() {
        return new CuriosHelperStub();
    }

    /**
     * Stub interface for Curios helper.
     */
    public interface ICuriosHelper {
        Optional<ICuriosHandler> getCuriosHandler(LivingEntity entity);
    }

    /**
     * Stub class for Curios helper.
     */
    public static class CuriosHelperStub implements ICuriosHelper {
        @Override
        public Optional<ICuriosHandler> getCuriosHandler(LivingEntity entity) {
            return Optional.empty();
        }
    }

    /**
     * Stub interface for Curios handler.
     */
    public interface ICuriosHandler {
    }
}
