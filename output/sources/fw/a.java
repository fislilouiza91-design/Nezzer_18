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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONArray f53109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f53110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53111c;

    public a(@NotNull JSONArray floorsJson, @Nullable String str) {
        i.f(floorsJson, "floorsJson");
        this.f53109a = floorsJson;
        this.f53110b = str;
    }

    @NotNull
    public final JSONArray a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-81057246") ? (JSONArray) iSurgeon.surgeon$dispatch("-81057246", new Object[]{this}) : this.f53109a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811618963") ? (String) iSurgeon.surgeon$dispatch("-1811618963", new Object[]{this}) : this.f53110b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671390089") ? ((Boolean) iSurgeon.surgeon$dispatch("-671390089", new Object[]{this})).booleanValue() : this.f53111c;
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759621473")) {
            iSurgeon.surgeon$dispatch("1759621473", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f53111c = z12;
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
        return i.a(this.f53109a, aVar.f53109a) && i.a(this.f53110b, aVar.f53110b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491661503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-491661503", new Object[]{this})).intValue();
        }
        int iHashCode = this.f53109a.hashCode() * 31;
        String str = this.f53110b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394395421")) {
            return (String) iSurgeon.surgeon$dispatch("-1394395421", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RecommendData(floorsJson=");
        sb2.append(this.f53109a);
        sb2.append(", snapshotDataTag=");
        return z0.b(sb2, this.f53110b, ')');
    }
}
