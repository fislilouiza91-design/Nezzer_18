package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.data.model.selectAddress.SelectContentInfo;
import com.lazada.msg.ui.util.q;
import com.taobao.downloader.util.DownloadErrorCode;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import i4.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEImTapMtopJumpEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IM_DX_TAP_MTOP_JUMP = 624566415707406338L;
    public static final String HANDLER_NAME = "imDxTapMtopJump";
    private static final String JUMP = "jump";
    private static final String MTOP = "mtop";
    private static final String MTOP_JUMP = "mtop_and_jump";
    private static final String SELECT_ADDRESS = "select_address";
    public static final String TAG = "DXImTapMtopJumpEventHandler";
    private static final String UPLOAD_CAMERA = "upload_camera";
    private static final String UPLOAD_PHOTO = "upload_photo";
    private static final String UPLOAD_VIDEO = "upload_video";
    private final String accountId;
    private EventListener mEventListener;

    public class a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-996507668")) {
                iSurgeon.surgeon$dispatch("-996507668", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            q.a.c(i, map);
            if (200 == i) {
                MessageSyncFacade.getInstance().syncByIdentifier(ConfigManager.getInstance().getLoginAdapter().getIdentifier(), 0);
            }
        }
    }

    public static class b {
        public final boolean a;
        public final String b;
        public final String c;

        public b(boolean z, String str, String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }
    }

    public AHEImTapMtopJumpEventHandler(String str) {
        this.accountId = str;
    }

    private Context getContextFromRuntimeContext(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906278333")) {
            return (Context) iSurgeon.surgeon$dispatch("1906278333", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        return aHERuntimeContext.q() instanceof e ? aHERuntimeContext.q().a() : aHERuntimeContext.q();
    }

    private void handleSelectAddress(Object[] objArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908183798")) {
            iSurgeon.surgeon$dispatch("-1908183798", new Object[]{this, objArr});
            return;
        }
        if (objArr == null || objArr.length < 5 || (obj = objArr[4]) == null || !(obj instanceof JSONObject)) {
            return;
        }
        try {
            SelectContentInfo selectContentInfo = (SelectContentInfo) JSON.parseObject(obj.toString(), SelectContentInfo.class);
            if (selectContentInfo == null || selectContentInfo.selectExtraInfo == null || this.mEventListener == null) {
                return;
            }
            Event event = new Event(104);
            event.ext = selectContentInfo;
            this.mEventListener.onEvent(event);
        } catch (Exception e) {
            StringBuilder sbA = jc.a.a("handleSelectAddress error:", e);
            sbA.append(e.toString());
            sbA.append(", msg:");
            sbA.append(obj);
            MessageLog.e(TAG, sbA.toString());
        }
    }

    private void handleSendEvent(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664314806")) {
            iSurgeon.surgeon$dispatch("664314806", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mEventListener.onEvent(new Event(i));
        }
    }

    private void mtopEventTrack(MessageVO messageVO, c cVar, String str, Object[] objArr, AHERuntimeContext aHERuntimeContext, @Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119705710")) {
            iSurgeon.surgeon$dispatch("-1119705710", new Object[]{this, messageVO, cVar, str, objArr, aHERuntimeContext, bVar});
            return;
        }
        List<EventListener> listA = to1.a.a();
        Event event = new Event(1);
        event.object = cVar;
        event.arg0 = str;
        if (aHERuntimeContext != null) {
            event.context = aHERuntimeContext.q();
            if (aHERuntimeContext.k() != null) {
                event.ext = "identifier=" + aHERuntimeContext.k().getIdentifier();
            }
        }
        if (bVar == null || bVar.a) {
            nn1.c.g(messageVO, HANDLER_NAME, objArr);
        } else {
            nn1.c.f(messageVO, HANDLER_NAME, bVar.b, bVar.c);
        }
        Iterator<EventListener> it = listA.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event);
        }
    }

    private b sendMtop(String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427462941")) {
            return (b) iSurgeon.surgeon$dispatch("1427462941", new Object[]{this, str, jSONObject});
        }
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            MessageLog.e(TAG, "actionParams is null");
            return new b(false, TextUtils.isEmpty(str) ? "actionError" : "actionParamsError", "null");
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("apiName", str, "apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        mapA.put("needEcode", bool);
        mapA.put("needSession", bool);
        mapA.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mapA, new a());
        return new b(true, null, null);
    }

    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95365357")) {
            iSurgeon.surgeon$dispatch("95365357", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        JSONObject jSONObject;
        Object obj;
        MessageDO messageDO;
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637199841")) {
            iSurgeon.surgeon$dispatch("-1637199841", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        MessageVO<?> messageVOB = nn1.c.b(aHERuntimeContext);
        if (objArr == null || objArr.length < 3) {
            MessageLog.e(TAG, " args is null");
            nn1.c.f(messageVOB, HANDLER_NAME, "actionParamsError", "args == null || args.length < 3");
            return;
        }
        if (!objArr[2].toString().equals("mtop") && objArr.length < 4) {
            MessageLog.e(TAG, "args length is less than 4");
            nn1.c.f(messageVOB, HANDLER_NAME, "actionParamsError", "args.length < 4");
            return;
        }
        Object obj2 = objArr[0];
        String str = null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        try {
            jSONObject = JSON.parseObject((String) objArr[1]);
        } catch (Exception e) {
            MessageLog.e(TAG, e.getMessage());
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Object obj3 = objArr[2];
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            MessageLog.e(TAG, "selectType is null");
            return;
        }
        if (!str3.equals("mtop")) {
            Object obj4 = objArr[3];
            if (obj4 instanceof String) {
                str = (String) obj4;
            }
        }
        jSONObject.put("targetAccountId", this.accountId);
        if (messageVOB != null) {
            Object obj5 = messageVOB.tag;
            if ((obj5 instanceof MessageDO) && (messageDO = (MessageDO) obj5) != null && (code = messageDO.messageCode) != null) {
                jSONObject.put(EventConstants.EVENT_KEY_MESSAGE_CODE, code.getId());
            }
        }
        Context contextFromRuntimeContext = getContextFromRuntimeContext(aHERuntimeContext);
        switch (str3) {
            case "upload_photo":
                mtopEventTrack(messageVOB, cVar, str3, objArr, aHERuntimeContext, null);
                handleSendEvent(DownloadErrorCode.MV_CANTWRITE);
                return;
            case "upload_video":
                mtopEventTrack(messageVOB, cVar, str3, objArr, aHERuntimeContext, null);
                handleSendEvent(106);
                return;
            case "jump":
                String str4 = str3;
                if (contextFromRuntimeContext == null || str == null) {
                    MessageLog.e(TAG, "context is null");
                    mtopEventTrack(messageVOB, cVar, str4, objArr, aHERuntimeContext, new b(false, "actionUrlError", "url is null"));
                    return;
                } else {
                    Nav.d(contextFromRuntimeContext).z(str);
                    mtopEventTrack(messageVOB, cVar, str4, objArr, aHERuntimeContext, null);
                    return;
                }
            case "mtop":
                mtopEventTrack(messageVOB, cVar, str2, objArr, aHERuntimeContext, sendMtop(str2, jSONObject));
                break;
            case "upload_camera":
                mtopEventTrack(messageVOB, cVar, str3, objArr, aHERuntimeContext, null);
                handleSendEvent(107);
                return;
            case "mtop_and_jump":
                b bVarSendMtop = sendMtop(str2, jSONObject);
                if (contextFromRuntimeContext != null && str != null) {
                    mtopEventTrack(messageVOB, cVar, str3, objArr, aHERuntimeContext, bVarSendMtop);
                    Nav.d(contextFromRuntimeContext).z(str);
                    break;
                } else {
                    String str5 = str3;
                    if (bVarSendMtop.a) {
                        mtopEventTrack(messageVOB, cVar, str5, objArr, aHERuntimeContext, new b(false, "actionUrlError", "url is null"));
                    } else {
                        mtopEventTrack(messageVOB, cVar, str5, objArr, aHERuntimeContext, bVarSendMtop);
                    }
                    MessageLog.e(TAG, "context is null");
                    break;
                }
                break;
            case "select_address":
                mtopEventTrack(messageVOB, cVar, str3, objArr, aHERuntimeContext, null);
                handleSelectAddress(objArr);
                return;
            default:
                if (objArr.length >= 5 && (obj = objArr[4]) != null && (obj instanceof JSONObject)) {
                    String string = ((JSONObject) obj).getString("clickUnknowTip");
                    if (!TextUtils.isEmpty(string)) {
                        Toast.makeText(contextFromRuntimeContext, string, 0).show();
                    }
                }
                String str6 = str3;
                mtopEventTrack(messageVOB, cVar, str6, objArr, aHERuntimeContext, new b(false, "selectTypeUnknown", "selectType is ".concat(str3)));
                MessageLog.e(TAG, "selectType is unknown: type:".concat(str6));
                break;
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679301187")) {
            iSurgeon.surgeon$dispatch("679301187", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
