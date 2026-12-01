package xe;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import te.e;
import we.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements e<te.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16893a;

    public a(Context context) {
        this.f16893a = context;
    }

    @Override // te.e
    public final cf.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2060225023") ? (cf.a) iSurgeon.surgeon$dispatch("2060225023", new Object[]{this, null}) : new b(this.f16893a);
    }
}
