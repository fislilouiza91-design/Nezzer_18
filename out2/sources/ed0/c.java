package ed0;

import android.content.SharedPreferences;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.base.Log;
import com.taobao.orange.util.OrangeUtils;
import dh0.v;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends dd0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Boolean c;

    @Nullable
    public Long d;

    @Nullable
    public Long e;

    @Nullable
    public Boolean f;

    @Nullable
    public Boolean g;

    @Nullable
    public Boolean h;

    @Nullable
    public Boolean i;

    @Override // dd0.b
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695514514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-695514514", new Object[]{this})).booleanValue();
        }
        if (this.g == null) {
            this.g = Boolean.valueOf(i("block_canary_enable_multi_sampler", "false"));
        }
        Boolean bool = this.g;
        i.c(bool);
        return bool.booleanValue();
    }

    @Override // dd0.b
    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770649157")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1770649157", new Object[]{this})).booleanValue();
        }
        if (this.h == null) {
            this.h = Boolean.valueOf(i("block_canary_enable_report_to_emas", "true"));
        }
        Boolean bool = this.h;
        i.c(bool);
        return bool.booleanValue();
    }

    @Override // dd0.b
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561339717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-561339717", new Object[]{this})).booleanValue();
        }
        if (this.i == null) {
            this.i = Boolean.valueOf(i("block_canary_enable_report_jank_to_emas", "true"));
        }
        Boolean bool = this.i;
        i.c(bool);
        return bool.booleanValue();
    }

    @Override // dd0.b
    public final long e() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348353115")) {
            return ((Long) iSurgeon.surgeon$dispatch("-348353115", new Object[]{this})).longValue();
        }
        if (this.d == null) {
            try {
                List listM = w.M(k("block_canary_apm_sampler_threshold", "50|100|200"), new String[]{"|"}, 0, 6);
                if (listM.size() == 3) {
                    this.d = Long.valueOf(Long.parseLong((String) listM.get(v.a.a())));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }
        if (this.d == null) {
            this.d = 100L;
        }
        Long l = this.d;
        i.c(l);
        return l.longValue();
    }

    @Override // dd0.b
    public final long f() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210461771")) {
            return ((Long) iSurgeon.surgeon$dispatch("-210461771", new Object[]{this})).longValue();
        }
        if (this.e == null) {
            try {
                List listM = w.M(k("block_canary_jank_sampler_threshold", "300|300|300"), new String[]{"|"}, 0, 6);
                if (listM.size() == 3) {
                    this.e = Long.valueOf(Long.parseLong((String) listM.get(v.a.a())));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }
        if (this.e == null) {
            this.e = 300L;
        }
        Long l = this.e;
        i.c(l);
        return l.longValue();
    }

    @Override // dd0.b
    public final boolean g() {
        boolean zBooleanValue;
        Object obj;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730489933")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-730489933", new Object[]{this})).booleanValue();
        }
        if (this.c == null) {
            if (i("enable_block_canary", "true")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-34234995")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-34234995", new Object[]{this})).booleanValue();
                } else if (Log.isLoggable("BlockCanary", 2)) {
                    zBooleanValue = true;
                } else {
                    try {
                        zBooleanValue = OrangeUtils.hash(ne.a.c(com.aidc.immortal.a.a)) % ((long) SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL) < ((long) Integer.parseInt(k("block_canary_sample_rate", "10")));
                        try {
                            obj = Result.constructor-impl(l.a);
                        } catch (Throwable th) {
                            th = th;
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zBooleanValue = false;
                    }
                    Throwable th3 = Result.exceptionOrNull-impl(obj);
                    if (th3 != null) {
                        th3.printStackTrace();
                    }
                }
                if (zBooleanValue) {
                    z = true;
                }
            }
            this.c = Boolean.valueOf(z);
        }
        Boolean bool = this.c;
        i.c(bool);
        return bool.booleanValue();
    }

    @Override // dd0.b
    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367516260")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-367516260", new Object[]{this})).booleanValue();
        }
        if (this.f == null) {
            this.f = Boolean.valueOf(i("block_canary_record_stack_trace", "true"));
        }
        Boolean bool = this.f;
        i.c(bool);
        return bool.booleanValue();
    }

    public final boolean i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484087998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-484087998", new Object[]{this, str, str2})).booleanValue();
        }
        try {
            return "true".equals(j().getString(str, str2));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return "true".equals(str2);
        }
    }

    public final SharedPreferences j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336212209")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-336212209", new Object[]{this});
        }
        SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences("ae_enable_startup_optimize_sp", 0);
        i.e(sharedPreferences, "getContext().getSharedPr…p\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final String k(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579844389")) {
            return (String) iSurgeon.surgeon$dispatch("1579844389", new Object[]{this, str, str2});
        }
        try {
            String string = j().getString(str, str2);
            return string == null ? str2 : string;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return str2;
        }
    }
}
