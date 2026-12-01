package com.aliexpress.component.searchframework.rcmd.service;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.Keep;
import be0.a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import com.aliexpress.module.rcmd.service.widget.IRcmdModule;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import ge0.c;
import java.util.Map;
import ke.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public class RcmdServiceImp extends IRcmdService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static FixedSizeBlockingDeque<a> ExtraStreamIdQueue = new FixedSizeBlockingDeque<>(10);
    private static final String TAG = "RcmdServiceImp";

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public IRcmdModule createRcmdModule(String str, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326234501")) {
            return (IRcmdModule) iSurgeon.surgeon$dispatch("326234501", new Object[]{this, str, fVar});
        }
        return null;
    }

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public String getConfigMapString(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1755139157") ? (String) iSurgeon.surgeon$dispatch("1755139157", new Object[]{this, Boolean.valueOf(z)}) : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public Map<String, String> getRequestParams(JSONObject jSONObject, Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443673112")) {
            return (Map) iSurgeon.surgeon$dispatch("443673112", new Object[]{this, jSONObject, activity});
        }
        Map<String, String> mapA = c.a.a();
        if (jSONObject != null && activity != null && jSONObject.containsKey("scenario") && jSONObject.getString("scenario").equals("appDetailRelatedRecommend")) {
            String strB = ne.a.b(com.aidc.immortal.a.a);
            mapA.put("extraStreamId", strB);
            ExtraStreamIdQueue.offer(new a(activity.hashCode(), strB));
        }
        return mapA;
    }

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public DetailStoreRcmdManager.a getStoreRcmdBuilder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1392736352") ? (DetailStoreRcmdManager.a) iSurgeon.surgeon$dispatch("1392736352", new Object[]{this}) : new DetailStoreRcmdManager.a();
    }

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public boolean homeRcmdRequestSplit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038275664")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2038275664", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31049647")) {
            iSurgeon.surgeon$dispatch("-31049647", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService
    public void preload(f fVar, String str, Map<String, String> map, ae0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291501608")) {
            iSurgeon.surgeon$dispatch("-1291501608", new Object[]{this, fVar, str, map, aVar});
        }
    }
}
