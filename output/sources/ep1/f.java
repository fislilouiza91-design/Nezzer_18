package ep1;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickReplyEditActivity f52359a;

    public f(QuickReplyEditActivity quickReplyEditActivity) {
        this.f52359a = quickReplyEditActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139000845")) {
            iSurgeon.surgeon$dispatch("-1139000845", new Object[]{this});
            return;
        }
        Rect rect = new Rect();
        QuickReplyEditActivity quickReplyEditActivity = this.f52359a;
        quickReplyEditActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        quickReplyEditActivity.f48156d.setPadding(0, 0, 0, quickReplyEditActivity.getWindow().getDecorView().getRootView().getHeight() - rect.bottom);
    }
}
