package com.taobao.android.abilitykit.ability;

import android.app.Activity;
import android.content.Context;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.ability.view.AlertDialog;
import com.taobao.android.abilitykit.ability.view.IAlertResultListener;
import com.taobao.android.abilitykit.utils.AKExceptionUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKAlertAbility extends AKBaseAbility {
    public static final String ALERT_KEY = "16887455482557";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, final AKIAbilityCallback aKIAbilityCallback) {
        Context context = aKAbilityRuntimeContext.getContext();
        String string = aKBaseAbilityData.getString("title");
        String string2 = aKBaseAbilityData.getString("msg");
        String string3 = aKBaseAbilityData.getString("cancelText");
        String string4 = aKBaseAbilityData.getString("confirmText");
        if (!(context instanceof Activity)) {
            return createErrorResult(10011, "context不是activity", true);
        }
        try {
            new AlertDialog((Activity) context, new IAlertResultListener() { // from class: com.taobao.android.abilitykit.ability.AKAlertAbility.1
                @Override // com.taobao.android.abilitykit.ability.view.IAlertResultListener
                public void onResult(boolean z) {
                    if (z) {
                        aKIAbilityCallback.callback(ModalAbility.API_CONFIRM, new AKAbilityFinishedResult());
                    } else {
                        aKIAbilityCallback.callback(FalcoSpanStatus.CANCEL, new AKAbilityFinishedResult());
                    }
                }
            }, string, string2, string3, string4).show();
            return new AKAbilityFinishedResult();
        } catch (Throwable th) {
            return createErrorResult(10011, AKExceptionUtil.getStackTrace(th), true);
        }
    }
}
