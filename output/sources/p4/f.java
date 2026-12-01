package p4;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f65489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f65490f;

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746309851") ? (String) iSurgeon.surgeon$dispatch("-1746309851", new Object[]{this}) : this.f65490f;
    }

    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-587094730") ? (JSONObject) iSurgeon.surgeon$dispatch("-587094730", new Object[]{this}) : this.f65489e;
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2146135870") ? (String) iSurgeon.surgeon$dispatch("2146135870", new Object[]{this}) : this.f65488d;
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303877465")) {
            iSurgeon.surgeon$dispatch("303877465", new Object[]{this, str});
        } else {
            this.f65490f = str;
        }
    }

    public final void j(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1641259430")) {
            iSurgeon.surgeon$dispatch("1641259430", new Object[]{this, jSONObject});
        } else {
            this.f65489e = jSONObject;
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739943474")) {
            iSurgeon.surgeon$dispatch("-1739943474", new Object[]{this, str});
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812945760")) {
            iSurgeon.surgeon$dispatch("1812945760", new Object[]{this, str});
        } else {
            this.f65488d = str;
        }
    }
}
