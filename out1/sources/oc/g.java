package oc;

import android.text.TextUtils;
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
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ec.f f15072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GdmOceanNetScene f15073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GdmNetApiImpl f15074c;

    public g(GdmNetApiImpl gdmNetApiImpl, GdmOceanNetScene gdmOceanNetScene, ec.f fVar) {
        this.f15074c = gdmNetApiImpl;
        this.f15072a = fVar;
        this.f15073b = gdmOceanNetScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String apiName;
        GdmNetApiImpl gdmNetApiImpl = this.f15074c;
        GdmOceanNetScene gdmOceanNetScene = this.f15073b;
        ec.f fVar = this.f15072a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784255753")) {
            iSurgeon.surgeon$dispatch("-1784255753", new Object[]{this});
            return;
        }
        try {
            apiName = fVar.f13128c.f13148a;
            if (apiName == null) {
                apiName = gdmOceanNetScene.getCustomUrl();
            }
        } catch (Exception unused) {
            apiName = gdmOceanNetScene.getApiName();
        }
        String strC = com.alibaba.fastjson.serializer.b.c(fVar.f13129d, CodeInputView.EMPTY_TEXT, new StringBuilder());
        String str = fVar.f13132g;
        try {
            Properties properties = new Properties();
            properties.put(AHECanIUseDataParser.AHE_API_TYPE, apiName);
            properties.put("errorCode", strC);
            if (!TextUtils.isEmpty(str)) {
                properties.put(AHESnapshotModel.KEY_ERROR_MSG, str);
            } else if (!TextUtils.isEmpty(fVar.f13138m)) {
                properties.put(AHESnapshotModel.KEY_ERROR_MSG, fVar.f13138m);
                properties.put("exceptionMsgType", "1");
                if (!TextUtils.isEmpty(fVar.f13139n)) {
                    properties.put("exceptionStackTrace", fVar.f13139n);
                }
            }
            String str2 = "EMPTY";
            try {
                str2 = fVar.f13128c.f13150c;
            } catch (Exception unused2) {
            }
            if (!TextUtils.isEmpty(str2)) {
                properties.put("connectionType", str2);
            }
            try {
                boolean z10 = GdmNetApiImpl.f7832a;
                gdmNetApiImpl.i(properties, fVar);
            } catch (Exception unused3) {
            }
            i.d("Network_Error", properties);
        } catch (Throwable th2) {
            l.c("Network.GdmNetApiImpl", "trackError error" + th2.toString(), new Object[0]);
        }
        GdmNetApiImpl.e(gdmNetApiImpl, apiName, strC, str);
    }
}
