package z50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final JSONObject f75155a;

    public c() {
        this(7, null);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153565239")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-153565239", new Object[]{this});
        }
        return null;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436797175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1436797175", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465172940")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1465172940", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof c) && i.a(this.f75155a, ((c) obj).f75155a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327030763")) {
            return ((Integer) iSurgeon.surgeon$dispatch("327030763", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.f75155a;
        return (jSONObject != null ? jSONObject.hashCode() : 0) * 961;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359011975")) {
            return (String) iSurgeon.surgeon$dispatch("-1359011975", new Object[]{this});
        }
        return "BottomBarOverrideItem(raw=" + this.f75155a + ", addToMyPicksInfo=null, addCartItem=null)";
    }

    public c(int i12, JSONObject jSONObject) {
        this.f75155a = (i12 & 1) != 0 ? null : jSONObject;
    }
}
