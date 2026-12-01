package yn0;

import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f0 implements PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f74655a;

    public f0(LinearLayout linearLayout) {
        this.f74655a = linearLayout;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292998953")) {
            iSurgeon.surgeon$dispatch("-1292998953", new Object[]{this});
            return;
        }
        AEIconFontView aEIconFontView = (AEIconFontView) this.f74655a.findViewById(2131364389);
        kotlin.jvm.internal.i.e(aEIconFontView, "ratingLabel.iv_select_arrow");
        aEIconFontView.setRotation(0.0f);
    }
}
