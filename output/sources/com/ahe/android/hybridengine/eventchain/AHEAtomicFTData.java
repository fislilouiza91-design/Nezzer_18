package com.ahe.android.hybridengine.eventchain;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.dispute.api.pojo.AppealResult;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEAtomicFTData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f7168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7169e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FTAction {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    public AHEAtomicFTData(JSONObject jSONObject) {
        String str = "start";
        this.f7166b = jSONObject.getString("scene");
        String string = jSONObject.getString("action");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162271226")) {
            str = (String) iSurgeon.surgeon$dispatch("-1162271226", new Object[]{this, string});
        } else if (string == null) {
            str = "none";
        } else if (string.equals(AppealResult.STATUS_END)) {
            str = AppealResult.STATUS_END;
        } else if (!string.equals("start")) {
            str = "none";
        }
        this.f7165a = str;
        this.f7167c = jSONObject.getString(TLogEventConst.PARAM_UPLOAD_STAGE);
        this.f7169e = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(jSONObject.getString("forceParamsLog"));
        this.f7168d = jSONObject;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1245725592") ? (String) iSurgeon.surgeon$dispatch("1245725592", new Object[]{this}) : this.f7165a;
    }

    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020745881") ? (JSONObject) iSurgeon.surgeon$dispatch("2020745881", new Object[]{this}) : this.f7168d;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139481824") ? (String) iSurgeon.surgeon$dispatch("139481824", new Object[]{this}) : this.f7166b;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-302231470") ? (String) iSurgeon.surgeon$dispatch("-302231470", new Object[]{this}) : this.f7167c;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1952419523") ? ((Boolean) iSurgeon.surgeon$dispatch("-1952419523", new Object[]{this})).booleanValue() : this.f7169e;
    }
}
