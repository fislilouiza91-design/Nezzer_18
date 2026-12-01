package com.taobao.android.abilitykit.ability.pop.animation;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAKPopAnimation {
    String animationKey();

    void dismiss(@NonNull View view, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback);

    long dismissDurationInMills();

    boolean isAnimating();

    void show(@NonNull View view, @Nullable View view2, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback);

    long showDurationInMills();
}
