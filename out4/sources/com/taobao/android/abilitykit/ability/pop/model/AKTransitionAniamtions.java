package com.taobao.android.abilitykit.ability.pop.model;

import androidx.annotation.NonNull;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopBottomInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopFadeInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopLeftInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopRightInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopTopInOutAnimation;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKTransitionAniamtions {

    @NonNull
    private static final Map<String, IAKPopAnimation> mPopAnimations;

    static {
        HashMap map = new HashMap();
        mPopAnimations = map;
        AKPopBottomInOutAnimation aKPopBottomInOutAnimation = new AKPopBottomInOutAnimation();
        map.put(aKPopBottomInOutAnimation.animationKey(), aKPopBottomInOutAnimation);
        AKPopFadeInOutAnimation aKPopFadeInOutAnimation = new AKPopFadeInOutAnimation();
        map.put(aKPopFadeInOutAnimation.animationKey(), aKPopFadeInOutAnimation);
        AKPopTopInOutAnimation aKPopTopInOutAnimation = new AKPopTopInOutAnimation();
        map.put(aKPopTopInOutAnimation.animationKey(), aKPopTopInOutAnimation);
        AKPopLeftInOutAnimation aKPopLeftInOutAnimation = new AKPopLeftInOutAnimation();
        map.put(aKPopLeftInOutAnimation.animationKey(), aKPopLeftInOutAnimation);
        AKPopRightInOutAnimation aKPopRightInOutAnimation = new AKPopRightInOutAnimation();
        map.put(aKPopRightInOutAnimation.animationKey(), aKPopRightInOutAnimation);
    }

    public static IAKPopAnimation getAnimation(String str) {
        if (str == null) {
            return null;
        }
        return mPopAnimations.get(str);
    }
}
