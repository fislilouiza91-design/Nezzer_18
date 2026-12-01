package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p4.c;
import to1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEImTapEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IMTAP = 18039670632192L;
    public static final String HANDLER_NAME = "imTap";
    public static final String TAG = "DXImTapEventHandler";
    private final String sellerAccountId;

    public AHEImTapEventHandler(String str) {
        this.sellerAccountId = str;
    }

    private Map<String, String> buildStatisExtraParams(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600185872")) {
            return (Map) iSurgeon.surgeon$dispatch("1600185872", new Object[]{this, obj});
        }
        HashMap map = new HashMap();
        String str = this.sellerAccountId;
        if (str == null) {
            str = "";
        }
        map.put("sellerId", str);
        if (obj instanceof JSONObject) {
            map.put("storeTagType", ((JSONObject) obj).getString("type"));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8 A[LOOP:0: B:36:0x00c2->B:38:0x00c8, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00a1, please report this as an issue */
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Iterator<EventListener> it;
        Object obj;
        String str;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104421355")) {
            iSurgeon.surgeon$dispatch("-104421355", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        MessageVO<?> messageVOB = nn1.c.b(aHERuntimeContext);
        if (objArr == null) {
            MessageLog.e(TAG, " args is null");
            nn1.c.f(messageVOB, HANDLER_NAME, "actionError", "args is null");
            return;
        }
        List<EventListener> listA = a.a();
        Event event = new Event(1);
        event.object = cVar;
        Object obj2 = objArr[0];
        event.arg0 = obj2;
        int length = objArr.length;
        if (obj2 != null && (obj2 instanceof String)) {
            if (TextUtils.isEmpty((String) obj2)) {
                nn1.c.f(messageVOB, HANDLER_NAME, "actionUrlError", "args[0] is empty");
            }
            if (length >= 3) {
                obj = objArr[2];
                if (obj instanceof String) {
                    str = (String) obj;
                    if (TextUtils.equals(str, "im_store_marketing_info_new_arrive_detailUrl")) {
                        event.name = "message_click_store_info_more";
                        event.arg2 = buildStatisExtraParams(objArr[1]);
                    } else if (TextUtils.equals(str, "im_store_marketing_info_new_arrive_productclick")) {
                        event.name = "message_click_store_info_item";
                        event.arg2 = buildStatisExtraParams(objArr[1]);
                    }
                }
            }
            if (aHERuntimeContext != null) {
                event.context = aHERuntimeContext.q();
                if (aHERuntimeContext.k() != null) {
                    event.ext = "identifier=" + aHERuntimeContext.k().getIdentifier();
                }
            }
            if (!z) {
                nn1.c.g(messageVOB, HANDLER_NAME, objArr);
            }
            it = listA.iterator();
            while (it.hasNext()) {
                it.next().onEvent(event);
            }
        }
        nn1.c.f(messageVOB, HANDLER_NAME, "actionUrlError", "args is null");
        z = true;
        if (length >= 3) {
            obj = objArr[2];
            if (obj instanceof String) {
                str = (String) obj;
                if (TextUtils.equals(str, "im_store_marketing_info_new_arrive_detailUrl")) {
                    event.name = "message_click_store_info_more";
                    event.arg2 = buildStatisExtraParams(objArr[1]);
                } else if (TextUtils.equals(str, "im_store_marketing_info_new_arrive_productclick")) {
                    event.name = "message_click_store_info_item";
                    event.arg2 = buildStatisExtraParams(objArr[1]);
                }
            }
        }
        if (aHERuntimeContext != null) {
            event.context = aHERuntimeContext.q();
            if (aHERuntimeContext.k() != null) {
                event.ext = "identifier=" + aHERuntimeContext.k().getIdentifier();
            }
        }
        if (!z) {
            nn1.c.g(messageVOB, HANDLER_NAME, objArr);
        }
        it = listA.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664666611")) {
            iSurgeon.surgeon$dispatch("-664666611", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
