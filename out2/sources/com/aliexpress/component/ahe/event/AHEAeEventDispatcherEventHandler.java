package com.aliexpress.component.ahe.event;

import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeEventDispatcherEventHandler.DX_EVENT_AEEVENTDISPATCHER)
public class AHEAeEventDispatcherEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEEVENTDISPATCHER = 6746792917094656224L;

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828241789")) {
            iSurgeon.surgeon$dispatch("1828241789", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length <= 0 || (obj = objArr[0]) == null || !(obj instanceof JSONObject)) {
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        String string = jSONObject.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        EventBean eventBeanBuild = EventBean.build(EventType.build(string, 0));
        eventBeanBuild.object = jSONObject.getJSONObject(CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
        EventCenter.b().d(eventBeanBuild);
        aHERuntimeContext.c(jSONObject.getJSONObject(CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS), string);
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814093733")) {
            iSurgeon.surgeon$dispatch("814093733", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
