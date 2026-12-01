package com.taobao.android.abilitykit;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.ability.MegaUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.v3.FalcoAbilitySpan;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.abilitykit.utils.JsonUtil;
import java.util.concurrent.ExecutorService;
import kotlin.e;
import kotlin.jvm.internal.i;
import kotlin.reflect.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class AKBaseAbility<T extends AKAbilityRuntimeContext> {
    public static final String CALLBACK_FAILURE = "failure";
    public static final String CALLBACK_SUCCESS = "success";
    private FalcoAbilitySpan abilitySpan;

    public AKAbilityErrorResult createErrorResult(int i, String str, boolean z) {
        return new AKAbilityErrorResult(new AKAbilityError(i, str), z);
    }

    public AKAbilityExecuteResult executeWithData(JSONObject jSONObject, T t, AKIAbilityCallback aKIAbilityCallback) {
        if (jSONObject != null) {
            return executeWithData(new AKBaseAbilityData(jSONObject), t, aKIAbilityCallback);
        }
        AKAbilityErrorResult aKAbilityErrorResult = new AKAbilityErrorResult(new AKAbilityError(AKAbilityErrorCode.ABILITY_ERROR_INPUT_ERROR, "NULL"), true);
        AppMonitorUtils.alarmFail(t, null, aKAbilityErrorResult);
        return aKAbilityErrorResult;
    }

    public FalcoAbilitySpan getAbilitySpan() {
        return this.abilitySpan;
    }

    public abstract AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, T t, AKIAbilityCallback aKIAbilityCallback);

    public void setAbilitySpan(FalcoAbilitySpan falcoAbilitySpan) {
        this.abilitySpan = falcoAbilitySpan;
    }

    public boolean shouldFinishAbilitySpan() {
        return true;
    }

    public AKAbilityExecuteResult executeWithData(final AKBaseAbilityData aKBaseAbilityData, final T t, final AKIAbilityCallback aKIAbilityCallback) {
        final AKIAbilityCallback aKIAbilityCallback2 = new AKIAbilityCallback() { // from class: com.taobao.android.abilitykit.AKBaseAbility.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
                AKIAbilityCallback aKIAbilityCallback3 = aKIAbilityCallback;
                if (aKIAbilityCallback3 != null) {
                    aKIAbilityCallback3.callback(str, aKAbilityExecuteResult);
                }
                if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
                    AppMonitorUtils.alarmFail(t, aKBaseAbilityData, (AKAbilityErrorResult) aKAbilityExecuteResult);
                }
            }
        };
        if (JsonUtil.getBoolean(aKBaseAbilityData != null ? aKBaseAbilityData.getInputJson() : null, AKConst.KEY_IS_MAIN, true)) {
            AKAbilityExecuteResult aKAbilityExecuteResultOnExecuteWithData = onExecuteWithData(aKBaseAbilityData, t, aKIAbilityCallback2);
            if (aKAbilityExecuteResultOnExecuteWithData instanceof AKAbilityErrorResult) {
                AppMonitorUtils.alarmFail(t, aKBaseAbilityData, (AKAbilityErrorResult) aKAbilityExecuteResultOnExecuteWithData);
            }
            return aKAbilityExecuteResultOnExecuteWithData;
        }
        Runnable runnable = new Runnable() { // from class: com.taobao.android.abilitykit.AKBaseAbility.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                final AKAbilityExecuteResult aKAbilityExecuteResultOnExecuteWithData2 = AKBaseAbility.this.onExecuteWithData(aKBaseAbilityData, t, aKIAbilityCallback2);
                if (aKAbilityExecuteResultOnExecuteWithData2 == null || (aKAbilityExecuteResultOnExecuteWithData2 instanceof AKAbilityExecutingResult)) {
                    return;
                }
                Runnable runnable2 = new Runnable() { // from class: com.taobao.android.abilitykit.AKBaseAbility.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        aKIAbilityCallback2.callback("_onResult", aKAbilityExecuteResultOnExecuteWithData2);
                    }
                };
                l[] lVarArr = MegaUtils.a;
                Thread threadCurrentThread = Thread.currentThread();
                Looper mainLooper = Looper.getMainLooper();
                i.b(mainLooper, "Looper.getMainLooper()");
                if (threadCurrentThread == mainLooper.getThread()) {
                    runnable2.run();
                    return;
                }
                MegaUtils.d.getClass();
                e eVar = MegaUtils.c;
                l lVar = MegaUtils.a[1];
                ((Handler) eVar.getValue()).postDelayed(runnable2, 0L);
            }
        };
        l[] lVarArr = MegaUtils.a;
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        i.b(mainLooper, "Looper.getMainLooper()");
        if (threadCurrentThread != mainLooper.getThread()) {
            runnable.run();
        }
        MegaUtils.d.getClass();
        e eVar = MegaUtils.b;
        l lVar = MegaUtils.a[0];
        ((ExecutorService) eVar.getValue()).submit(runnable);
        return new AKAbilityExecutingResult();
    }
}
