package f80;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();
    public final boolean a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @Nullable
    public final JSONObject d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@Nullable IGalaxyComponent iGalaxyComponent) {
            Object bVar;
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            b bVar2;
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "741201946")) {
                return (b) iSurgeon.surgeon$dispatch("741201946", new Object[]{this, iGalaxyComponent});
            }
            try {
                JSONObject fields = iGalaxyComponent.getFields();
                if (fields == null) {
                    bVar2 = new b(i);
                } else {
                    try {
                        obj = Result.constructor-impl(fields.getBoolean("payAvailable"));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    Object obj5 = null;
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    Boolean bool = (Boolean) obj;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                    try {
                        obj2 = Result.constructor-impl(fields.getString("payText"));
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(g.a(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str = (String) obj2;
                    String str2 = InitSecurityBridge.BLANK_STRING;
                    if (str == null) {
                        str = InitSecurityBridge.BLANK_STRING;
                    }
                    try {
                        obj3 = Result.constructor-impl(fields.getString("placeOrderText"));
                    } catch (Throwable th3) {
                        obj3 = Result.constructor-impl(g.a(th3));
                    }
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    String str3 = (String) obj3;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    try {
                        obj4 = Result.constructor-impl(fields.getJSONObject("utParams"));
                    } catch (Throwable th4) {
                        obj4 = Result.constructor-impl(g.a(th4));
                    }
                    if (!Result.isFailure-impl(obj4)) {
                        obj5 = obj4;
                    }
                    bVar2 = new b((JSONObject) obj5, str, str2, zBooleanValue);
                }
                bVar = Result.constructor-impl(bVar2);
            } catch (Throwable th5) {
                bVar = Result.constructor-impl(g.a(th5));
            }
            if (Result.exceptionOrNull-impl(bVar) != null) {
                bVar = new b(i);
            }
            return (b) bVar;
        }
    }

    public b() {
        this(0);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "974765056") ? ((Boolean) iSurgeon.surgeon$dispatch("974765056", new Object[]{this})).booleanValue() : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-204135832") ? (String) iSurgeon.surgeon$dispatch("-204135832", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-589143049") ? (String) iSurgeon.surgeon$dispatch("-589143049", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895051752")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1895051752", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177802801")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-177802801", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        int iA = d1.a(d1.a((z ? 1 : z) * 31, 31, this.b), 31, this.c);
        JSONObject jSONObject = this.d;
        return iA + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800353259")) {
            return (String) iSurgeon.surgeon$dispatch("-1800353259", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SemiPayNowFloorData(payAvailable=");
        sb.append(this.a);
        sb.append(", payText=");
        sb.append(this.b);
        sb.append(", placeOrderText=");
        sb.append(this.c);
        sb.append(", utParams=");
        return android.taobao.windvane.webview.c.b(sb, this.d, ')');
    }

    public /* synthetic */ b(int i) {
        this(null, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, true);
    }

    public b(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = jSONObject;
    }
}
