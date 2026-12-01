package oc;

import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Properties;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GdmOceanNetScene f15075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ec.f f15076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GdmNetApiImpl f15077c;

    public h(GdmNetApiImpl gdmNetApiImpl, GdmOceanNetScene gdmOceanNetScene, ec.f fVar) {
        this.f15077c = gdmNetApiImpl;
        this.f15075a = gdmOceanNetScene;
        this.f15076b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String strF;
        String strF2;
        GdmOceanNetScene gdmOceanNetScene = this.f15075a;
        GdmNetApiImpl gdmNetApiImpl = this.f15077c;
        String strF3 = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703257080")) {
            iSurgeon.surgeon$dispatch("703257080", new Object[]{this});
            return;
        }
        try {
            Properties propertiesD = GdmNetApiImpl.d(gdmNetApiImpl, gdmOceanNetScene, this.f15076b);
            strF2 = GdmNetApiImpl.f(AHECanIUseDataParser.AHE_API_TYPE, propertiesD);
            try {
                strF = GdmNetApiImpl.f("errorCode", propertiesD);
                try {
                    strF3 = GdmNetApiImpl.f(AHESnapshotModel.KEY_ERROR_MSG, propertiesD);
                    sc.d.a(propertiesD, gdmOceanNetScene);
                    i.d("Network_Error", propertiesD);
                } catch (Throwable th2) {
                    th = th2;
                    str = strF3;
                    strF3 = strF2;
                    l.c("Network.GdmNetApiImpl", "trackError error" + th.toString(), new Object[0]);
                    strF2 = strF3;
                    strF3 = str;
                }
            } catch (Throwable th3) {
                th = th3;
                str = CodeInputView.EMPTY_TEXT;
                strF = str;
            }
        } catch (Throwable th4) {
            th = th4;
            str = CodeInputView.EMPTY_TEXT;
            strF = str;
        }
        GdmNetApiImpl.e(gdmNetApiImpl, strF2, strF, strF3);
    }
}
