package fz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53198b;

    public a(int i12, int i13) {
        this.f53197a = i12;
        this.f53198b = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-324798139") ? ((Integer) iSurgeon.surgeon$dispatch("-324798139", new Object[]{this})).intValue() : this.f53198b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979115518")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-979115518", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f53197a == aVar.f53197a && this.f53198b == aVar.f53198b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310189127") ? ((Integer) iSurgeon.surgeon$dispatch("-1310189127", new Object[]{this})).intValue() : (this.f53197a * 31) + this.f53198b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823866219")) {
            return (String) iSurgeon.surgeon$dispatch("823866219", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("BeanPosition(pageNo=");
        sb2.append(this.f53197a);
        sb2.append(", pagePos=");
        return android.taobao.windvane.webview.c.a(sb2, this.f53198b, ')');
    }
}
