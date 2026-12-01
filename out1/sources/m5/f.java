package m5;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements j4.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4.a f14673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f14675c;

    public f(g gVar, j4.a aVar, String str) {
        this.f14675c = gVar;
        this.f14673a = aVar;
        this.f14674b = str;
    }

    @Override // j4.a
    public final void a(@NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345674468")) {
            iSurgeon.surgeon$dispatch("345674468", new Object[]{this, arrayList, arrayList2});
            return;
        }
        j4.a aVar = this.f14673a;
        if (aVar != null) {
            aVar.a(arrayList, arrayList2);
        }
        this.f14675c.f14677b.remove(this.f14674b);
    }
}
