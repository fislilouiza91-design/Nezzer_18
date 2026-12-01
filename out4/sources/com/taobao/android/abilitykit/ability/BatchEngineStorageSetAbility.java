package com.taobao.android.abilitykit.ability;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.utils.KeyPathUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J$\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\f"}, d2 = {"Lcom/taobao/android/abilitykit/ability/BatchEngineStorageSetAbility;", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "()V", "onExecuteWithData", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "abilityData", "Lcom/taobao/android/abilitykit/AKBaseAbilityData;", "abilityRuntimeContext", "akiAbilityCallback", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class BatchEngineStorageSetAbility extends AKBaseAbility<AKAbilityRuntimeContext> {

    @NotNull
    public static final String BATCHENGINESTORAGESET = "4265000693395010670";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@NotNull AKBaseAbilityData abilityData, @NotNull AKAbilityRuntimeContext abilityRuntimeContext, @NotNull AKIAbilityCallback akiAbilityCallback) {
        Set<Map.Entry> setEntrySet;
        i.g(abilityData, "abilityData");
        i.g(abilityRuntimeContext, "abilityRuntimeContext");
        i.g(akiAbilityCallback, "akiAbilityCallback");
        AKAbilityEngine abilityEngine = abilityRuntimeContext.getAbilityEngine();
        i.b(abilityEngine, "abilityRuntimeContext.abilityEngine");
        JSONObject jSONObject = abilityData.getParams().getJSONObject("pairs");
        if (jSONObject != null && (setEntrySet = jSONObject.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                i.b(key, "it.key");
                KeyPathUtils.setValue((String) key, abilityEngine.getEngineStorage(), entry.getValue());
            }
        }
        return new AKAbilityFinishedResult();
    }
}
