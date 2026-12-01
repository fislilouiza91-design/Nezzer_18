package fw;

import aa0.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements com.aliexpress.android.aehome.modules.base.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONArray a;

    @Nullable
    public final String b;
    public boolean c;

    public a(@NotNull JSONArray jSONArray, @Nullable String str) {
        i.f(jSONArray, "floorsJson");
        this.a = jSONArray;
        this.b = str;
    }

    @NotNull
    public final JSONArray a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-81057246") ? (JSONArray) iSurgeon.surgeon$dispatch("-81057246", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811618963") ? (String) iSurgeon.surgeon$dispatch("-1811618963", new Object[]{this}) : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671390089") ? ((Boolean) iSurgeon.surgeon$dispatch("-671390089", new Object[]{this})).booleanValue() : this.c;
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759621473")) {
            iSurgeon.surgeon$dispatch("1759621473", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020503670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2020503670", new Object[]{this, obj})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "-491661503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-491661503", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394395421")) {
            return (String) iSurgeon.surgeon$dispatch("-1394395421", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RecommendData(floorsJson=");
        sb.append(this.a);
        sb.append(", snapshotDataTag=");
        return z0.b(sb, this.b, ')');
    }
}
