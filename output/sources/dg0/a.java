package dg0;

import android.view.MotionEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f51270a = new ArrayList<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490669752")) {
            iSurgeon.surgeon$dispatch("1490669752", new Object[]{this});
        } else {
            this.f51270a.clear();
        }
    }

    public final void b(@NotNull MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599372580")) {
            iSurgeon.surgeon$dispatch("1599372580", new Object[]{this, event});
            return;
        }
        i.f(event, "event");
        ArrayList<b> arrayList = this.f51270a;
        if (arrayList.isEmpty()) {
            return;
        }
        int action = event.getAction();
        if (action == 0) {
            Iterator<b> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().c(event);
            }
            return;
        }
        if (action != 1) {
            if (action == 3) {
                Iterator<b> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().a(event);
                }
                return;
            } else if (action != 6) {
                return;
            }
        }
        Iterator<b> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            it3.next().b(event);
        }
    }

    @Override // dg0.c
    public final void subscribeGlobalTouchEvent(@NotNull b touchEventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969886946")) {
            iSurgeon.surgeon$dispatch("-1969886946", new Object[]{this, touchEventListener});
            return;
        }
        i.f(touchEventListener, "touchEventListener");
        ArrayList<b> arrayList = this.f51270a;
        if (arrayList.contains(touchEventListener)) {
            return;
        }
        arrayList.add(touchEventListener);
    }

    @Override // dg0.c
    public final void unSubscribeGlobalTouchEvent(@NotNull b touchEventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195485627")) {
            iSurgeon.surgeon$dispatch("-1195485627", new Object[]{this, touchEventListener});
            return;
        }
        i.f(touchEventListener, "touchEventListener");
        ArrayList<b> arrayList = this.f51270a;
        if (arrayList.contains(touchEventListener)) {
            arrayList.remove(touchEventListener);
        }
    }
}
