package com.aliexpress.component.ahe.event;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.IShareService;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeShareCommandEventHandler.AHE_EVENT_AESHARECOMMAND)
public class AHEAeShareCommandEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AESHARECOMMAND = -5275230199060744314L;
    private static final String TAG = "DXAeShareCommandEventHandler";

    public static void aheHandleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359589106")) {
            iSurgeon.surgeon$dispatch("-359589106", new Object[]{cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0) {
            l.c(TAG, " args is null", new Object[0]);
            return;
        }
        String string = objArr[0].toString();
        if (TextUtils.isEmpty(string)) {
            l.c(TAG, " param is null", new Object[0]);
            return;
        }
        Context contextA = pb0.a.a(aHERuntimeContext);
        if (contextA == null) {
            l.c(TAG, " context is null", new Object[0]);
            return;
        }
        try {
            com.alibaba.droid.ripper.c.getServiceInstance(IShareService.class).share((Activity) contextA, convertMap((Map) JSON.parseObject(string).toJavaObject(Map.class)));
        } catch (Exception e) {
            l.b(TAG, " share error", e, new Object[0]);
        }
    }

    public static Map<String, String> convertMap(Map<?, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "874010329")) {
            return (Map) iSurgeon.surgeon$dispatch("874010329", new Object[]{map});
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                    map2.put((String) entry.getKey(), (String) entry.getValue());
                } else {
                    map2.put(entry.getKey().toString(), entry.getValue().toString());
                }
            }
        }
        return map2;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192920790")) {
            iSurgeon.surgeon$dispatch("1192920790", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866453996")) {
            iSurgeon.surgeon$dispatch("866453996", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
