package yn0;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e0 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PopupWindow f74650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f74651b;

    public e0(PopupWindow popupWindow, View view) {
        this.f74650a = popupWindow;
        this.f74651b = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102058241")) {
            iSurgeon.surgeon$dispatch("102058241", new Object[]{this, view});
        } else {
            this.f74650a.dismiss();
        }
    }
}
