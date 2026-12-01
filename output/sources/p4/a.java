package p4;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65482f;

    @Override // p4.b
    @NonNull
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48954065")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-48954065", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", (Object) String.valueOf(this.f65482f));
        return jSONObject;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797449340")) {
            ((Boolean) iSurgeon.surgeon$dispatch("797449340", new Object[]{this})).getClass();
        }
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841506212")) {
            iSurgeon.surgeon$dispatch("841506212", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f65482f = z12;
        }
    }
}
