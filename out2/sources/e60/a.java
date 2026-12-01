package e60;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0105a d = new C0105a();

    @NotNull
    public static final AtomicLong e = new AtomicLong(0);

    @Nullable
    public WeakReference<Object> a;

    @Nullable
    public String b;
    public long c;

    /* JADX INFO: renamed from: e60.a$a, reason: collision with other inner class name */
    public static final class C0105a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final long a(C0105a c0105a) {
            c0105a.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2084515265") ? ((Long) iSurgeon.surgeon$dispatch("-2084515265", new Object[]{c0105a})).longValue() : a.e.get();
        }

        public final boolean b() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "423654814")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("423654814", new Object[]{this})).booleanValue();
            }
            try {
                obj = Result.constructor-impl(Boolean.valueOf(true ^ "false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "aheSkipSameFieldsPushEnable", "true"))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            return ((Boolean) obj).booleanValue();
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1752032515")) {
                iSurgeon.surgeon$dispatch("-1752032515", new Object[]{this});
            } else {
                a.e.incrementAndGet();
            }
        }

        @Nullable
        public final String d(@Nullable JSONObject jSONObject) {
            String jSONString;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "597368398")) {
                return (String) iSurgeon.surgeon$dispatch("597368398", new Object[]{this, jSONObject});
            }
            if (jSONObject != null) {
                try {
                    jSONString = jSONObject.toJSONString();
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            } else {
                jSONString = null;
            }
            obj = Result.constructor-impl(jSONString);
            return (String) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    public final void a(@Nullable AHERootView aHERootView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764657599")) {
            iSurgeon.surgeon$dispatch("-764657599", new Object[]{this, aHERootView, str});
            return;
        }
        this.a = aHERootView != null ? new WeakReference<>(aHERootView) : null;
        this.b = str;
        this.c = C0105a.a(d);
    }

    public final boolean b(@Nullable AHERootView aHERootView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387054113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-387054113", new Object[]{this, aHERootView, str})).booleanValue();
        }
        if (aHERootView != null && str != null) {
            WeakReference<Object> weakReference = this.a;
            if (aHERootView == (weakReference != null ? weakReference.get() : null) && str.equals(this.b) && this.c == C0105a.a(d)) {
                return true;
            }
        }
        return false;
    }
}
