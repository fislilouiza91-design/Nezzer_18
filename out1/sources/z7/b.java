package z7;

import android.taobao.windvane.webview.c;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final NativeSuggestCellTypeBean f17430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17431b;

    public b(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean, int i10) {
        this.f17430a = nativeSuggestCellTypeBean;
        this.f17431b = i10;
    }

    @Nullable
    public final NativeSuggestCellTypeBean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "913157722") ? (NativeSuggestCellTypeBean) iSurgeon.surgeon$dispatch("913157722", new Object[]{this}) : this.f17430a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2051516495") ? ((Integer) iSurgeon.surgeon$dispatch("-2051516495", new Object[]{this})).intValue() : this.f17431b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123477870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("123477870", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f17430a, bVar.f17430a) && this.f17431b == bVar.f17431b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111445723")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1111445723", new Object[]{this})).intValue();
        }
        NativeSuggestCellTypeBean nativeSuggestCellTypeBean = this.f17430a;
        return ((nativeSuggestCellTypeBean != null ? nativeSuggestCellTypeBean.hashCode() : 0) * 31) + this.f17431b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644522879")) {
            return (String) iSurgeon.surgeon$dispatch("644522879", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SuggestQueryClickEventV2(item=");
        sb2.append(this.f17430a);
        sb2.append(", position=");
        return c.a(sb2, this.f17431b, ')');
    }
}
