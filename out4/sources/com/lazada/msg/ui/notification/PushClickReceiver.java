package com.lazada.msg.ui.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.jsbridge.api.c;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.facebook.m;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.lazada.msg.ui.util.h;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.platform.convert.SessionConverter;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import cp1.e;
import dp1.i;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PushClickReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;
        public final /* synthetic */ Intent b;

        public a(Context context, Intent intent) {
            this.a = context;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2122921881")) {
                iSurgeon.surgeon$dispatch("-2122921881", new Object[]{this});
                return;
            }
            try {
                PushClickReceiver.access$000(PushClickReceiver.this, this.a, this.b);
                e.a();
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public static void access$000(PushClickReceiver pushClickReceiver, Context context, Intent intent) {
        char c;
        String strSelectPushId;
        String strModeFor;
        String str;
        String strD;
        ConversationDO conversationDOConvert;
        CallContext callContextObtain;
        List sessionsWithCodeList;
        pushClickReceiver.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202591392")) {
            iSurgeon.surgeon$dispatch("-202591392", new Object[]{pushClickReceiver, context, intent});
            return;
        }
        Intent intentB = c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
        if (!km1.a.b().h()) {
            intentB.setAction("com.lazada.wireless.action.navigator.INTERNAL_NAVIGATION");
        }
        intentB.setPackage(context.getApplicationInfo().packageName);
        intentB.setFlags(335544320);
        HashMap map = new HashMap();
        map.put("fromCode", "push");
        intentB.putExtra("sendMessageExt", map);
        intentB.putExtra("conversationDO", intent.getSerializableExtra("conversationDO"));
        String stringExtra = intent.getStringExtra("key_notification_jump_url");
        int intExtra = intent.getIntExtra("accountType", -1);
        String stringExtra2 = intent.getStringExtra("accountId");
        if (TextUtils.isEmpty(stringExtra)) {
            intentB.putExtra("accountType", intExtra);
            intentB.putExtra("accountId", stringExtra2);
        }
        String stringExtra3 = intent.getStringExtra(EventConstants.EVENT_KEY_MESSAGE_CODE);
        String stringExtra4 = intent.getStringExtra("conversationId");
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        boolean zIsEnabled = SessionIdSwitch.isEnabled();
        if (zIsEnabled) {
            c = 3;
            strSelectPushId = SessionIdSyncDataFilter.selectPushId(identifier, stringExtra4, intent.getStringExtra("secConversationId"));
        } else {
            c = 3;
            strSelectPushId = stringExtra4;
        }
        if (zIsEnabled) {
            try {
                strModeFor = SessionIdSyncDataFilter.modeFor(identifier);
            } catch (Throwable unused) {
            }
        } else {
            strModeFor = "PLAIN";
        }
        SessionIdPolicy.Mode modeClassify = SessionIdFormat.classify(strSelectPushId);
        Object[] objArr = new Object[4];
        objArr[0] = "datasetMode";
        objArr[1] = strModeFor;
        objArr[2] = "selectedMode";
        objArr[c] = modeClassify;
        SessionIdDiagnostics.detail("push_click_select", "SELECTED", "通知点击按当前数据集选择会话 ID，接下来准备跳转参数", objArr);
        if (zIsEnabled && SessionIdSyncDataFilter.isManaged() && TextUtils.isEmpty(strSelectPushId)) {
            SessionIdDiagnostics.detail("push_click_route", "FALLBACK", "没有匹配当前链路的会话 ID，回退消息列表", new Object[0]);
            Nav.d(context).D(IAVFSCache.CACHE_KEY_NO_ENCRYPTION).z("https://msg.aliexpress.com/buyerMsgList.htm");
            return;
        }
        l.a("PushClickReceiver", m.c("handleClick() called with: msgId:", stringExtra3, ",conversationId:", stringExtra4), new Object[0]);
        intentB.putExtra(EventConstants.EVENT_KEY_MESSAGE_CODE, stringExtra3);
        intentB.putExtra("conversationId", stringExtra4);
        intentB.putExtra("sessionCode", intent.getSerializableExtra("sessionCode"));
        String str2 = strSelectPushId;
        if (TextUtils.equals(str2, stringExtra4)) {
            str = EventConstants.EVENT_KEY_MESSAGE_CODE;
            strD = stringExtra;
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1256652694")) {
                str = EventConstants.EVENT_KEY_MESSAGE_CODE;
                conversationDOConvert = (ConversationDO) iSurgeon2.surgeon$dispatch("-1256652694", new Object[]{pushClickReceiver, identifier, str2});
            } else {
                str = EventConstants.EVENT_KEY_MESSAGE_CODE;
                try {
                    SessionDatasource sessionDatasource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier);
                    if (sessionDatasource == null || (sessionsWithCodeList = sessionDatasource.getSessionsWithCodeList(Collections.singletonList(new Code(str2)), (callContextObtain = CallContext.obtain(identifier)))) == null || sessionsWithCodeList.isEmpty()) {
                        conversationDOConvert = null;
                    } else {
                        conversationDOConvert = SessionConverter.convert((Session) sessionsWithCodeList.get(0), callContextObtain);
                        String strF = h.f(conversationDOConvert);
                        if (TextUtils.isEmpty(strF)) {
                            conversationDOConvert = null;
                        } else {
                            conversationDOConvert.code = new Code(strF);
                        }
                    }
                } catch (Exception e) {
                    SessionIdDiagnostics.exception("push_click_session", e, false);
                }
            }
            intentB.removeExtra("conversationDO");
            intentB.putExtra("conversationId", str2);
            intentB.putExtra("sessionCode", new Code(str2));
            strD = h.d(conversationDOConvert);
            if (conversationDOConvert != null) {
                intentB.putExtra("conversationDO", conversationDOConvert);
            } else if (TextUtils.isEmpty(stringExtra2)) {
                SessionIdDiagnostics.record("push_click", "TARGET_UNAVAILABLE");
                Nav.d(context).D(IAVFSCache.CACHE_KEY_NO_ENCRYPTION).z("https://msg.aliexpress.com/buyerMsgList.htm");
                return;
            } else {
                intentB.putExtra("accountType", intExtra);
                intentB.putExtra("accountId", stringExtra2);
            }
            SessionIdDiagnostics.record("push_click", "SELECTED_CURRENT_MODE");
        }
        ((i) dp1.m.a().b(i.class)).d(intentB);
        SessionIdDiagnostics.detail("push_click_route", "START", "发起真实页面跳转，页面仍需检查初始化状态", new Object[]{"route", TextUtils.isEmpty(strD) ? "ACTIVITY" : "BUYER_URL"});
        if (TextUtils.isEmpty(strD)) {
            l.a("PushClickReceiver", android.taobao.windvane.embed.a.c("nav by startActivity,msgId:", stringExtra3), new Object[0]);
            context.startActivity(intentB);
        } else {
            l.a("PushClickReceiver", m.c("nav by buyerAppUrl,msgId:", stringExtra3, ",url:", strD), new Object[0]);
            Nav.d(context).D(335544320).C(intentB.getExtras()).z(strD);
        }
        if (ConfigManager.getInstance().getMessageUTTrackProvider() != null) {
            ConfigManager.getInstance().getMessageUTTrackProvider().onOpenPush(intent.getStringExtra(str), "Accs");
        }
    }

    public static Intent createIntent(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121703816")) {
            return (Intent) iSurgeon.surgeon$dispatch("-121703816", new Object[]{context});
        }
        Intent intent = new Intent();
        intent.setAction(context.getPackageName() + ".intent.action.msg_push_click");
        intent.setPackage(context.getPackageName());
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626248924")) {
            iSurgeon.surgeon$dispatch("-1626248924", new Object[]{this, context, intent});
            return;
        }
        l.c("PushClickReceiver", "onReceive() called with: context = [" + context + "], intent = [" + intent + "]", new Object[0]);
        if (intent == null) {
            return;
        }
        try {
            to1.e.b().c(new a(context, intent), "PushClickReceiver_msgId_" + intent.getStringExtra(EventConstants.EVENT_KEY_MESSAGE_CODE));
        } catch (RuntimeException e) {
            MessageLog.e("PushClickReceiver", e, new Object[0]);
        }
    }
}
