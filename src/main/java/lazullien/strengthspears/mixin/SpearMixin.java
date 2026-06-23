package lazullien.strengthspears.mixin;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.KineticWeapon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.core.Holder;

@Mixin(value = KineticWeapon.class, remap = false)
public class SpearMixin {
	@Redirect(at = @At(value = "INVOKE", target = "net/minecraft/world/entity/LivingEntity.getAttributeBaseValue(Lnet/minecraft/core/Holder;)D"), method = "damageEntities")
	private double damageEntitiesAttributeValueRedirect(LivingEntity livingEntity, Holder ATTACK_DAMAGE) {
		return livingEntity.getAttributeValue(Attributes.ATTACK_DAMAGE);
	}
}