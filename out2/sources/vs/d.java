package vs;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ AlertDialog b;

    public d(Activity activity, AlertDialog alertDialog) {
        this.a = activity;
        this.b = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088392395")) {
            iSurgeon.surgeon$dispatch("1088392395", new Object[]{this, view});
        } else {
            com.aliexpress.service.utils.a.u(this.a);
            this.b.dismiss();
        }
    }
}
