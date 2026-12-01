package z10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;
    public final boolean e;

    @NotNull
    public final Map<String, String> f;
    public final boolean g;
    public final int h;
    public final int i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final m a(@NotNull i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2054071963")) {
                return (m) iSurgeon.surgeon$dispatch("2054071963", new Object[]{this, iVar});
            }
            kotlin.jvm.internal.i.f(iVar, "dynamicParams");
            return new m(456, i0.m(iVar.i(), h0.b(new Pair("isStream", "true"))));
        }

        @NotNull
        public final m b(@NotNull i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1485292283")) {
                return (m) iSurgeon.surgeon$dispatch("1485292283", new Object[]{this, iVar});
            }
            kotlin.jvm.internal.i.f(iVar, "dynamicParams");
            return new m(472, iVar.i());
        }
    }

    public m() {
        this(511, null);
    }

    public static m a(m mVar, String str, Map map, int i) {
        String str2 = mVar.a;
        String str3 = mVar.b;
        String str4 = mVar.c;
        if ((i & 8) != 0) {
            str = mVar.d;
        }
        String str5 = str;
        boolean z = mVar.e;
        boolean z2 = mVar.g;
        int i2 = mVar.h;
        int i3 = mVar.i;
        mVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740278989")) {
            return (m) iSurgeon.surgeon$dispatch("-740278989", new Object[]{mVar, str2, str3, str4, str5, Boolean.valueOf(z), map, Boolean.valueOf(z2), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
        kotlin.jvm.internal.i.f(str2, "api");
        kotlin.jvm.internal.i.f(str3, "alias");
        kotlin.jvm.internal.i.f(str4, "version");
        kotlin.jvm.internal.i.f(str5, "appId");
        return new m(str2, str3, str4, str5, z, map, z2, i2, i3);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185401113") ? (String) iSurgeon.surgeon$dispatch("1185401113", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-460762139") ? (String) iSurgeon.surgeon$dispatch("-460762139", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1862078626") ? (Map) iSurgeon.surgeon$dispatch("1862078626", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-811568095") ? (String) iSurgeon.surgeon$dispatch("-811568095", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176192638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-176192638", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof m) {
                m mVar = (m) obj;
                if (kotlin.jvm.internal.i.a(this.a, mVar.a) && kotlin.jvm.internal.i.a(this.b, mVar.b) && kotlin.jvm.internal.i.a(this.c, mVar.c) && kotlin.jvm.internal.i.a(this.d, mVar.d) && this.e == mVar.e && kotlin.jvm.internal.i.a(this.f, mVar.f) && this.g == mVar.g && this.h == mVar.h && this.i == mVar.i) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339131193")) {
            return ((Integer) iSurgeon.surgeon$dispatch("339131193", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        boolean z = this.e;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int iB = com.alibaba.aliexpresshd.home.ui.j.b((iA + r3) * 31, 31, this.f);
        boolean z2 = this.g;
        return ((((iB + (z2 ? 1 : z2)) * 31) + this.h) * 31) + this.i;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55328277")) {
            return (String) iSurgeon.surgeon$dispatch("-55328277", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchRequest(api=");
        sb.append(this.a);
        sb.append(", alias=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", appId=");
        sb.append(this.d);
        sb.append(", isStream=");
        sb.append(this.e);
        sb.append(", params=");
        sb.append(this.f);
        sb.append(", needSession=");
        sb.append(this.g);
        sb.append(", streamFirstPkgTimeout=");
        sb.append(this.h);
        sb.append(", streamNextPkgTimeout=");
        return android.taobao.windvane.webview.c.a(sb, this.i, ')');
    }

    public m(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull Map<String, String> map, boolean z2, int i, int i2) {
        kotlin.jvm.internal.i.f(str, "api");
        kotlin.jvm.internal.i.f(str2, "alias");
        kotlin.jvm.internal.i.f(str3, "version");
        kotlin.jvm.internal.i.f(map, "params");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = map;
        this.g = z2;
        this.h = i;
        this.i = i2;
    }

    public /* synthetic */ m(int i, Map map) {
        this("aeGsearch", "mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", InitSecurityBridge.BLANK_STRING, (i & 16) == 0, (i & 32) != 0 ? i0.e() : map, true, MarqueeLayout.AUTOSWITCH_MSG, SecExceptionCode.SEC_ERROR_ORANGE);
    }
}
