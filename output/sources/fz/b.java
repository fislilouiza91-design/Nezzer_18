package fz;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f53199a;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033664966")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1033664966", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038333621")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2038333621", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456088899")) {
            return (String) iSurgeon.surgeon$dispatch("456088899", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031406613")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2031406613", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-520138551") ? (String) iSurgeon.surgeon$dispatch("-520138551", new Object[]{this}) : this.f53199a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771447438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-771447438", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        bVar.getClass();
        return i.a(this.f53199a, bVar.f53199a);
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173246261")) {
            iSurgeon.surgeon$dispatch("1173246261", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.f53199a = str;
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436400937")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1436400937", new Object[]{this})).intValue();
        }
        throw null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1328357893") ? (String) iSurgeon.surgeon$dispatch("-1328357893", new Object[]{this}) : z0.b(new StringBuilder("DaiCacheItem(productId=null, pageNo=0, pagePos=0, rawData=null, uniqueId="), this.f53199a, ')');
    }
}
