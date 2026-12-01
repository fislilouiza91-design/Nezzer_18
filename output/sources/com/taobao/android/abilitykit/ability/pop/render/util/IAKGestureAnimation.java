package com.taobao.android.abilitykit.ability.pop.render.util;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAKGestureAnimation {
    void cancelAnimator();

    void close(@NonNull View view, float f12, @NonNull Runnable runnable);

    void collapse(@NonNull View view, float f12, @NonNull Runnable runnable);

    void expand(@NonNull View view, float f12, @NonNull Runnable runnable);

    boolean isAnimating();

    void updateLimitSize(int i12, int i13);
}
