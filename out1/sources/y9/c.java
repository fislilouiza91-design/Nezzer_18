package y9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ba.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f17279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.c f17280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f17281c;

    public c(b bVar, boolean z10, b.c cVar) {
        this.f17281c = bVar;
        this.f17279a = z10;
        this.f17280b = cVar;
    }

    @Override // ba.e
    public final void a(@NonNull JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909514127")) {
            iSurgeon.surgeon$dispatch("-1909514127", new Object[]{this, jSONObject, str});
            return;
        }
        b bVar = this.f17281c;
        if (jSONObject != null) {
            jSONObject.put("isNew", (Object) Boolean.valueOf(this.f17279a));
            jSONObject.put("isCache", (Object) Boolean.valueOf(bVar.n(this.f17280b)));
        }
        bVar.L(jSONObject, str);
    }

    @Override // ba.e
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678215300")) {
            iSurgeon.surgeon$dispatch("-1678215300", new Object[]{this});
            return;
        }
        b bVar = this.f17281c;
        bVar.f17252c = false;
        bVar.f17258i = false;
        u9.b bVar2 = bVar.f17254e;
        if (bVar2 != null) {
            bVar2.onFinish();
        }
    }
}
