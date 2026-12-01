package qq0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f66724a;

    public c(View view) {
        this.f66724a = view;
    }

    @Override // qq0.a
    public final void j(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641661017")) {
            iSurgeon.surgeon$dispatch("-1641661017", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        View view = this.f66724a;
        if (i12 != 0 && view.getVisibility() == 8) {
            view.setBackgroundColor(-1);
            view.setVisibility(0);
        }
        if (Math.abs(i12) >= 2 && Math.abs(i12) <= i13) {
            if (view != null) {
                view.setAlpha((float) ((((double) Math.abs(i12)) * 1.0d) / ((double) i13)));
            }
        } else if (Math.abs(i12) < 2) {
            if (view != null) {
                view.setAlpha(0.0f);
            }
        } else if (view != null) {
            view.setAlpha(1.0f);
        }
    }
}
