package n6;

import android.util.SparseArray;
import android.widget.RelativeLayout;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends AHEScrollerLayout.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static c S(RelativeLayout relativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474503939")) {
            return (c) iSurgeon.surgeon$dispatch("-1474503939", new Object[]{relativeLayout});
        }
        c cVar = new c(relativeLayout);
        new SparseArray();
        return cVar;
    }
}
