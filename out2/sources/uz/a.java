package uz;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final JSONObject b;

    public a() {
        this(0);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "10331585") ? (String) iSurgeon.surgeon$dispatch("10331585", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390237739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("390237739", new Object[]{this, obj})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "-1135724574")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1135724574", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324144226")) {
            return (String) iSurgeon.surgeon$dispatch("324144226", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AppBarAHEFloorData(tItemType=");
        sb.append(this.a);
        sb.append(", contentData=");
        return c.b(sb, this.b, ')');
    }

    public /* synthetic */ a(int i) {
        this(InitSecurityBridge.BLANK_STRING, null);
    }

    public a(@NotNull String str, @Nullable JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }
}
