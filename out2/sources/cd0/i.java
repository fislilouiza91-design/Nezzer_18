package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final long c;
    public int p;
    public long d = -1;
    public long e = -1;
    public long f = -1;
    public long g = -1;
    public long h = -1;
    public long i = -1;

    @NotNull
    public String j = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String k = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String l = InitSecurityBridge.BLANK_STRING;
    public long m = -1;
    public long n = -1;
    public long o = -1;
    public long q = -1;
    public long r = -1;
    public long s = -1;

    public i(@NotNull String str, @NotNull String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final void a(long j, String str, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664160912")) {
            iSurgeon.surgeon$dispatch("-664160912", new Object[]{this, linkedHashMap, str, Long.valueOf(j)});
        } else if (j > 0) {
            linkedHashMap.put(str, String.valueOf(j));
        }
    }

    public final void b(String str, String str2, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800876386")) {
            iSurgeon.surgeon$dispatch("-800876386", new Object[]{this, linkedHashMap, str, str2});
        } else {
            if (x.e(str2)) {
                return;
            }
            kotlin.jvm.internal.i.c(str2);
            linkedHashMap.put(str, str2);
        }
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37469063") ? ((Long) iSurgeon.surgeon$dispatch("-37469063", new Object[]{this})).longValue() : this.i;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "755899906") ? ((Long) iSurgeon.surgeon$dispatch("755899906", new Object[]{this})).longValue() : this.q;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203976766") ? (String) iSurgeon.surgeon$dispatch("-203976766", new Object[]{this}) : this.a;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1981713139") ? ((Long) iSurgeon.surgeon$dispatch("1981713139", new Object[]{this})).longValue() : this.f;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734997772") ? ((Long) iSurgeon.surgeon$dispatch("734997772", new Object[]{this})).longValue() : this.e;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-659267012") ? ((Long) iSurgeon.surgeon$dispatch("-659267012", new Object[]{this})).longValue() : this.o;
    }

    public final void i(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890761707")) {
            iSurgeon.surgeon$dispatch("890761707", new Object[]{this, Long.valueOf(j)});
        } else {
            this.i = j;
        }
    }

    public final void j(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977019284")) {
            iSurgeon.surgeon$dispatch("977019284", new Object[]{this, Long.valueOf(j)});
        } else {
            this.m = j;
        }
    }

    public final void k(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418979541")) {
            iSurgeon.surgeon$dispatch("1418979541", new Object[]{this, Long.valueOf(j)});
        } else {
            this.n = j;
        }
    }

    public final void l(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126648554")) {
            iSurgeon.surgeon$dispatch("126648554", new Object[]{this, Long.valueOf(j)});
        } else {
            this.q = j;
        }
    }

    public final void m(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521660623")) {
            iSurgeon.surgeon$dispatch("521660623", new Object[]{this, Long.valueOf(j)});
        } else {
            this.d = j;
        }
    }

    public final void n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449939570")) {
            iSurgeon.surgeon$dispatch("449939570", new Object[]{this, str});
        } else {
            this.j = str;
        }
    }

    public final void o(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907297614")) {
            iSurgeon.surgeon$dispatch("-907297614", new Object[]{this, Long.valueOf(j)});
        } else {
            this.h = j;
        }
    }

    public final void p(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644736903")) {
            iSurgeon.surgeon$dispatch("-1644736903", new Object[]{this, Long.valueOf(j)});
        } else {
            this.g = j;
        }
    }

    public final void q(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333135287")) {
            iSurgeon.surgeon$dispatch("1333135287", new Object[]{this, str});
        } else {
            this.k = str;
        }
    }

    public final void r(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526743979")) {
            iSurgeon.surgeon$dispatch("-526743979", new Object[]{this, str});
        } else {
            this.l = str;
        }
    }

    public final void s(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48799404")) {
            iSurgeon.surgeon$dispatch("48799404", new Object[]{this, Long.valueOf(j)});
        } else {
            this.r = j;
        }
    }

    public final void t(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898230120")) {
            iSurgeon.surgeon$dispatch("-898230120", new Object[]{this, Long.valueOf(j)});
        } else {
            this.s = j;
        }
    }

    public final void u(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455160399")) {
            iSurgeon.surgeon$dispatch("-455160399", new Object[]{this, Long.valueOf(j)});
        } else {
            this.f = j;
        }
    }

    public final void v(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932570184")) {
            iSurgeon.surgeon$dispatch("-932570184", new Object[]{this, Long.valueOf(j)});
        } else {
            this.e = j;
        }
    }

    public final void w(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802802334")) {
            iSurgeon.surgeon$dispatch("-1802802334", new Object[]{this, Long.valueOf(j)});
        }
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341854323")) {
            iSurgeon.surgeon$dispatch("1341854323", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.p = i;
        }
    }

    public final void y(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721166456")) {
            iSurgeon.surgeon$dispatch("-721166456", new Object[]{this, Long.valueOf(j)});
        } else {
            this.o = j;
        }
    }

    @NotNull
    public final Map<String, String> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693076119")) {
            return (Map) iSurgeon.surgeon$dispatch("-693076119", new Object[]{this});
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("page_name", this.b), new Pair("launch_session", String.valueOf(this.c))});
        a(this.d, "page_load_t", linkedHashMapK);
        a(this.e, "request_s_t", linkedHashMapK);
        long j = this.e;
        if (j > 0) {
            a(j - this.d, "request_prepare_d", linkedHashMapK);
        }
        a(this.g, "network_s_t", linkedHashMapK);
        a(this.h, "network_e_t", linkedHashMapK);
        long j2 = this.h;
        long j3 = this.g;
        if (j2 > j3) {
            a(j2 - j3, "network_d", linkedHashMapK);
        }
        a(this.f, "request_e_t", linkedHashMapK);
        long j4 = this.f;
        long j5 = this.e;
        if (j4 > j5) {
            a(j4 - j5, "request_d", linkedHashMapK);
            a(this.r, "network_mtop_server_d", linkedHashMapK);
            a(this.s - this.r, "network_region_server_d", linkedHashMapK);
            b("eagleeye_id", this.j, linkedHashMapK);
            b("network_s_rt", this.k, linkedHashMapK);
            b("network_s_rt2", this.l, linkedHashMapK);
            long j6 = this.i;
            long j7 = this.h;
            if (j6 > j7) {
                a(j6 - j7, "biz_data_prepare_d", linkedHashMapK);
            }
        }
        a(this.m, "displayed_t", linkedHashMapK);
        long j8 = this.m;
        if (j8 > 0) {
            a(j8 - this.d, "displayed_d", linkedHashMapK);
        }
        a(this.n, "interactive_t", linkedHashMapK);
        long j9 = this.n;
        if (j9 > 0) {
            a(j9 - this.d, "interactive_total_d", linkedHashMapK);
            long j11 = this.m;
            if (j11 > 0) {
                a(this.n - j11, "interactive_d", linkedHashMapK);
            }
        }
        a(this.o, "user_usable_t", linkedHashMapK);
        long j12 = this.o;
        if (j12 > 0) {
            a(j12 - this.d, "user_usable_d", linkedHashMapK);
            linkedHashMapK.put("user_usable_s", String.valueOf(this.p));
        }
        a(this.q, "page_leave_t", linkedHashMapK);
        long j13 = this.q;
        if (j13 > 0) {
            a(j13 - this.d, "page_total_d", linkedHashMapK);
        }
        b(TrackConst.TRACK, null, linkedHashMapK);
        return linkedHashMapK;
    }
}
