package vbonedra.nine_challenges.mixin.main.challenges.hostile_champions.projecting;

import net.minecraft.EntityLiving;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.nine_challenges.challenge.Challenge;
import vbonedra.nine_challenges.util.hostile_champion.HostileChampion;
import vbonedra.nine_challenges.util.hostile_champion.IHostileChampionType;

import static vbonedra.nine_challenges.challenge.Challenges.isChallengeEnabled;

@Mixin(EntityLiving.class)
public abstract class EntityLivingMixin {

    @Inject(method = "getReach()F", at = @At("RETURN"), cancellable = true)
    private void getReach_Projecting(CallbackInfoReturnable<Float> cir) {
        if (!isChallengeEnabled(Challenge.HOSTILE_CHAMPIONS)) return;

        if (((IHostileChampionType) this).NC$getHostileChampionType() == HostileChampion.Projecting) {
            cir.setReturnValue(cir.getReturnValueF() * HostileChampion.championProjectingReachMultiplier);
        }
    }

}