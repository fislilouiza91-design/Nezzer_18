package fz;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f53200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f53201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53202c;

    public c(@NotNull String walleData, @NotNull String productId, int i12) {
        i.f(walleData, "walleData");
        i.f(productId, "productId");
        this.f53200a = walleData;
        this.f53201b = productId;
        this.f53202c = i12;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895378677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1895378677", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f53200a, cVar.f53200a) && i.a(this.f53201b, cVar.f53201b) && this.f53202c == cVar.f53202c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1097051308") ? ((Integer) iSurgeon.surgeon$dispatch("1097051308", new Object[]{this})).intValue() : d1.a(this.f53200a.hashCode() * 31, 31, this.f53201b) + this.f53202c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261126952")) {
            return (String) iSurgeon.surgeon$dispatch("-261126952", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DaiClickData(walleData=");
        sb2.append(this.f53200a);
        sb2.append(", productId=");
        sb2.append(this.f53201b);
        sb2.append(", position=");
        return android.taobao.windvane.webview.c.a(sb2, this.f53202c, ')');
    }
}
