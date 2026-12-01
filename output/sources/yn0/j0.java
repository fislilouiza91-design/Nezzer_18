package yn0;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j0 implements PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f74676a;

    public j0(View view) {
        this.f74676a = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606197173")) {
            iSurgeon.surgeon$dispatch("606197173", new Object[]{this});
            return;
        }
        AEIconFontView aEIconFontView = (AEIconFontView) this.f74676a.findViewById(2131364389);
        kotlin.jvm.internal.i.e(aEIconFontView, "sortLabel.iv_select_arrow");
        aEIconFontView.setRotation(0.0f);
    }
}
