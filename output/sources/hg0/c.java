package hg0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f54985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f54986b;

    public c(JSONObject jSONObject, WeakReference weakReference) {
        this.f54985a = jSONObject;
        this.f54986b = weakReference;
    }

    @Override // hg0.b
    public final void onSuccess(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287820128")) {
            iSurgeon.surgeon$dispatch("287820128", new Object[]{this, jSONObject});
            return;
        }
        b bVar = (b) this.f54986b.get();
        if (bVar != null) {
            bVar.onSuccess(this.f54985a);
        }
    }
}
