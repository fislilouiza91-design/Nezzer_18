package op1;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.helper.RelativeEdge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a extends RelativeEdge {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void d(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659890703")) {
            iSurgeon.surgeon$dispatch("-659890703", new Object[]{this, view});
        } else {
            view.setPaddingRelative(this.f48498c, this.f48499d, this.f48500e, this.f48501f);
        }
    }
}
