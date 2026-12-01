package com.aliexpress.component.ahe.event;

import android.app.Activity;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import mtopsdk.mtop.domain.MtopResponse;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeMtopRequestEventHandler.DX_EVENT_AEMTOPREQUEST)
public class AHEAeMtopRequestEventHandler extends AHEAbsEventHandler implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEMTOPREQUEST = -6209166810589367204L;

    public class a implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ JSONObject d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ int h;
        public final /* synthetic */ AHERuntimeContext i;

        public a(String str, String str2, String str3, JSONObject jSONObject, String str4, String str5, String str6, int i, AHERuntimeContext aHERuntimeContext) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = jSONObject;
            this.e = str4;
            this.f = str5;
            this.g = str6;
            this.h = i;
            this.i = aHERuntimeContext;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215734056")) {
                iSurgeon.surgeon$dispatch("1215734056", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "707069893")) {
                iSurgeon.surgeon$dispatch("707069893", new Object[]{this});
            } else {
                AHEAeMtopRequestEventHandler.this.requestMtop(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            }
        }
    }

    public class b extends va0.a<Object> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestMtop$0(AHERuntimeContext aHERuntimeContext) {
        try {
            if (aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
                return;
            }
            aHERuntimeContext.v().e().c0();
            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), aHERuntimeContext.t());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestMtop$1(String str, AHERuntimeContext aHERuntimeContext, String str2, b61.d dVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.e eVarV;
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        MtopResponse mtopResponse;
        org.json.JSONObject dataJsonObject;
        if (dVar == null || !(dVar instanceof hc.e) || (eVarV = ((hc.e) dVar).v()) == null || (bVar = eVarV.rr) == null || bVar.a == null || (dVar2 = bVar.b) == null || (mtopResponse = dVar2.c) == null || (dataJsonObject = mtopResponse.getDataJsonObject()) == null) {
            return;
        }
        try {
            Object array = dataJsonObject.get(str);
            if (array instanceof org.json.JSONObject) {
                array = JSON.parseObject(String.valueOf(array));
            } else if (array instanceof JSONArray) {
                array = JSON.parseArray(String.valueOf(array));
            }
            JSONObject jSONObjectT = aHERuntimeContext.t();
            String[] strArrSplit = str2.split(",");
            for (int i = 0; i < strArrSplit.length - 1; i++) {
                if (!jSONObjectT.containsKey(strArrSplit[i])) {
                    jSONObjectT.put(strArrSplit[i], new JSONObject());
                }
                jSONObjectT = jSONObjectT.getJSONObject(strArrSplit[i]);
            }
            jSONObjectT.put(strArrSplit[strArrSplit.length - 1], array);
            AHERootView aHERootViewT = aHERuntimeContext.T();
            if (aHERootViewT != null) {
                aHERootViewT.post(new com.aliexpress.component.ahe.event.b(aHERuntimeContext, 0));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108031223")) {
            iSurgeon.surgeon$dispatch("1108031223", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length < 8) {
            return;
        }
        try {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            String str3 = (String) objArr[2];
            JSONObject jSONObject = (JSONObject) objArr[3];
            String str4 = (String) objArr[4];
            String str5 = (String) objArr[5];
            String str6 = (String) objArr[6];
            int iIntValue = Integer.valueOf((String) objArr[7]).intValue();
            if (!"true".equals((String) objArr[8])) {
                requestMtop(str, str2, str3, jSONObject, str4, str5, str6, iIntValue, aHERuntimeContext);
            } else if (j61.a.b().k()) {
                requestMtop(str, str2, str3, jSONObject, str4, str5, str6, iIntValue, aHERuntimeContext);
            } else {
                bg0.a.b((Activity) aHERuntimeContext.q(), new a(str, str2, str3, jSONObject, str4, str5, str6, iIntValue, aHERuntimeContext));
            }
        } catch (Exception unused) {
        }
    }

    public void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546337196")) {
            iSurgeon.surgeon$dispatch("546337196", new Object[]{this, businessResult});
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34414485")) {
            iSurgeon.surgeon$dispatch("-34414485", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }

    public void requestMtop(String str, String str2, String str3, JSONObject jSONObject, String str4, String str5, String str6, int i, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928672391")) {
            iSurgeon.surgeon$dispatch("1928672391", new Object[]{this, str, str2, str3, jSONObject, str4, str5, str6, Integer.valueOf(i), aHERuntimeContext});
            return;
        }
        com.aliexpress.service.task.task.async.a aVar = new com.aliexpress.service.task.task.async.a();
        b bVar = new b(str6, str, str2, str3);
        for (String str7 : jSONObject.keySet()) {
            bVar.putRequest(str7, jSONObject.getString(str7));
        }
        new hc.e(i, aVar, bVar, this).d(new com.aliexpress.android.globalhouyi.trigger.d(str4, aHERuntimeContext, str5));
    }
}
