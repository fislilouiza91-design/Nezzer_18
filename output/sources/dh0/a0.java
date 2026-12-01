package dh0;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a0 implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914461529")) {
            iSurgeon.surgeon$dispatch("914461529", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
        } else {
            dialogInterface.dismiss();
        }
    }
}
