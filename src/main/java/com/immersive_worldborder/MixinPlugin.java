package com.immersive_worldborder;

import net.minecraftforge.fml.loading.LoadingModList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.meta.MixinMerged;
import org.spongepowered.asm.util.Annotations;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** The plugin of immersive_worldborder.mixins.json. */
public class MixinPlugin implements IMixinConfigPlugin {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final String NATURE = ".mixin.nature.";

    /** The mixins for Immersive Nature are applied only when it is installed. */
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return !mixinClassName.contains(NATURE) || LoadingModList.get().getModFileById("immersive_nature") != null;
    }

    /**
     * Another version of Immersive Nature may not have a method any more that is hooked into: the game starts all the
     * same (require = 0), and the log says what goes on beyond the border then.
     */
    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        if (!mixinClassName.contains(NATURE)) return;
        Set<String> called = new HashSet<>();
        for (MethodNode method : targetClass.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof MethodInsnNode call && call.owner.equals(targetClass.name)) called.add(call.name + call.desc);
            }
        }
        for (MethodNode method : targetClass.methods) {
            if ((method.access & Opcodes.ACC_SYNTHETIC) != 0) continue; // a lambda is called in another way
            AnnotationNode merged = Annotations.getVisible(method, MixinMerged.class);
            if (merged != null && mixinClassName.equals(Annotations.getValue(merged, "mixin")) && !called.contains(method.name + method.desc)) {
                LOGGER.warn("Immersive Worldborder does not know this version of Immersive Nature: {} is not used in {}, so this goes on beyond the border",
                        method.name, targetClassName);
            }
        }
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
