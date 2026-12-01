package com.taobao.android.abilitykit.ability.pop.render;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.AKAbilityError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAKPopRenderCallback {
    void onRenderFailed(@NonNull AKAbilityError aKAbilityError, @Nullable View view);

    void onRenderSuccess(@NonNull View view);
}
