package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.service.utils.x;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6661c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6674p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6662d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6663e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6664f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6665g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6666h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6667i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public String f6668j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public String f6669k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public String f6670l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6671m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6672n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6673o = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6675q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6676r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6677s = -1;

    public i(@NotNull String str, @NotNull String str2, long j12) {
        this.f6659a = str;
        this.f6660b = str2;
        this.f6661c = j12;
    }

    public final void a(long j12, String str, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664160912")) {
            iSurgeon.surgeon$dispatch("-664160912", new Object[]{this, linkedHashMap, str, Long.valueOf(j12)});
        } else if (j12 > 0) {
            linkedHashMap.put(str, String.valueOf(j12));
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
        return InstrumentAPI.support(iSurgeon, "-37469063") ? ((Long) iSurgeon.surgeon$dispatch("-37469063", new Object[]{this})).longValue() : this.f6667i;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "755899906") ? ((Long) iSurgeon.surgeon$dispatch("755899906", new Object[]{this})).longValue() : this.f6675q;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203976766") ? (String) iSurgeon.surgeon$dispatch("-203976766", new Object[]{this}) : this.f6659a;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1981713139") ? ((Long) iSurgeon.surgeon$dispatch("1981713139", new Object[]{this})).longValue() : this.f6664f;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734997772") ? ((Long) iSurgeon.surgeon$dispatch("734997772", new Object[]{this})).longValue() : this.f6663e;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-659267012") ? ((Long) iSurgeon.surgeon$dispatch("-659267012", new Object[]{this})).longValue() : this.f6673o;
    }

    public final void i(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890761707")) {
            iSurgeon.surgeon$dispatch("890761707", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6667i = j12;
        }
    }

    public final void j(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977019284")) {
            iSurgeon.surgeon$dispatch("977019284", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6671m = j12;
        }
    }

    public final void k(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418979541")) {
            iSurgeon.surgeon$dispatch("1418979541", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6672n = j12;
        }
    }

    public final void l(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126648554")) {
            iSurgeon.surgeon$dispatch("126648554", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6675q = j12;
        }
    }

    public final void m(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521660623")) {
            iSurgeon.surgeon$dispatch("521660623", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6662d = j12;
        }
    }

    public final void n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449939570")) {
            iSurgeon.surgeon$dispatch("449939570", new Object[]{this, str});
        } else {
            this.f6668j = str;
        }
    }

    public final void o(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907297614")) {
            iSurgeon.surgeon$dispatch("-907297614", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6666h = j12;
        }
    }

    public final void p(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644736903")) {
            iSurgeon.surgeon$dispatch("-1644736903", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6665g = j12;
        }
    }

    public final void q(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333135287")) {
            iSurgeon.surgeon$dispatch("1333135287", new Object[]{this, str});
        } else {
            this.f6669k = str;
        }
    }

    public final void r(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526743979")) {
            iSurgeon.surgeon$dispatch("-526743979", new Object[]{this, str});
        } else {
            this.f6670l = str;
        }
    }

    public final void s(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48799404")) {
            iSurgeon.surgeon$dispatch("48799404", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6676r = j12;
        }
    }

    public final void t(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898230120")) {
            iSurgeon.surgeon$dispatch("-898230120", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6677s = j12;
        }
    }

    public final void u(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455160399")) {
            iSurgeon.surgeon$dispatch("-455160399", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6664f = j12;
        }
    }

    public final void v(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932570184")) {
            iSurgeon.surgeon$dispatch("-932570184", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6663e = j12;
        }
    }

    public final void w(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802802334")) {
            iSurgeon.surgeon$dispatch("-1802802334", new Object[]{this, Long.valueOf(j12)});
        }
    }

    public final void x(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341854323")) {
            iSurgeon.surgeon$dispatch("1341854323", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f6674p = i12;
        }
    }

    public final void y(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721166456")) {
            iSurgeon.surgeon$dispatch("-721166456", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f6673o = j12;
        }
    }

    @NotNull
    public final Map<String, String> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693076119")) {
            return (Map) iSurgeon.surgeon$dispatch("-693076119", new Object[]{this});
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair("page_name", this.f6660b), new Pair("launch_session", String.valueOf(this.f6661c)));
        a(this.f6662d, "page_load_t", linkedHashMapK);
        a(this.f6663e, "request_s_t", linkedHashMapK);
        long j12 = this.f6663e;
        if (j12 > 0) {
            a(j12 - this.f6662d, "request_prepare_d", linkedHashMapK);
        }
        a(this.f6665g, "network_s_t", linkedHashMapK);
        a(this.f6666h, "network_e_t", linkedHashMapK);
        long j13 = this.f6666h;
        long j14 = this.f6665g;
        if (j13 > j14) {
            a(j13 - j14, "network_d", linkedHashMapK);
        }
        a(this.f6664f, "request_e_t", linkedHashMapK);
        long j15 = this.f6664f;
        long j16 = this.f6663e;
        if (j15 > j16) {
            a(j15 - j16, "request_d", linkedHashMapK);
            a(this.f6676r, "network_mtop_server_d", linkedHashMapK);
            a(this.f6677s - this.f6676r, "network_region_server_d", linkedHashMapK);
            b("eagleeye_id", this.f6668j, linkedHashMapK);
            b("network_s_rt", this.f6669k, linkedHashMapK);
            b("network_s_rt2", this.f6670l, linkedHashMapK);
            long j17 = this.f6667i;
            long j18 = this.f6666h;
            if (j17 > j18) {
                a(j17 - j18, "biz_data_prepare_d", linkedHashMapK);
            }
        }
        a(this.f6671m, "displayed_t", linkedHashMapK);
        long j19 = this.f6671m;
        if (j19 > 0) {
            a(j19 - this.f6662d, "displayed_d", linkedHashMapK);
        }
        a(this.f6672n, "interactive_t", linkedHashMapK);
        long j22 = this.f6672n;
        if (j22 > 0) {
            a(j22 - this.f6662d, "interactive_total_d", linkedHashMapK);
            long j23 = this.f6671m;
            if (j23 > 0) {
                a(this.f6672n - j23, "interactive_d", linkedHashMapK);
            }
        }
        a(this.f6673o, "user_usable_t", linkedHashMapK);
        long j24 = this.f6673o;
        if (j24 > 0) {
            a(j24 - this.f6662d, "user_usable_d", linkedHashMapK);
            linkedHashMapK.put("user_usable_s", String.valueOf(this.f6674p));
        }
        a(this.f6675q, "page_leave_t", linkedHashMapK);
        long j25 = this.f6675q;
        if (j25 > 0) {
            a(j25 - this.f6662d, "page_total_d", linkedHashMapK);
        }
        b(TrackConst.TRACK, null, linkedHashMapK);
        return linkedHashMapK;
    }
}
