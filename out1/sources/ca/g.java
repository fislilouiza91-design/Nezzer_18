package ca;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g implements ba.b<h, ba.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ba.b
    public final JSONObject b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188795305") ? (JSONObject) iSurgeon.surgeon$dispatch("1188795305", new Object[]{this, jSONObject}) : jSONObject;
    }

    public void c(@NonNull h hVar, da.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189611156")) {
            iSurgeon.surgeon$dispatch("-1189611156", new Object[]{this, hVar, aVar});
        }
    }

    @Override // ba.b
    @NonNull
    /* JADX INFO: renamed from: d */
    public ba.d a(@NonNull h hVar, ea.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224175845")) {
            return (ba.d) iSurgeon.surgeon$dispatch("-1224175845", new Object[]{this, hVar, aVar});
        }
        System.currentTimeMillis();
        ba.d dVar = new ba.d();
        try {
            h.a aVar2 = hVar.f4505a;
            String str = aVar2.f4694a;
            String str2 = aVar2.f4695b;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                MtopRequest mtopRequest = new MtopRequest();
                mtopRequest.setApiName(aVar2.f4694a);
                mtopRequest.setVersion(str2);
                HashMap map = hVar.f4506b;
                if (map != null && map.size() > 0) {
                    mtopRequest.setData(JSON.toJSONString(map));
                }
                h.b bVar = hVar.f4507c;
                mtopRequest.setNeedSession(bVar == null ? false : bVar.f4697a);
                mtopRequest.setNeedEcode(false);
                MtopBusiness mtopBusinessBuild = MtopBusiness.build(mtopRequest, wa0.a.b());
                mtopBusinessBuild.setBizId(89);
                mtopBusinessBuild.setConnectionTimeoutMilliSecond(AHECallBackContext.STATUS_FAIL_EXCEPTION);
                mtopBusinessBuild.setSocketTimeoutMilliSecond(AHECallBackContext.STATUS_FAIL_EXCEPTION);
                MtopResponse mtopResponseSyncRequest = mtopBusinessBuild.syncRequest();
                byte[] bytedata = mtopResponseSyncRequest.getBytedata();
                if (!"SUCCESS".equalsIgnoreCase(mtopResponseSyncRequest.getRetCode())) {
                    dVar.k(new NetError(mtopResponseSyncRequest.getNetErrorCode(), mtopResponseSyncRequest.getRetCode() + " : " + mtopResponseSyncRequest.getResponseCode(), mtopResponseSyncRequest.getRetCode() + " : " + mtopResponseSyncRequest.getRetMsg()));
                }
                if (bytedata != null) {
                    dVar.j(bytedata);
                }
                System.currentTimeMillis();
                return dVar;
            }
            dVar.k(new NetError(5, "mtop api or version is empty"));
            return dVar;
        } catch (Exception e10) {
            dVar.k(new NetError(0, "request exception", e10));
        }
    }
}
