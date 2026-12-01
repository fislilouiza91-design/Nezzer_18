package j6;

import android.text.TextUtils;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEWidgetNode f14208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14209b;

    public boolean a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379082724")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("379082724", new Object[]{this, cVar})).booleanValue();
        }
        return !TextUtils.isEmpty(this.f14209b) && this.f14209b.equals(cVar.f14209b) && this.f14208a == cVar.f14208a;
    }
}
