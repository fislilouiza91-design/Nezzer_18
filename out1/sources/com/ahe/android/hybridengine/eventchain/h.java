package com.ahe.android.hybridengine.eventchain;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5110a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f5111b = null;

    public static h a(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119269830")) {
            return (h) iSurgeon.surgeon$dispatch("1119269830", new Object[]{Integer.valueOf(i10), str});
        }
        h hVar = new h();
        hVar.f5110a = 1;
        return hVar;
    }

    public static h b(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559885913")) {
            return (h) iSurgeon.surgeon$dispatch("1559885913", new Object[]{eVar});
        }
        h hVar = new h();
        hVar.f5110a = 1;
        return hVar;
    }

    public static h c(AKAbilityExecuteResult aKAbilityExecuteResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910213522")) {
            return (h) iSurgeon.surgeon$dispatch("-1910213522", new Object[]{aKAbilityExecuteResult});
        }
        if (aKAbilityExecuteResult == null) {
            return b(e.f5095b);
        }
        if (!aKAbilityExecuteResult.hasError()) {
            JSONObject jSONObject = (JSONObject) ((AKAbilityFinishedResult) aKAbilityExecuteResult).getResult();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1084204716")) {
                return (h) iSurgeon2.surgeon$dispatch("1084204716", new Object[]{jSONObject});
            }
            h hVar = new h();
            hVar.f5110a = 0;
            hVar.f5111b = jSONObject;
            return hVar;
        }
        AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) aKAbilityExecuteResult;
        if (!aKAbilityExecuteResult.isInterrupt()) {
            return a(((AKAbilityError) aKAbilityErrorResult.getResult()).getErrorId(), ((AKAbilityError) aKAbilityErrorResult.getResult()).getErrorMsg());
        }
        int errorId = ((AKAbilityError) aKAbilityErrorResult.getResult()).getErrorId();
        String errorMsg = ((AKAbilityError) aKAbilityErrorResult.getResult()).getErrorMsg();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1404754655")) {
            return (h) iSurgeon3.surgeon$dispatch("-1404754655", new Object[]{Integer.valueOf(errorId), errorMsg});
        }
        h hVar2 = new h();
        hVar2.f5110a = 2;
        return hVar2;
    }

    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1038038056") ? (JSONObject) iSurgeon.surgeon$dispatch("-1038038056", new Object[]{this}) : this.f5111b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "196631277") ? ((Integer) iSurgeon.surgeon$dispatch("196631277", new Object[]{this})).intValue() : this.f5110a;
    }
}
