package com.taobao.android.abilitykit.ability.pop.render;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAKPopContainer<PARAMS extends AKPopParams, ABILITY_CONTEXT extends AKAbilityRuntimeContext> {

    public interface Callback {
        void onDismissAnimationEnd();
    }

    void changeSize(float f, float f2);

    void doDismissAnimation();

    @NonNull
    ViewGroup onCreateView(@NonNull ABILITY_CONTEXT ability_context, @NonNull PARAMS params, @Nullable View view, Callback callback, IAKPopRender<PARAMS, ABILITY_CONTEXT> iAKPopRender);

    void show();
}
