package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.app.BaseApplication;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.inputwindow.model.InputModel;
import com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge.MessageBus;
import com.lazada.msg.ui.util.ActionType;
import com.lazada.msg.ui.util.v;
import com.lazada.msg.ui.util.z;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IBaseConnectionAdapter;
import com.taobao.message.kit.network.Request;
import com.taobao.message.kit.util.Env;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import jn1.a;
import jn1.b;
import kn1.d;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import nn1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005JU\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0002¢\u0006\u0004\b!\u0010\"JE\u0010#\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0002¢\u0006\u0004\b#\u0010$J'\u0010)\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u001b2\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J1\u0010/\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-2\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u00100R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101¨\u00064"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEMtopAndJumpXMEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "", "mTargetAccountId", "<init>", "(Ljava/lang/String;)V", AHEMtopAndJumpXMEventHandler.REQUEST_KEY_ACTION_TYPE, "", "", "args", "Landroid/content/Context;", "context", "Lcom/taobao/message/uicommon/model/MessageVO;", "messageVO", "Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;", "messageDO", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "", "dispatchEvent", "(Ljava/lang/String;[Ljava/lang/Object;Landroid/content/Context;Lcom/taobao/message/uicommon/model/MessageVO;Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Z", "Lcom/alibaba/fastjson/JSONObject;", AHEMtopAndJumpXMEventHandler.JS_BRIDGE_MESSAGE_DATA_KEY, AHEMtopAndJumpXMEventHandler.JS_BRIDGE_BIZ_DATA_KEY, "createJsBridgeData", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;", "actionMtopParams", "Lkotlin/l;", "putCommonActionParams", "(Lcom/alibaba/fastjson/JSONObject;Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;)V", "mtopParams", "putCommonParams", "(Ljava/lang/Object;Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;)V", "sendActionMtop", "(Ljava/lang/String;[Ljava/lang/Object;Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;)V", "jumpToUrl", "(Landroid/content/Context;[Ljava/lang/Object;Lcom/taobao/message/common/inter/service/model/pdo/MessageDO;Lcom/taobao/message/uicommon/model/MessageVO;)V", "Landroid/net/Uri;", "uri", "Landroid/os/Bundle;", "extras", "jumpWithInterceptorChain", "(Landroid/content/Context;Landroid/net/Uri;Landroid/os/Bundle;)V", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Ljava/lang/String;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAHEMtopAndJumpXMEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEMtopAndJumpXMEventHandler.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEMtopAndJumpXMEventHandler\n+ 2 Context.kt\ncom/lazada/msg/ui/util/ContextKt\n+ 3 ParamsHelper.kt\ncom/lazada/msg/ui/component/messageflow/action/ParamsHelper\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,312:1\n16#2,8:313\n45#3,7:321\n18#3:328\n36#3,2:329\n19#3,2:331\n39#3,4:333\n21#3:337\n24#3:338\n36#3,2:339\n25#3,2:341\n39#3,4:343\n27#3:347\n30#3,13:348\n29#4:361\n*S KotlinDebug\n*F\n+ 1 AHEMtopAndJumpXMEventHandler.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEMtopAndJumpXMEventHandler\n*L\n137#1:313,8\n199#1:321,7\n206#1:328\n206#1:329,2\n206#1:331,2\n206#1:333,4\n206#1:337\n210#1:338\n210#1:339,2\n210#1:341,2\n210#1:343,4\n210#1:347\n215#1:348,13\n291#1:361\n*E\n"})
public final class AHEMtopAndJumpXMEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ACTION_TYPE_SHOW_INPUT_WINDOW = "jumpInputVC";

    @NotNull
    private static final String ACTION_TYPE_SHOW_TOAST = "showToast";
    public static final long AHE_EVENT_MTOPANDJUMPXM = 4098598265381606177L;

    @NotNull
    private static final Code DEFAULT_CODE = new Code("default");

    @NotNull
    public static final String HANDLER_NAME = "mtopAndJumpXM";

    @NotNull
    private static final String JS_BRIDGE_BIZ_DATA_KEY = "bizData";

    @NotNull
    private static final String JS_BRIDGE_MESSAGE_DATA_KEY = "messageData";

    @NotNull
    private static final String REQUEST_KEY_ACTION_CODE = "actionCode";

    @NotNull
    private static final String REQUEST_KEY_ACTION_PARAMS = "actionParams";

    @NotNull
    private static final String REQUEST_KEY_ACTION_TYPE = "actionType";

    @NotNull
    private static final String REQUEST_KEY_REVIEW_TEXT = "reviewText";

    @NotNull
    private static final String TAG = "MtopAndJumpXM";

    @Nullable
    private final String mTargetAccountId;

    public AHEMtopAndJumpXMEventHandler(@Nullable String str) {
        this.mTargetAccountId = str;
    }

    private final JSONObject createJsBridgeData(JSONObject messageData, JSONObject bizData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261643042")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-261643042", new Object[]{this, messageData, bizData});
        }
        JSONObject jSONObject = new JSONObject();
        if (messageData != null) {
            jSONObject.put(JS_BRIDGE_MESSAGE_DATA_KEY, messageData);
        }
        if (bizData != null) {
            jSONObject.put(JS_BRIDGE_BIZ_DATA_KEY, bizData);
        }
        return jSONObject;
    }

    private final boolean dispatchEvent(String actionType, Object[] args, Context context, MessageVO<?> messageVO, MessageDO<?> messageDO, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215461960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("215461960", new Object[]{this, actionType, args, context, messageVO, messageDO, runtimeContext})).booleanValue();
        }
        if (!i.a(actionType, ACTION_TYPE_SHOW_TOAST)) {
            return false;
        }
        Object objP = o.p(1, args);
        String str = objP instanceof String ? (String) objP : null;
        if (str != null && str.length() != 0) {
            if (context == null) {
                context = Env.getApplication();
            }
            ToastUtil.b(context, 0, str);
        }
        return true;
    }

    private final void jumpToUrl(Context context, Object[] args, MessageDO<?> messageDO, MessageVO<?> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082318956")) {
            iSurgeon.surgeon$dispatch("-2082318956", new Object[]{this, context, args, messageDO, messageVO});
            return;
        }
        Object objP = o.p(4, args);
        String str = objP instanceof String ? (String) objP : null;
        if (context == null || str == null || str.length() == 0) {
            return;
        }
        JSONObject jSONObjectD = c.d(o.p(5, args));
        Bundle bundle = new Bundle();
        if (jSONObjectD != null && !jSONObjectD.isEmpty()) {
            for (Map.Entry entry : jSONObjectD.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof String) {
                        bundle.putString((String) entry.getKey(), (String) value);
                    } else if (value instanceof Float) {
                        bundle.putFloat((String) entry.getKey(), ((Number) value).floatValue());
                    } else if (value instanceof Double) {
                        bundle.putDouble((String) entry.getKey(), ((Number) value).doubleValue());
                    } else if (value instanceof Short) {
                        bundle.putShort((String) entry.getKey(), ((Number) value).shortValue());
                    } else if (value instanceof Integer) {
                        bundle.putInt((String) entry.getKey(), ((Number) value).intValue());
                    } else if (value instanceof Long) {
                        bundle.putLong((String) entry.getKey(), ((Number) value).longValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean((String) entry.getKey(), ((Boolean) value).booleanValue());
                    } else {
                        bundle.putString((String) entry.getKey(), value.toString());
                    }
                }
            }
        }
        Uri uri = Uri.parse(str);
        i.e(uri, "parse(this)");
        Code code = messageDO != null ? messageDO.messageCode : null;
        if (code == null) {
            code = DEFAULT_CODE;
        }
        jumpWithInterceptorChain(context, v.a(uri, code), bundle);
    }

    private final void jumpWithInterceptorChain(Context context, Uri uri, Bundle extras) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544568303")) {
            iSurgeon.surgeon$dispatch("544568303", new Object[]{this, context, uri, extras});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        arrayList.add(new a());
        arrayList.add(new kn1.b());
        d.a aVar = new d.a();
        aVar.a = uri;
        aVar.b = extras;
        d dVarA = aVar.a();
        try {
            new kn1.c(arrayList, context, 0, dVarA).b(dVarA);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void putCommonActionParams(JSONObject actionMtopParams, MessageDO<?> messageDO) {
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617720621")) {
            iSurgeon.surgeon$dispatch("617720621", new Object[]{this, actionMtopParams, messageDO});
            return;
        }
        String str = this.mTargetAccountId;
        String id = (messageDO == null || (code = messageDO.messageCode) == null) ? null : code.getId();
        if (id != null && id.length() != 0) {
            actionMtopParams.put(RemoteMessageConst.MSGID, id);
        }
        if (str == null || str.length() == 0) {
            return;
        }
        actionMtopParams.put("targetAccountId", str);
    }

    private final void putCommonParams(Object mtopParams, MessageDO<?> messageDO) {
        Code code;
        Code code2;
        Code code3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274880337")) {
            iSurgeon.surgeon$dispatch("-274880337", new Object[]{this, mtopParams, messageDO});
            return;
        }
        String id = null;
        if (mtopParams instanceof va0.a) {
            va0.a aVar = (va0.a) mtopParams;
            String str = this.mTargetAccountId;
            if (messageDO != null && (code3 = messageDO.messageCode) != null) {
                id = code3.getId();
            }
            if (id != null && id.length() != 0) {
                aVar.putRequest(EventConstants.EVENT_KEY_MESSAGE_CODE, id);
            }
            if (str == null || str.length() == 0) {
                return;
            }
            aVar.putRequest("targetAccountId", str);
            return;
        }
        if (mtopParams instanceof Request) {
            Request request = (Request) mtopParams;
            String str2 = this.mTargetAccountId;
            if (messageDO != null && (code2 = messageDO.messageCode) != null) {
                id = code2.getId();
            }
            if (id != null && id.length() != 0) {
                request.addParam(EventConstants.EVENT_KEY_MESSAGE_CODE, id);
            }
            if (str2 == null || str2.length() == 0) {
                return;
            }
            request.addParam("targetAccountId", str2);
            return;
        }
        if (p.h(mtopParams)) {
            i.d(mtopParams, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            p.c(mtopParams);
            Map map = (Map) mtopParams;
            String str3 = this.mTargetAccountId;
            if (messageDO != null && (code = messageDO.messageCode) != null) {
                id = code.getId();
            }
            if (id != null && id.length() != 0) {
                map.put(EventConstants.EVENT_KEY_MESSAGE_CODE, id);
            }
            if (str3 == null || str3.length() == 0) {
                return;
            }
            map.put("targetAccountId", str3);
        }
    }

    private final void sendActionMtop(String actionType, Object[] args, MessageDO<?> messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692940872")) {
            iSurgeon.surgeon$dispatch("692940872", new Object[]{this, actionType, args, messageDO});
            return;
        }
        Object objP = o.p(1, args);
        String str = objP instanceof String ? (String) objP : null;
        if (str == null || str.length() == 0) {
            return;
        }
        Object objP2 = o.p(2, args);
        String str2 = objP2 instanceof String ? (String) objP2 : null;
        if (str2 == null) {
            str2 = "";
        }
        JSONObject jSONObjectD = c.d(o.p(3, args));
        if (jSONObjectD == null) {
            jSONObjectD = new JSONObject();
        }
        putCommonActionParams(jSONObjectD, messageDO);
        IBaseConnectionAdapter connection = ConnectionAdapterManager.instance().getConnection(1);
        if (connection != null) {
            wo1.a aVar = new wo1.a(str);
            aVar.addParam(REQUEST_KEY_ACTION_CODE, str2);
            aVar.addParam(REQUEST_KEY_ACTION_PARAMS, jSONObjectD.toString());
            aVar.addParam(REQUEST_KEY_ACTION_TYPE, actionType);
            putCommonParams(aVar, messageDO);
            connection.asyncRequest(aVar, new an1.a(null, null, null, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    public void handleEvent(@NotNull p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        Activity topActivity;
        String id;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580023586")) {
            iSurgeon.surgeon$dispatch("1580023586", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (Env.isDebug()) {
            i.e(Arrays.toString(args), "toString(this)");
        }
        MessageVO<?> messageVOB = c.b(runtimeContext);
        if (args == null || args.length == 0) {
            c.f(messageVOB, HANDLER_NAME, "args", "args is null");
            return;
        }
        Object obj = args[0];
        Context context = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            c.f(messageVOB, HANDLER_NAME, REQUEST_KEY_ACTION_TYPE, "actionType is null");
            return;
        }
        c.g(messageVOB, HANDLER_NAME, args);
        Context contextA = c.a(runtimeContext);
        Object obj2 = messageVOB != null ? messageVOB.tag : null;
        MessageDO<?> messageDO = obj2 instanceof MessageDO ? (MessageDO) obj2 : null;
        String str2 = str;
        if (dispatchEvent(str, args, contextA, messageVOB, messageDO, runtimeContext)) {
            return;
        }
        Boolean boolCastToBoolean = TypeUtils.castToBoolean(o.p(6, args));
        if (boolCastToBoolean != null ? boolCastToBoolean.booleanValue() : false) {
            JSONObject jSONObjectD = c.d(o.p(7, args));
            if (messageVOB != null) {
                MessageBus messageBusA = MessageBus.b.a();
                Code code = messageVOB.code;
                if (code == null || (id = code.getId()) == null) {
                    id = DEFAULT_CODE.getId();
                }
                i.e(id, "messageVO.code?.id ?: DEFAULT_CODE.id");
                messageBusA.d(id, createJsBridgeData(c.d(messageVOB.templateData), jSONObjectD).toString());
            } else {
                MessageBus messageBusA2 = MessageBus.b.a();
                String id2 = DEFAULT_CODE.getId();
                i.e(id2, "DEFAULT_CODE.id");
                AHERootView aHERootViewT = runtimeContext.T();
                messageBusA2.d(id2, createJsBridgeData(aHERootViewT != null ? aHERootViewT.getData() : null, jSONObjectD).toString());
            }
        }
        if (!str2.equals(ACTION_TYPE_SHOW_INPUT_WINDOW)) {
            if (str2.equals("mtop") || str2.equals(ActionType.MTOP_JUMP)) {
                sendActionMtop(str2, args, messageDO);
            }
            if (str2.equals(ActionType.JUMP) || str2.equals(ActionType.MTOP_JUMP)) {
                jumpToUrl(contextA, args, messageDO, messageVOB);
                return;
            }
            return;
        }
        InputModel inputModel = (InputModel) c.e(o.p(5, args));
        if (contextA != null) {
            do {
                if (contextA instanceof Activity) {
                    context = contextA;
                    break;
                }
                contextA = contextA instanceof ContextWrapper ? ((ContextWrapper) contextA).getBaseContext() : null;
            } while (contextA != null);
            topActivity = (Activity) context;
            if (topActivity == null) {
                topActivity = BaseApplication.getTopActivity();
            }
        } else {
            topActivity = BaseApplication.getTopActivity();
        }
        Activity activity = topActivity;
        if (inputModel == null || activity == null) {
            return;
        }
        HashMap<String, String> mapA = z.a(messageDO);
        i.e(mapA, "buildMsgCommonStatis(messageDO)");
        String str3 = this.mTargetAccountId;
        if (str3 == null) {
            str3 = "";
        }
        mapA.put("sellerId", str3);
        androidx.collection.a aVar = new androidx.collection.a();
        putCommonParams(aVar, messageDO);
        JSONObject jSONObjectD2 = c.d(o.p(3, args));
        if (jSONObjectD2 == null) {
            jSONObjectD2 = new JSONObject();
        }
        JSONObject jSONObject = jSONObjectD2;
        putCommonActionParams(jSONObject, messageDO);
        new ym1.a(activity, mapA, inputModel, aVar, jSONObject).show();
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12343584")) {
            iSurgeon.surgeon$dispatch("12343584", new Object[]{this, args, runtimeContext});
        } else {
            i.f(runtimeContext, "runtimeContext");
            super.prepareBindEventWithArgs(args, runtimeContext);
        }
    }
}
