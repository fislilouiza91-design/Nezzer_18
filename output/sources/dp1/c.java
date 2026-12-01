package dp1;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.viewwraper.UrlImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dp1.i
    public final xp1.b c(Context context, AttributeSet attributeSet, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032192155") ? (xp1.b) iSurgeon.surgeon$dispatch("1032192155", new Object[]{this, context, attributeSet, Integer.valueOf(i12)}) : new UrlImageView(context, attributeSet);
    }

    @Override // dp1.i
    public final void d(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66751384")) {
            iSurgeon.surgeon$dispatch("-66751384", new Object[]{this, intent});
        }
    }
}
