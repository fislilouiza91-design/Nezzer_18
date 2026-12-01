package z41;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wi.a f75129a;

    public b(wi.a aVar) {
        this.f75129a = aVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101496071")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("101496071", new Object[]{this, view, motionEvent})).booleanValue();
        }
        this.f75129a.cancel();
        return true;
    }
}
