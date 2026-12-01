package com.taobao.android.abilitykit.utils;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityEngineConfig;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0005H\u0003R \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/taobao/android/abilitykit/utils/AbilityUtils;", "", "()V", "engineSoft", "Ljava/lang/ref/SoftReference;", "Lcom/taobao/android/abilitykit/AKAbilityEngine;", "engineSoft$annotations", "exeAbility", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "type", "", "params", "Lcom/alibaba/fastjson/JSONObject;", "akCtx", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "akCallback", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "isMain", "", "getDefaultEngine", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class AbilityUtils {
    public static final AbilityUtils INSTANCE = new AbilityUtils();
    private static SoftReference<AKAbilityEngine> engineSoft;

    private AbilityUtils() {
    }

    @JvmStatic
    private static /* synthetic */ void engineSoft$annotations() {
    }

    @JvmStatic
    @Nullable
    public static final AKAbilityExecuteResult<?> exeAbility(@NotNull String type, @NotNull JSONObject params, @Nullable AKAbilityRuntimeContext akCtx, @Nullable AKIAbilityCallback akCallback, boolean isMain) {
        AKAbilityEngine defaultEngine;
        i.g(type, "type");
        i.g(params, "params");
        if (akCtx == null || (defaultEngine = akCtx.getAbilityEngine()) == null) {
            defaultEngine = getDefaultEngine();
        }
        return defaultEngine.executeAbility(new JSONObject(i0.k(new Pair[]{new Pair("type", type), new Pair("params", params), new Pair(AKConst.KEY_IS_MAIN, Boolean.valueOf(isMain))})), akCtx, akCallback);
    }

    @JvmStatic
    @Nullable
    public static /* bridge */ /* synthetic */ AKAbilityExecuteResult exeAbility$default(String str, JSONObject jSONObject, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            aKAbilityRuntimeContext = null;
        }
        if ((i & 8) != 0) {
            aKIAbilityCallback = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        return exeAbility(str, jSONObject, aKAbilityRuntimeContext, aKIAbilityCallback, z);
    }

    @JvmStatic
    private static final AKAbilityEngine getDefaultEngine() {
        AKAbilityEngine aKAbilityEngine;
        SoftReference<AKAbilityEngine> softReference = engineSoft;
        if (softReference != null && (aKAbilityEngine = softReference.get()) != null) {
            return aKAbilityEngine;
        }
        AKAbilityEngine aKAbilityEngine2 = new AKAbilityEngine(new b("AbilityKit", "AbilityKit"), (AKAbilityEngineConfig) null);
        engineSoft = new SoftReference<>(aKAbilityEngine2);
        return aKAbilityEngine2;
    }
}
