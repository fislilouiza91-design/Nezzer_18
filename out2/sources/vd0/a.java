package vd0;

import androidx.annotation.NonNull;
import androidx.transition.Transition;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.widget.BottomNavigation.BottomNavigationHorizontalView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Transition.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BottomNavigationHorizontalView a;

    public a(BottomNavigationHorizontalView bottomNavigationHorizontalView) {
        this.a = bottomNavigationHorizontalView;
    }

    public final void a(@NonNull Transition transition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24334589")) {
            iSurgeon.surgeon$dispatch("24334589", new Object[]{this, transition});
        }
    }

    public final void b(@NonNull Transition transition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151042986")) {
            iSurgeon.surgeon$dispatch("151042986", new Object[]{this, transition});
        }
    }

    public final void c(@NonNull Transition transition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151236202")) {
            iSurgeon.surgeon$dispatch("-151236202", new Object[]{this, transition});
        }
    }

    public final void d(@NonNull Transition transition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918340305")) {
            iSurgeon.surgeon$dispatch("1918340305", new Object[]{this, transition});
        } else {
            BottomNavigationHorizontalView.access$000(this.a);
        }
    }

    public final void e(@NonNull Transition transition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859905936")) {
            iSurgeon.surgeon$dispatch("859905936", new Object[]{this, transition});
        } else {
            BottomNavigationHorizontalView.access$000(this.a);
        }
    }
}
