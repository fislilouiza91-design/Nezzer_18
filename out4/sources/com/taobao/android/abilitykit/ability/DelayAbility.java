package com.taobao.android.abilitykit.ability;

import android.content.Context;
import android.os.Handler;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\f"}, d2 = {"Lcom/taobao/android/abilitykit/ability/DelayAbility;", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "()V", "onExecuteWithData", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "akBaseAbilityData", "Lcom/taobao/android/abilitykit/AKBaseAbilityData;", "akAbilityRuntimeContext", "akiAbilityCallback", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class DelayAbility extends AKBaseAbility<AKAbilityRuntimeContext> {

    @NotNull
    public static final String DELAY = "17315434034580";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @Nullable
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData akBaseAbilityData, @NotNull final AKAbilityRuntimeContext akAbilityRuntimeContext, @Nullable final AKIAbilityCallback akiAbilityCallback) {
        i.g(akAbilityRuntimeContext, "akAbilityRuntimeContext");
        if (akBaseAbilityData != null) {
            Context context = akAbilityRuntimeContext.getContext();
            if (context == null) {
                return new AKAbilityErrorResult(new AKAbilityError(Integer.parseInt(DELAY), "context is null"), false);
            }
            long j = 0;
            try {
                String string = akBaseAbilityData.getString("duration");
                if (string != null) {
                    j = Long.parseLong(string);
                }
            } catch (NumberFormatException unused) {
            }
            new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.android.abilitykit.ability.DelayAbility$onExecuteWithData$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    AKIAbilityCallback aKIAbilityCallback = akiAbilityCallback;
                    if (aKIAbilityCallback != null) {
                        aKIAbilityCallback.callback("onComplete", new AKAbilityFinishedResult());
                    }
                }
            }, j);
        }
        return new AKAbilityFinishedResult();
    }
}
