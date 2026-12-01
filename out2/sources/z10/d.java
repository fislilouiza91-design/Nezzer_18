package z10;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a = System.currentTimeMillis();

    @NotNull
    public final ArrayList b = new ArrayList();
    public boolean c;

    @Nullable
    public p d;

    public static abstract class a {

        /* JADX INFO: renamed from: z10.d$a$a, reason: collision with other inner class name */
        public static final class C0247a extends a {

            @NotNull
            public static final C0247a a = new C0247a();
        }

        public static final class b extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final JSONObject a;

            @Nullable
            public final String b;

            @NotNull
            public final String c;

            @Nullable
            public final Object d;

            public b(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull String str2, @Nullable Object obj) {
                kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
                kotlin.jvm.internal.i.f(str2, "traceId");
                this.a = jSONObject;
                this.b = str;
                this.c = str2;
                this.d = obj;
            }

            @NotNull
            public final JSONObject a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "370640743") ? (JSONObject) iSurgeon.surgeon$dispatch("370640743", new Object[]{this}) : this.a;
            }

            @Nullable
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2030123467") ? (String) iSurgeon.surgeon$dispatch("-2030123467", new Object[]{this}) : this.b;
            }

            @Nullable
            public final Object c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1388262861") ? iSurgeon.surgeon$dispatch("-1388262861", new Object[]{this}) : this.d;
            }

            @NotNull
            public final String d() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1830412857") ? (String) iSurgeon.surgeon$dispatch("-1830412857", new Object[]{this}) : this.c;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1748472060")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1748472060", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1736774981")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("-1736774981", new Object[]{this})).intValue();
                }
                int iHashCode = this.a.hashCode() * 31;
                String str = this.b;
                int iA = d1.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
                Object obj = this.d;
                return iA + (obj != null ? obj.hashCode() : 0);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1551350103")) {
                    return (String) iSurgeon.surgeon$dispatch("-1551350103", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("Data(data=");
                sb.append(this.a);
                sb.append(", segmentId=");
                sb.append(this.b);
                sb.append(", traceId=");
                sb.append(this.c);
                sb.append(", statisticData=");
                return anet.channel.session.h.c(sb, this.d, ')');
            }
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final z10.b a;

            public c(@NotNull z10.b bVar) {
                kotlin.jvm.internal.i.f(bVar, "errorInfo");
                this.a = bVar;
            }

            @NotNull
            public final z10.b a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-586977608") ? (z10.b) iSurgeon.surgeon$dispatch("-586977608", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "235370612")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("235370612", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-950348757") ? ((Integer) iSurgeon.surgeon$dispatch("-950348757", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-181769415")) {
                    return (String) iSurgeon.surgeon$dispatch("-181769415", new Object[]{this});
                }
                return "Error(errorInfo=" + this.a + ')';
            }
        }
    }

    public final synchronized void a(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898221098")) {
            iSurgeon.surgeon$dispatch("-1898221098", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        p pVar = this.d;
        if (pVar != null) {
            b(pVar, aVar);
        } else {
            this.b.add(aVar);
        }
        if ((aVar instanceof a.C0247a) || (aVar instanceof a.c)) {
            this.c = true;
        }
    }

    public final void b(p pVar, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398403605")) {
            iSurgeon.surgeon$dispatch("398403605", new Object[]{this, pVar, aVar});
            return;
        }
        if (aVar instanceof a.b) {
            a.b bVar = (a.b) aVar;
            pVar.a(bVar.b(), bVar.a(), bVar.d(), bVar.c());
        } else if (kotlin.jvm.internal.i.a(aVar, a.C0247a.a)) {
            pVar.onCompleted();
        } else if (aVar instanceof a.c) {
            pVar.b(((a.c) aVar).a());
        }
    }

    public final synchronized void c(@NotNull p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371401389")) {
            iSurgeon.surgeon$dispatch("-371401389", new Object[]{this, pVar});
            return;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            b(pVar, (a) it.next());
        }
        if (!this.c) {
            this.d = pVar;
        }
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1568041535") ? ((Long) iSurgeon.surgeon$dispatch("-1568041535", new Object[]{this})).longValue() : this.a;
    }
}
