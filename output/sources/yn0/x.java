package yn0;

import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f74749a;

    public x(View view) {
        this.f74749a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682705660")) {
            iSurgeon.surgeon$dispatch("-1682705660", new Object[]{this});
            return;
        }
        int iA = c1.m.a() - c1.c.a(170.0f);
        View view = this.f74749a;
        if (view.getWidth() > iA) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = iA;
            view.setLayoutParams(layoutParams);
        }
    }
}
