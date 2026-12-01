package com.aliexpress.component.ahe.event;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeCategoryUTEventHandler.DX_EVENT_AECATEGORYUT)
public class AHEAeCategoryUTEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AECATEGORYUT = -6161300775627945287L;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ View a;
        public final /* synthetic */ String b;
        public final /* synthetic */ JSONObject c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Map e;

        public a(View view, String str, JSONObject jSONObject, String str2, Map map) {
            this.a = view;
            this.b = str;
            this.c = jSONObject;
            this.d = str2;
            this.e = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1136981869")) {
                iSurgeon.surgeon$dispatch("-1136981869", new Object[]{this});
                return;
            }
            View view = this.a;
            AHEAeCategoryUTEventHandler aHEAeCategoryUTEventHandler = AHEAeCategoryUTEventHandler.this;
            if (aHEAeCategoryUTEventHandler.isOnScreen(view)) {
                String str = this.b;
                boolean zEquals = str.equals("Product_P4P_Exposure_Event");
                Map map = this.e;
                String str2 = this.d;
                JSONObject jSONObject = this.c;
                if (zEquals) {
                    aHEAeCategoryUTEventHandler.p4pExposure(jSONObject, str2, str, map);
                    return;
                }
                if (jSONObject.containsKey("isExposure")) {
                    return;
                }
                jSONObject.put("isExposure", "true");
                if (TextUtils.isEmpty(str2)) {
                    ke.i.g(str, map);
                } else {
                    ke.i.f(str2, str, map);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOnScreen(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660542030")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1660542030", new Object[]{this, view})).booleanValue();
        }
        Rect rectA = i.a.a();
        if (rectA.isEmpty() || !view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        rect.bottom -= c1.c.a(40.0f);
        return rect.intersect(rectA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p4pExposure(JSONObject jSONObject, String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50081537")) {
            iSurgeon.surgeon$dispatch("-50081537", new Object[]{this, jSONObject, str, str2, map});
            return;
        }
        if (jSONObject.containsKey("isP4pExposure")) {
            return;
        }
        jSONObject.put("isP4pExposure", "true");
        if (TextUtils.isEmpty(str)) {
            ke.i.g(str2, map);
        } else {
            ke.i.f(str, str2, map);
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        String strValueOf;
        Map map;
        ke.f fVarA;
        ke.g spmTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863291771")) {
            iSurgeon.surgeon$dispatch("-863291771", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        String string = objArr[0].toString();
        String string2 = objArr[1].toString();
        String string3 = objArr[2].toString();
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return;
        }
        boolean zEquals = objArr.length > 4 ? objArr[4].toString().equals("true") : false;
        String str = InitSecurityBridge.BLANK_STRING;
        Map map2 = null;
        try {
            Map map3 = (Map) JSON.parseObject(JSON.toJSONString(objArr[3]), HashMap.class);
            try {
                strValueOf = (String) map3.get("spm-cnt");
                try {
                    for (String str2 : map3.keySet()) {
                        Object obj = map3.get(str2);
                        if (obj != null && !(obj instanceof String)) {
                            map3.put(str2, String.valueOf(map3.get(str2)));
                        }
                    }
                    if (aHERuntimeContext.a0() instanceof com.aliexpress.component.ahe.event.a) {
                        map3.putAll(((com.aliexpress.component.ahe.event.a) aHERuntimeContext.a0()).d());
                    }
                    map = map3;
                } catch (Exception unused) {
                    map2 = map3;
                    str = strValueOf;
                    strValueOf = str;
                    map = map2;
                }
            } catch (Exception unused2) {
                map2 = map3;
            }
        } catch (Exception unused3) {
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if (string.equals("2101")) {
            View viewK = aHERuntimeContext.K();
            if (viewK != null) {
                if (TextUtils.isEmpty(strValueOf)) {
                    Object tag = viewK.getTag(2131362113);
                    if (tag instanceof String) {
                        strValueOf = String.valueOf(tag);
                    }
                }
                if (!TextUtils.isEmpty(strValueOf) && (fVarA = ke.g.a(h.c(aHERuntimeContext))) != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                    spmTracker.g(String.valueOf(strValueOf));
                }
            }
            ke.i.F(string2, string3, map);
            return;
        }
        if (string.equals("19999")) {
            ke.i.u(string3, map);
            return;
        }
        if (string.equals("2201")) {
            try {
                if (aHERuntimeContext.X() == null) {
                    aHERuntimeContext.C0(new JSONObject());
                }
                if (aHERuntimeContext.X() instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) aHERuntimeContext.X();
                    if (jSONObject.containsKey("isExposure")) {
                        return;
                    }
                    if (zEquals) {
                        View viewK2 = aHERuntimeContext.K();
                        viewK2.post(new a(viewK2, string3, jSONObject, string2, map));
                        return;
                    }
                    jSONObject.put("isExposure", "true");
                    if (TextUtils.isEmpty(string2)) {
                        ke.i.g(string3, map);
                    } else {
                        ke.i.f(string2, string3, map);
                    }
                }
            } catch (Exception e) {
                l.d("DXAeCategoryUTEventHandler", e, new Object[0]);
            }
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834461795")) {
            iSurgeon.surgeon$dispatch("-1834461795", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
