package ro1;

import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public class a implements PopupWindow.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1857423947")) {
                iSurgeon.surgeon$dispatch("-1857423947", new Object[]{this});
            } else {
                f.this.a.d.setVisibility(8);
            }
        }
    }

    public f(h hVar) {
        this.a = hVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403176232")) {
            iSurgeon.surgeon$dispatch("403176232", new Object[]{this});
            return;
        }
        h hVar = this.a;
        hVar.d.setVisibility(0);
        b bVar = new b(hVar.a);
        bVar.showAtLocation(hVar.b.getRootView(), 48, 0, 0);
        bVar.setOnDismissListener(new a());
    }
}
