package zs;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.jscore.uniapi.ui.AHEUniAPIUI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AHEUniAPIUI.a a;

    public d(AHEUniAPIUI.a aVar) {
        this.a = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398065397")) {
            iSurgeon.surgeon$dispatch("-1398065397", new Object[]{this, dialogInterface, Integer.valueOf(i)});
        } else {
            this.a.a(null);
        }
    }
}
