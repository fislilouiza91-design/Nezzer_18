package p4;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public String f15243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public JSONObject f15244e;

    public b(long j10) {
        super(j10);
        this.f15243d = CodeInputView.EMPTY_TEXT;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1105576293") ? (String) iSurgeon.surgeon$dispatch("-1105576293", new Object[]{this}) : this.f15243d;
    }

    @NotNull
    public JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41067773")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("41067773", new Object[]{this});
        }
        JSONObject jSONObject = this.f15244e;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368686651")) {
            iSurgeon.surgeon$dispatch("368686651", new Object[]{this, str});
        } else {
            this.f15243d = str;
        }
    }

    public final void i(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18004441")) {
            iSurgeon.surgeon$dispatch("-18004441", new Object[]{this, jSONObject});
        } else {
            this.f15244e = jSONObject;
        }
    }
}
