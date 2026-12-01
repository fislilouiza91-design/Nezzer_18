package lg;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uflo.windowmanager.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f60730a;

    public b(View view) {
        this.f60730a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370452063")) {
            iSurgeon.surgeon$dispatch("-370452063", new Object[]{this});
            return;
        }
        View view = this.f60730a;
        f.c();
        f.f50324c.removeView(view);
    }
}
