package hz;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final Map<String, String> e;

    public a() {
        this(31, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057530512") ? (String) iSurgeon.surgeon$dispatch("2057530512", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "411367260") ? (String) iSurgeon.surgeon$dispatch("411367260", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649859111") ? (Map) iSurgeon.surgeon$dispatch("-1649859111", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-213838376") ? (String) iSurgeon.surgeon$dispatch("-213838376", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672080085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1672080085", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816857374") ? ((Integer) iSurgeon.surgeon$dispatch("-816857374", new Object[]{this})).intValue() : this.e.hashCode() + d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816801122")) {
            return (String) iSurgeon.surgeon$dispatch("816801122", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RcmdRequest(api=");
        sb.append(this.a);
        sb.append(", alias=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", appId=");
        sb.append(this.d);
        sb.append(", params=");
        return m.b(sb, this.e, ')');
    }

    public a(int i, Map map) {
        String str = (i & 8) != 0 ? InitSecurityBridge.BLANK_STRING : "668";
        map = (i & 16) != 0 ? i0.e() : map;
        i.f(map, "params");
        this.a = "aeGsearch";
        this.b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.c = "1.0";
        this.d = str;
        this.e = map;
    }
}
