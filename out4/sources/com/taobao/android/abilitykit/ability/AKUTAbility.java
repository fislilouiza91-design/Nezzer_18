package com.taobao.android.abilitykit.ability;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityGlobalCenter;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKUTAbility extends AKBaseAbility {
    public static final String UT_KEY = "811415";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        return AKAbilityGlobalCenter.getAbilityUTTracker().tracker(aKAbilityRuntimeContext, aKBaseAbilityData.getString("utAction"), aKBaseAbilityData.getString(DictionaryKeys.V2_PAGENAME), aKBaseAbilityData.getJSONObject("data"));
    }
}
