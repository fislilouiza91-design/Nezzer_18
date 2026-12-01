package pz;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @Nullable
    public final JSONObject b;

    public a(@Nullable JSONObject jSONObject, @NotNull d dVar) {
        this.a = dVar;
        this.b = jSONObject;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523403245") ? (JSONObject) iSurgeon.surgeon$dispatch("1523403245", new Object[]{this}) : this.b;
    }

    @NotNull
    public final d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688992035") ? (d) iSurgeon.surgeon$dispatch("-1688992035", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092911546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1092911546", new Object[]{this, obj})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "734576125")) {
            return ((Integer) iSurgeon.surgeon$dispatch("734576125", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591156647")) {
            return (String) iSurgeon.surgeon$dispatch("1591156647", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayClickEvent(vm=");
        sb.append(this.a);
        sb.append(", cardStatus=");
        return c.b(sb, this.b, ')');
    }
}
