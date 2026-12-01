package mq;

import android.os.Bundle;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.aliexpress.masonry.track.visibility.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.utils.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public AdcPageFragment a;

    @Nullable
    public AdcPageFragment.c b;
    public boolean c;
    public boolean d;
    public boolean e;

    public final void a() {
        VisibilityLifecycle visibilityLifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "987749308")) {
            iSurgeon.surgeon$dispatch("987749308", new Object[]{this});
            return;
        }
        this.c = false;
        this.d = false;
        this.b = null;
        AdcPageFragment adcPageFragment = this.a;
        if (adcPageFragment != null && (visibilityLifecycle = adcPageFragment.getVisibilityLifecycle()) != null) {
            visibilityLifecycle.c(this);
        }
        this.a = null;
    }

    public final void b() {
        Bundle arguments;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205235320")) {
            iSurgeon.surgeon$dispatch("1205235320", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-748061921")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-748061921", new Object[]{this})).booleanValue();
        } else {
            AdcPageFragment adcPageFragment = this.a;
            String string = (adcPageFragment == null || (arguments = adcPageFragment.getArguments()) == null) ? null : arguments.getString("pageUrl");
            if (string != null && string.length() != 0) {
                er.a aVar = er.a.a;
                if (aVar.A(string) || aVar.Q(string)) {
                    zBooleanValue = true;
                }
            }
        }
        if (zBooleanValue) {
            this.d = true;
            c();
        } else {
            AdcPageFragment.c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
            this.c = true;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662413209")) {
            iSurgeon.surgeon$dispatch("-1662413209", new Object[]{this});
            return;
        }
        if (this.d && !this.c && this.e) {
            AdcPageFragment.c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
            this.c = true;
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880964113")) {
            iSurgeon.surgeon$dispatch("-880964113", new Object[]{this, aVar});
            return;
        }
        d.n("onInVisible: " + this.a);
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685379754")) {
            iSurgeon.surgeon$dispatch("1685379754", new Object[]{this, aVar});
            return;
        }
        d.n("onVisible: " + this.a);
        this.e = true;
        c();
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177847553")) {
            iSurgeon.surgeon$dispatch("-177847553", new Object[]{this, aVar, visibleState});
        } else {
            i.f(visibleState, "p1");
        }
    }
}
