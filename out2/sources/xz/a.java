package xz;

import aa0.z0;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AHERootView a;

    @NotNull
    public final String b;

    public a(@NotNull AHERootView aHERootView, @NotNull String str) {
        i.f(aHERootView, "rootView");
        this.a = aHERootView;
        this.b = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "193844444") ? (String) iSurgeon.surgeon$dispatch("193844444", new Object[]{this}) : this.b;
    }

    @NotNull
    public final AHERootView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1281930005") ? (AHERootView) iSurgeon.surgeon$dispatch("-1281930005", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935454041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1935454041", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-585403810") ? ((Integer) iSurgeon.surgeon$dispatch("-585403810", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242143078")) {
            return (String) iSurgeon.surgeon$dispatch("1242143078", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BannerPreloadResult(rootView=");
        sb.append(this.a);
        sb.append(", data=");
        return z0.b(sb, this.b, ')');
    }
}
