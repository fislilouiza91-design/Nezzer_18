package aw;

import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.module.gdpr.pojo.CookieRenderResult;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vg0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final C0004a a = new C0004a();

    /* JADX INFO: renamed from: aw.a$a, reason: collision with other inner class name */
    public static final class C0004a extends e0<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);

        public static void n(C0004a c0004a, boolean z, CookieRenderResult cookieRenderResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1851954339")) {
                iSurgeon.surgeon$dispatch("1851954339", new Object[]{c0004a, Boolean.valueOf(z), cookieRenderResult});
            } else {
                i.f(c0004a, "this$0");
                c0004a.m(Boolean.valueOf(z));
            }
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-841844030")) {
                iSurgeon.surgeon$dispatch("-841844030", new Object[]{this});
            } else if (this.l.compareAndSet(false, true)) {
                d.i().t(new androidx.credentials.playservices.i(this));
            }
        }
    }

    @NotNull
    public final e0<Boolean> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1671284718") ? (e0) iSurgeon.surgeon$dispatch("1671284718", new Object[]{this}) : this.a;
    }
}
