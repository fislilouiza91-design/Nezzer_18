package com.lazada.msg.ui.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.h0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImConversationDetailContainerFragment;
import com.aliexpress.module.view.im.q;
import com.aliexpress.module.view.im.u;
import com.huawei.hms.common.internal.RequestManager;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.lazada.msg.ui.component.emojirain.EmojiRainViewNew;
import com.lazada.msg.ui.component.inputpanel.InputPanelPresenter;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageInfo;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageRecorder;
import com.lazada.msg.ui.component.messageflow.message.ahe.SessionBriefInfo;
import com.lazada.msg.ui.component.messageflow.message.invisible.InvisibleMsgViewDelegate;
import com.lazada.msg.ui.data.model.CardType;
import com.lazada.msg.ui.data.model.MsgListInputParams;
import com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.SellerQuickReplyPanel;
import com.lazada.msg.ui.util.m0;
import com.lazada.msg.ui.util.n0;
import com.lazada.msg.ui.util.o0;
import com.taobao.analysis.v3.SpanField;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.sessionid.DigestChatSwitch;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.NetworkUtil;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter;
import com.taobao.message.opensdk.component.panel.MessageInputStateEnum;
import com.taobao.message.opensdk.component.panel.helper.ActionEventHelper;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.helper.PageBackDispatcher;
import com.taobao.message.opensdk.widget.listener.IEventHandler;
import com.taobao.message.platform.dataprovider.DefaultChatInfo;
import com.taobao.message.platform.dataprovider.IChatInfo;
import com.taobao.message.platform.task.action.data.SaveDraftData;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import com.taobao.message.uicommon.model.PageHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageListFragment extends Fragment implements IEventHandler, hp1.b, p, cn1.l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public String B;
    public boolean C;
    public String D;
    public String E;
    public boolean F;
    public LinearLayout G;
    public List<MessageDO> I;
    public ImConversationDetailContainerFragment.c J;
    public String K;

    @Nullable
    public String L;
    public String Q;
    public final AnonymousClass11 R;
    public MessagePanel a;
    public tm1.a b;
    public MessageFlowWidget c;
    public MessageFlowPresenter d;
    public bn1.j e;
    public bn1.f f;
    public ViewGroup g;

    @Nullable
    public ViewGroup h;
    public ViewGroup i;
    public View k;
    public EventListener l;
    public zm1.f m;
    public DefaultChatInfo n;
    public String o;
    public ConversationDO p;
    public Map<String, Object> q;
    public Handler r;
    public ke.e s;
    public zm1.e t;
    public zm1.h u;
    public d v;
    public q w;
    public final PageBackDispatcher j = new PageBackDispatcher();
    public final Object x = new Object();
    public int y = -1;
    public int z = 103;
    public ro1.h H = null;
    public final PageStageRecorder M = new PageStageRecorder();
    public final o0 N = new o0();
    public SessionBriefInfo O = null;
    public boolean P = true;

    public class a implements GetResultListener<ConversationDO, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Void r7) {
            Void r8 = r7;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1193488831")) {
                iSurgeon.surgeon$dispatch("1193488831", new Object[]{this, str, str2, r8});
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(ConversationDO conversationDO, Void r6) {
            ConversationDO conversationDO2 = conversationDO;
            Void r7 = r6;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1828269345")) {
                iSurgeon.surgeon$dispatch("1828269345", new Object[]{this, conversationDO2, r7});
                return;
            }
            MessageListFragment messageListFragment = MessageListFragment.this;
            EventListener eventListener = messageListFragment.l;
            if (eventListener != null) {
                eventListener.onEvent(new Event("on_get_conversation", conversationDO2));
            }
            String string = ValueUtil.getString(conversationDO2.localData, "localDraft");
            if (!TextUtils.isEmpty(string)) {
                messageListFragment.r.post(new e(this, string));
            }
            MessageFlowWidget messageFlowWidget = messageListFragment.c;
            if (messageFlowWidget != null) {
                messageFlowWidget.setConversation(conversationDO2);
            }
        }
    }

    public class b implements MessageQueue.IdleHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;

        public b(long j) {
            this.a = j;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1463341649")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1463341649", new Object[]{this})).booleanValue();
            }
            ImMonitorTrackUtil.trackIMSdkMessageUiInit(MsgKitTimeUtil.getCurrentTimeStamp() - this.a);
            return false;
        }
    }

    public class c implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Void r7) {
            Void r8 = r7;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "309741765")) {
                iSurgeon.surgeon$dispatch("309741765", new Object[]{this, str, str2, r8});
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(Code code, Void r6) {
            Code code2 = code;
            Void r7 = r6;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-292727405")) {
                iSurgeon.surgeon$dispatch("-292727405", new Object[]{this, code2, r7});
            } else {
                MessageListFragment messageListFragment = MessageListFragment.this;
                ((TreeEngine) Module.getInstance().get(TreeEngine.class, messageListFragment.o)).execute(Task.obtain(100003, code2, new SaveDraftData(messageListFragment.a.getInputText().toString().trim())), (TaskObserver) null, CallContext.obtain(messageListFragment.o));
            }
        }
    }

    public interface d {
        void a(List<MessageDO> list);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.lazada.msg.ui.fragment.MessageListFragment$11] */
    public MessageListFragment() {
        new BroadcastReceiver() { // from class: com.lazada.msg.ui.fragment.MessageListFragment.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-736180390")) {
                    iSurgeon.surgeon$dispatch("-736180390", new Object[]{this, context, intent});
                    return;
                }
                if (TextUtils.equals(intent.getAction(), "action_auto_input")) {
                    String stringExtra = intent.getStringExtra("input_text");
                    MessagePanel messagePanel = MessageListFragment.this.a;
                    if (messagePanel == null || messagePanel.getInputText() == null) {
                        return;
                    }
                    MessageListFragment.this.a.setInputText(((Object) MessageListFragment.this.a.getInputText()) + stringExtra);
                }
            }
        };
        this.R = new BroadcastReceiver() { // from class: com.lazada.msg.ui.fragment.MessageListFragment.11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                FragmentActivity activity;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1442376315")) {
                    iSurgeon.surgeon$dispatch("1442376315", new Object[]{this, context, intent});
                    return;
                }
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || (activity = MessageListFragment.this.getActivity()) == null) {
                    return;
                }
                if (!NetworkUtil.isNetworkAvailable(activity)) {
                    MessageListFragment messageListFragment = MessageListFragment.this;
                    messageListFragment.F2(messageListFragment.k);
                    return;
                }
                MessageListFragment messageListFragment2 = MessageListFragment.this;
                ViewGroup viewGroup = messageListFragment2.g;
                if (viewGroup == null || viewGroup.indexOfChild(messageListFragment2.k) <= -1) {
                    return;
                }
                MessageListFragment messageListFragment3 = MessageListFragment.this;
                messageListFragment3.d3(messageListFragment3.k);
            }
        };
    }

    @Override // cn1.l
    public final String D1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1880796217") ? (String) iSurgeon.surgeon$dispatch("1880796217", new Object[]{this}) : this.A;
    }

    public final void E2(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353692273")) {
            iSurgeon.surgeon$dispatch("1353692273", new Object[]{this, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-985183054")) {
            iSurgeon2.surgeon$dispatch("-985183054", new Object[]{this, view, -1});
            return;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            if (this.h.indexOfChild(view) > -1) {
                this.h.removeView(view);
            }
            this.h.addView(view, -1 > this.h.getChildCount() ? this.h.getChildCount() : -1);
        }
        MessageFlowWidget messageFlowWidget = this.c;
        if (messageFlowWidget != null) {
            messageFlowWidget.post(new g((u) this));
        }
    }

    public final void F2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716014157")) {
            iSurgeon.surgeon$dispatch("1716014157", new Object[]{this, view, 0});
            return;
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup != null && view != null) {
            viewGroup.setVisibility(0);
            if (this.g.indexOfChild(view) > -1) {
                this.g.removeView(view);
            }
            this.g.addView(view, 0);
        }
        MessageFlowWidget messageFlowWidget = this.c;
        if (messageFlowWidget != null) {
            messageFlowWidget.post(new f(this));
        }
    }

    public final void G2(MessagePresenter messagePresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261259085")) {
            iSurgeon.surgeon$dispatch("-1261259085", new Object[]{this, messagePresenter});
        } else {
            this.d.addMessagePresenter(messagePresenter);
        }
    }

    @Override // hp1.b
    public final void H(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247254093")) {
            iSurgeon.surgeon$dispatch("-1247254093", new Object[]{this, arrayList});
            return;
        }
        if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.A)) {
            SessionIdDiagnostics.record("digest_send", "TARGET_NOT_READY");
            return;
        }
        if (this.y < 0 || TextUtils.isEmpty(this.A)) {
            if (Env.isDebug()) {
                throw new IllegalStateException("mConversationDO.target is null");
            }
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MessageDO messageDO = (MessageDO) it.next();
            if (mn1.a.g().h(com.lazada.msg.ui.component.messageflow.message.ahe.k.a(messageDO.getCardType())) != null) {
                messageDO.layoutData.put("dxCard", messageDO.getCardType());
            }
        }
        J2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-936129744")) {
            iSurgeon2.surgeon$dispatch("-936129744", new Object[]{this});
        } else {
            try {
                List<MessageDO> list = this.I;
                if (list != null) {
                    for (MessageDO messageDO2 : list) {
                        messageDO2.extendData = this.q;
                        messageDO2.senderAccountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(this.o);
                        messageDO2.senderId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.o);
                        messageDO2.receiverAccountType = this.y;
                        messageDO2.receiverId = this.A;
                        MessageLog.d("MessageListFragment", "sendPendingMessage messageDO=" + messageDO2.toString() + "  senderAccountType=" + messageDO2.senderAccountType + " senderId=" + messageDO2.senderId);
                    }
                    this.m.sendMessage(this.I, 0);
                    ImConversationDetailContainerFragment.c cVar = this.J;
                    if (cVar != null) {
                        cVar.a(this.I);
                    }
                    this.I = null;
                }
            } catch (Exception e) {
                MessageLog.e("MessageListFragment", e, new Object[0]);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            MessageDO messageDO3 = (MessageDO) it2.next();
            Map<String, String> map = messageDO3.extendData;
            if (map != null) {
                Map<String, Object> map2 = this.q;
                if (map2 != null) {
                    map.putAll(map2);
                }
            } else if (this.q != null) {
                messageDO3.extendData = new HashMap(this.q);
            }
            if (this.P) {
                if (!TextUtils.isEmpty(this.Q)) {
                    if (messageDO3.extendData == null) {
                        messageDO3.extendData = new HashMap();
                    }
                    messageDO3.extendData.put("actionContext", this.Q);
                    this.Q = null;
                }
                this.P = false;
            }
            messageDO3.senderAccountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(this.o);
            messageDO3.senderId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.o);
            messageDO3.receiverAccountType = this.y;
            messageDO3.receiverId = this.A;
            MessageLog.d("MessageListFragment", "onSendMessage messageDOs=" + messageDO3.toString() + "  senderAccountType=" + messageDO3.senderAccountType + " senderId=" + messageDO3.senderId);
        }
        this.m.sendMessage(arrayList, 0);
        try {
            if (this.v != null) {
                synchronized (this.x) {
                    try {
                        d dVar = this.v;
                        if (dVar != null) {
                            dVar.a(arrayList);
                            this.v = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception e2) {
            MessageLog.e("MessageListFragment", e2, new Object[0]);
        }
    }

    public final boolean H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036824603")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1036824603", new Object[]{this})).booleanValue();
        }
        bn1.j jVar = this.e;
        if (jVar != null) {
            return true ^ jVar.f();
        }
        return true;
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950127887")) {
            iSurgeon.surgeon$dispatch("1950127887", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1205662623")) {
            iSurgeon2.surgeon$dispatch("-1205662623", new Object[]{this});
        } else {
            this.w = null;
        }
        this.I = null;
        this.J = null;
        this.Q = null;
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123004215")) {
            iSurgeon.surgeon$dispatch("-123004215", new Object[]{this});
            return;
        }
        try {
            q qVar = this.w;
            if (qVar != null) {
                qVar.run();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1205662623")) {
            iSurgeon2.surgeon$dispatch("-1205662623", new Object[]{this});
        } else {
            this.w = null;
        }
    }

    @NonNull
    public final Map<String, String> K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853590681")) {
            return (Map) iSurgeon.surgeon$dispatch("853590681", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("isByUrl", String.valueOf(this.C));
        map.put("mAccountType", String.valueOf(this.y));
        map.put("mSeesionType", String.valueOf(this.z));
        map.put("mAccountId", String.valueOf(this.A));
        map.put("mIdentifier", String.valueOf(this.o));
        return map;
    }

    @Nullable
    public final String L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1813637168") ? (String) iSurgeon.surgeon$dispatch("1813637168", new Object[]{this}) : this.L;
    }

    @Nullable
    public final IChatInfo M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420431811") ? (IChatInfo) iSurgeon.surgeon$dispatch("1420431811", new Object[]{this}) : this.n;
    }

    @Nullable
    public final ConversationDO N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "989079081") ? (ConversationDO) iSurgeon.surgeon$dispatch("989079081", new Object[]{this}) : this.p;
    }

    public final EventListener O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1180802291") ? (EventListener) iSurgeon.surgeon$dispatch("-1180802291", new Object[]{this}) : this.l;
    }

    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483381387") ? (String) iSurgeon.surgeon$dispatch("1483381387", new Object[]{this}) : this.E;
    }

    public final String Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1100629821") ? (String) iSurgeon.surgeon$dispatch("1100629821", new Object[]{this}) : this.o;
    }

    public final bn1.j R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1121130411") ? (bn1.j) iSurgeon.surgeon$dispatch("1121130411", new Object[]{this}) : this.e;
    }

    public final MessageFlowPresenter S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-300095733") ? (MessageFlowPresenter) iSurgeon.surgeon$dispatch("-300095733", new Object[]{this}) : this.d;
    }

    public final MessageFlowWidget T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1996710226") ? (MessageFlowWidget) iSurgeon.surgeon$dispatch("-1996710226", new Object[]{this}) : this.c;
    }

    public final tm1.a U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1432541861") ? (tm1.a) iSurgeon.surgeon$dispatch("-1432541861", new Object[]{this}) : this.b;
    }

    public final MessagePanel V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557613744") ? (MessagePanel) iSurgeon.surgeon$dispatch("1557613744", new Object[]{this}) : this.a;
    }

    public final PageBackDispatcher W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042838190") ? (PageBackDispatcher) iSurgeon.surgeon$dispatch("-1042838190", new Object[]{this}) : this.j;
    }

    public final int X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "215987579") ? ((Integer) iSurgeon.surgeon$dispatch("215987579", new Object[]{this})).intValue() : this.y;
    }

    public final void Y2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570343888")) {
            iSurgeon.surgeon$dispatch("-1570343888", new Object[]{this, str});
            return;
        }
        PageHandler pageHandler = getActivity() instanceof PageHandler ? (PageHandler) getActivity() : null;
        tn1.a aVar = new tn1.a();
        aVar.a = pageHandler;
        aVar.c = str;
        zm1.h hVar = this.u;
        tn1.b bVar = new tn1.b();
        bVar.a = hVar;
        aVar.addListener(bVar);
        G2(bVar);
        Z2("bubble_error", aVar);
        InvisibleMsgViewDelegate invisibleMsgViewDelegate = new InvisibleMsgViewDelegate();
        invisibleMsgViewDelegate.a = -1;
        Z2("invisible", invisibleMsgViewDelegate);
        go1.d dVar = new go1.d(getActivity() instanceof PageHandler ? (PageHandler) getActivity() : null, str);
        dVar.d(this.A);
        zm1.h hVar2 = this.u;
        go1.c cVar = new go1.c();
        cVar.a = hVar2;
        cVar.b(this.A);
        dVar.addListener(cVar);
        G2(cVar);
        Z2(String.valueOf(1), dVar);
        un1.b bVar2 = new un1.b();
        bVar2.c = str;
        zm1.h hVar3 = this.u;
        un1.a aVar2 = new un1.a();
        aVar2.a = hVar3;
        bVar2.addListener(aVar2);
        G2(aVar2);
        Z2(String.valueOf(4), bVar2);
        Z2(String.valueOf(2), new fo1.b(getActivity() instanceof PageHandler ? (PageHandler) getActivity() : null, str, this.b, this));
        String str2 = this.o;
        zm1.h hVar4 = this.u;
        wn1.a aVar3 = new wn1.a();
        aVar3.a = str2;
        aVar3.b = hVar4;
        wn1.b bVar3 = new wn1.b();
        bVar3.c = str;
        bVar3.addListener(aVar3);
        G2(aVar3);
        Z2(String.valueOf(3), bVar3);
        co1.b bVar4 = new co1.b();
        bVar4.c = false;
        bVar4.d = new SparseIntArray();
        bVar4.e = new SparseIntArray();
        bVar4.f = str;
        zm1.h hVar5 = this.u;
        co1.a aVar4 = new co1.a();
        aVar4.a = hVar5;
        bVar4.addListener(aVar4);
        bVar4.addListener(this.t);
        G2(aVar4);
        io1.a aVar5 = new io1.a(getActivity(), this.u);
        io1.b bVar5 = new io1.b();
        bVar5.c = str;
        bVar5.addListener(aVar5);
        G2(aVar5);
        Z2(String.valueOf(5), bVar5);
        this.c.registerMsgViewDelegate(String.valueOf(10004), bVar4);
        vn1.b bVar6 = new vn1.b(str);
        vn1.a aVar6 = new vn1.a(this.u);
        bVar6.addListener(aVar6);
        bVar6.addListener(this.t);
        G2(aVar6);
        this.c.registerMsgViewDelegate(String.valueOf(10007), bVar6);
        do1.b bVar7 = new do1.b(str);
        do1.a aVar7 = new do1.a(this.u);
        bVar7.addListener(aVar7);
        bVar7.addListener(this.t);
        G2(aVar7);
        this.c.registerMsgViewDelegate(String.valueOf(10008), bVar7);
        ho1.d dVar2 = new ho1.d(str);
        ho1.c cVar2 = new ho1.c(this.u);
        dVar2.addListener(cVar2);
        dVar2.addListener(this.t);
        G2(cVar2);
        this.c.registerMsgViewDelegate(String.valueOf(10011), dVar2);
        zn1.b bVar8 = new zn1.b(str);
        zn1.a aVar8 = new zn1.a(this.u);
        bVar8.addListener(aVar8);
        bVar8.addListener(this.t);
        G2(aVar8);
        this.c.registerMsgViewDelegate(String.valueOf(CardType.SINGLE_GOOD), bVar8);
        if (!Env.isSeller()) {
            lo1.b bVar9 = new lo1.b(str);
            lo1.a aVar9 = new lo1.a(this.u);
            bVar9.addListener(aVar9);
            bVar9.addListener(this.t);
            G2(aVar9);
            this.c.registerMsgViewDelegate(String.valueOf(10009), bVar9);
            if (km1.a.b().i()) {
                String str3 = this.A;
                hn1.a aVar10 = new hn1.a(str);
                aVar10.d = str3;
                sn1.a aVar11 = new sn1.a(this.u);
                aVar10.addListener(aVar11);
                aVar10.addListener(this.t);
                G2(aVar11);
                this.c.registerMsgViewDelegate(String.valueOf(10010), aVar10);
            } else {
                sn1.b bVar10 = new sn1.b(str);
                sn1.a aVar12 = new sn1.a(this.u);
                bVar10.addListener(aVar12);
                bVar10.addListener(this.t);
                G2(aVar12);
                this.c.registerMsgViewDelegate(String.valueOf(10010), bVar10);
            }
        }
        yn1.b bVar11 = new yn1.b(str);
        yn1.a aVar13 = new yn1.a(this.u);
        bVar11.addListener(aVar13);
        bVar11.addListener(this.t);
        G2(aVar13);
        this.c.registerMsgViewDelegate(String.valueOf(10020), bVar11);
        eo1.c cVar3 = new eo1.c(str);
        eo1.a aVar14 = new eo1.a(this.u);
        cVar3.addListener(aVar14);
        cVar3.addListener(this.t);
        G2(aVar14);
        this.c.registerMsgViewDelegate(String.valueOf(10021), cVar3);
        xn1.b bVar12 = new xn1.b(str);
        xn1.a aVar15 = new xn1.a(this.u);
        bVar12.addListener(aVar15);
        bVar12.addListener(this.t);
        G2(aVar15);
        this.c.registerMsgViewDelegate(String.valueOf(RequestManager.NOTIFY_CONNECT_FAILED), bVar12);
        jo1.a aVar16 = new jo1.a(str);
        jo1.b bVar13 = new jo1.b(this.u);
        aVar16.addListener(bVar13);
        aVar16.addListener(this.t);
        G2(bVar13);
        this.c.registerMsgViewDelegate(String.valueOf(AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR), aVar16);
        ao1.b bVar14 = new ao1.b(str);
        ao1.c cVar4 = new ao1.c(this.u);
        bVar14.addListener(cVar4);
        bVar14.addListener(this.t);
        G2(cVar4);
        this.c.registerMsgViewDelegate(String.valueOf(CardType.MULTI_GOODS), bVar14);
        ho1.a aVar17 = new ho1.a(str);
        ho1.c cVar5 = new ho1.c(this.u);
        aVar17.addListener(cVar5);
        aVar17.addListener(this.t);
        G2(cVar5);
        this.c.registerMsgViewDelegate(String.valueOf(CardType.URGE_PAY), aVar17);
        bo1.a aVar18 = new bo1.a(str);
        bo1.b bVar15 = new bo1.b(this.u);
        aVar18.addListener(bVar15);
        aVar18.addListener(this.t);
        G2(bVar15);
        this.c.registerMsgViewDelegate(String.valueOf(10022), aVar18);
        ko1.b bVar16 = new ko1.b(str);
        ko1.a aVar19 = new ko1.a(this.u);
        bVar16.addListener(aVar19);
        bVar16.addListener(this.t);
        G2(aVar19);
        this.c.registerMsgViewDelegate(String.valueOf(10023), bVar16);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1231122049")) {
            iSurgeon2.surgeon$dispatch("1231122049", new Object[]{this, str});
        } else {
            SessionBriefInfo sessionBriefInfo = this.O;
            FragmentActivity activity = getActivity();
            com.lazada.msg.ui.component.messageflow.message.ahe.d dVar3 = new com.lazada.msg.ui.component.messageflow.message.ahe.d(str, sessionBriefInfo, activity instanceof com.lazada.msg.ui.component.messageflow.message.ahe.h ? (com.lazada.msg.ui.component.messageflow.message.ahe.h) activity : null);
            this.c.registerMsgViewDelegate(String.valueOf(10000001), dVar3);
            dVar3.addListener(this.t);
            to1.a.d(getActivity(), this.t);
            dVar3.addListener(new com.lazada.msg.ui.component.messageflow.message.ahe.e(this.u));
        }
        PageStageRecorder pageStageRecorder = this.M;
        pageStageRecorder.recordPageInitEnd();
        pageStageRecorder.recordLoadDataStart();
        this.d.start();
        this.n.getConversationDO(new a());
    }

    public final void Z2(String str, MsgViewDelegate msgViewDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641531022")) {
            iSurgeon.surgeon$dispatch("641531022", new Object[]{this, str, msgViewDelegate});
        } else {
            this.c.registerMsgViewDelegate(str, msgViewDelegate);
            msgViewDelegate.addListener(this.t);
        }
    }

    public final void a3(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810109257")) {
            iSurgeon.surgeon$dispatch("810109257", new Object[]{this, view});
            return;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.removeView(view);
            if (this.h.getChildCount() == 0) {
                this.h.setVisibility(8);
            }
        }
    }

    public final void b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725275950")) {
            iSurgeon.surgeon$dispatch("1725275950", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.h.setVisibility(8);
        }
    }

    public final void c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350642871")) {
            iSurgeon.surgeon$dispatch("350642871", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.g.setVisibility(8);
        }
    }

    public final void d3(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010731707")) {
            iSurgeon.surgeon$dispatch("2010731707", new Object[]{this, view});
            return;
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup == null || view == null) {
            return;
        }
        viewGroup.removeView(view);
        if (this.g.getChildCount() == 0) {
            this.g.setVisibility(8);
        }
    }

    public final void e3(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472796455")) {
            iSurgeon.surgeon$dispatch("1472796455", new Object[]{this, exc});
        } else {
            SessionIdDiagnostics.exception("digest_ui", exc, false);
        }
    }

    public final void f3(MessageDO messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091813980")) {
            iSurgeon.surgeon$dispatch("2091813980", new Object[]{this, messageDO});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageDO);
        H(arrayList);
    }

    public final void g3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462391771")) {
            iSurgeon.surgeon$dispatch("462391771", new Object[]{this, str});
        } else {
            this.Q = str;
        }
    }

    public final void h3(q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147608436")) {
            iSurgeon.surgeon$dispatch("147608436", new Object[]{this, qVar});
        } else {
            this.w = qVar;
        }
    }

    @Override // com.lazada.msg.ui.fragment.p
    public void i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965535320")) {
            iSurgeon.surgeon$dispatch("-1965535320", new Object[]{this});
        }
    }

    public final void i3(List list, ImConversationDetailContainerFragment.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176412619")) {
            iSurgeon.surgeon$dispatch("-176412619", new Object[]{this, list, cVar});
        } else {
            this.I = list;
            this.J = cVar;
        }
    }

    public final void j3(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808945220")) {
            iSurgeon.surgeon$dispatch("-1808945220", new Object[]{this, dVar});
        } else {
            this.v = dVar;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443081530")) {
            iSurgeon.surgeon$dispatch("1443081530", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        if (i == 1 && i2 == -1) {
            this.b.f();
        } else if (i == 3 && i2 == -1) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("quickreply_item_clicked_value");
                if (!TextUtils.isEmpty(stringExtra)) {
                    String string = this.a.getInputPanel().getInputText().toString();
                    if (!TextUtils.isEmpty(string)) {
                        stringExtra = android.taobao.windvane.jsbridge.api.d.b(string, stringExtra);
                    }
                    this.a.getInputPanel().setInputText(stringExtra);
                    this.a.getInputPanel().showSoftInputFromWindow(getActivity());
                }
            }
        } else if (i == 4) {
            ep1.e.b().e(null, false);
        }
        this.j.dispatch(i, i2, intent);
    }

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942305465")) {
            iSurgeon.surgeon$dispatch("-942305465", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        MessageLog.d("MessageListFragment", "onCreate");
        this.f = new bn1.f(this);
        MsgListInputParams msgListInputParams = (MsgListInputParams) getArguments().getSerializable("key_msg_list_input_params");
        this.C = msgListInputParams.isByUrl();
        this.o = msgListInputParams.getIdentifier();
        this.E = msgListInputParams.getFromCode();
        this.K = msgListInputParams.getOutterDraft();
        this.L = msgListInputParams.getBizContext();
        this.q = msgListInputParams.getExt();
        this.D = msgListInputParams.getLocateMessageId();
        this.A = msgListInputParams.getTargetAccountId();
        this.y = msgListInputParams.getTargetAccountType();
        this.z = msgListInputParams.getSessionType();
        this.p = msgListInputParams.getConversationDO();
        this.B = null;
        if (DigestChatSwitch.isEnabled()) {
            String digest = msgListInputParams.getDigest();
            if (!TextUtils.isEmpty(digest)) {
                this.B = digest;
            }
        }
        if ((this.y == -1 || (TextUtils.isEmpty(this.A) && TextUtils.isEmpty(this.B))) && Env.isDebug()) {
            throw new IllegalStateException("receiverAccountType = " + this.y + "; receivierId = " + this.A);
        }
        PageStageInfo pageStageInfo = msgListInputParams.getPageStageInfo();
        if (pageStageInfo != null) {
            Long lValueOf = Long.valueOf(pageStageInfo.getOccurMs());
            PageStageRecorder pageStageRecorder = this.M;
            pageStageRecorder.recordPageAppear(lValueOf);
            pageStageRecorder.updatePageInitStart(Long.valueOf(pageStageInfo.getOccurMs()));
        }
        this.r = new Handler(Looper.getMainLooper());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-93415497")) {
            iSurgeon2.surgeon$dispatch("-93415497", new Object[]{this});
        } else {
            getActivity().registerReceiver(this.R, androidx.appcompat.app.p.a("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        com.lazada.msg.ui.component.emojirain.c.b().c();
        this.O = new SessionBriefInfo(this.A, this.y, this.z, com.lazada.msg.ui.util.h.f(this.p));
        if (Env.isSeller()) {
            return;
        }
        ExpressionManager.getInstance().initExpressionTabs(com.lazada.msg.ui.util.e.f(), com.lazada.msg.ui.util.e.c());
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800984029")) {
            return (View) iSurgeon.surgeon$dispatch("1800984029", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        Looper.myQueue().addIdleHandler(new b(MsgKitTimeUtil.getCurrentTimeStamp()));
        return layoutInflater.inflate(2131559387, viewGroup, false);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756994631")) {
            iSurgeon.surgeon$dispatch("1756994631", new Object[]{this});
            return;
        }
        super.onDestroy();
        MessageLog.d("MessageListFragment", "onDestroy");
        bn1.f fVar = this.f;
        if (fVar != null) {
            fVar.b();
            this.f = null;
        }
        try {
            getActivity().unregisterReceiver(this.R);
        } catch (Exception unused) {
        }
        MessageFlowWidget messageFlowWidget = this.c;
        if (messageFlowWidget != null) {
            messageFlowWidget.destory();
        }
        this.j.removeAll();
        MessageFlowPresenter messageFlowPresenter = this.d;
        if (messageFlowPresenter != null) {
            messageFlowPresenter.destroy();
        }
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300744094")) {
            iSurgeon.surgeon$dispatch("-300744094", new Object[]{this});
            return;
        }
        super.onDestroyView();
        tm1.a aVar = this.b;
        if (aVar != null) {
            aVar.stop();
        }
        bn1.j jVar = this.e;
        if (jVar != null) {
            jVar.stop();
            this.e.j();
        }
        MessageFlowPresenter messageFlowPresenter = this.d;
        if (messageFlowPresenter != null) {
            messageFlowPresenter.getClass();
            tr1.a.b(messageFlowPresenter);
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326051893")) {
            iSurgeon.surgeon$dispatch("-326051893", new Object[]{this});
            return;
        }
        PageStageRecorder pageStageRecorder = this.M;
        pageStageRecorder.markRecordFinish();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1014454512")) {
            iSurgeon2.surgeon$dispatch("-1014454512", new Object[]{this});
        } else {
            HashMap map = new HashMap();
            map.put("renderType", "ahe");
            pageStageRecorder.report("Page_ChatDetail", map);
        }
        super.onPause();
        this.a.hideBottomViewExcept(MessageInputStateEnum.VIEW_NONE);
        n0.b().c();
        n0.b().a();
        this.N.c();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130112412")) {
            iSurgeon.surgeon$dispatch("130112412", new Object[]{this});
        } else {
            super.onResume();
            MessageLog.d("MessageListFragment", "onResume");
        }
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273425241")) {
            iSurgeon.surgeon$dispatch("-273425241", new Object[]{this});
            return;
        }
        super.onStop();
        MessageLog.d("MessageListFragment", "onStop");
        this.n.getNodeCode(new c());
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0323  */
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        FragmentActivity activity;
        boolean zBooleanValue;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281695584")) {
            iSurgeon.surgeon$dispatch("281695584", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1759061898")) {
            iSurgeon2.surgeon$dispatch("-1759061898", new Object[]{this});
        } else if (this instanceof ke.e) {
            this.s = (ke.e) this;
        } else {
            ke.e parentFragment = getParentFragment();
            if (parentFragment == null) {
                ke.e activity2 = getActivity();
                if (activity2 instanceof ke.e) {
                    this.s = activity2;
                }
            } else if (parentFragment instanceof ke.e) {
                this.s = parentFragment;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1204156449")) {
            iSurgeon3.surgeon$dispatch("-1204156449", new Object[]{this, view});
        } else {
            this.g = (ViewGroup) view.findViewById(2131365090);
            this.h = (ViewGroup) view.findViewById(2131365089);
            this.i = (ViewGroup) view.findViewById(2131365096);
            MessageFlowWidget messageFlowWidget = (MessageFlowWidget) view.findViewById(2131365086);
            this.c = messageFlowWidget;
            messageFlowWidget.initView(this, this.A, this.N, this.M);
            MessagePanel messagePanel = (MessagePanel) view.findViewById(2131365088);
            this.a = messagePanel;
            messagePanel.setOuterEventListener(this.l);
            this.a.setAccountId(this.A);
            this.a.setFromCode(this.E);
            this.a.setSessionType(this.z);
            this.a.setIdentifier(this.o);
            this.a.setPageHandler(getActivity() instanceof PageHandler ? (PageHandler) getActivity() : null);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(2131365097);
            this.G = linearLayout;
            linearLayout.setVisibility(8);
            this.c.setShowLoadingView(true);
            this.c.setEmojiRainView((EmojiRainViewNew) view.findViewById(2131363235));
            this.c.setConversation(this.p);
            int iH = ((gn1.f) dp1.m.a().b(gn1.f.class)).h(getContext());
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-511977983")) {
                iSurgeon4.surgeon$dispatch("-511977983", new Object[]{this, Integer.valueOf(iH)});
            } else if (iH != 0 && (activity = getActivity()) != null) {
                h0.c(iH, activity.getWindow());
            }
            Context context = getContext();
            String str = this.A;
            MessageFlowWidget messageFlowWidget2 = this.c;
            MessagePanel messagePanel2 = this.a;
            tm1.a aVar = new tm1.a();
            aVar.d = new ActionEventHelper();
            aVar.j = context;
            aVar.i = str;
            aVar.h = messageFlowWidget2;
            aVar.a = messagePanel2;
            messagePanel2.setEventListener(aVar);
            aVar.g = this;
            aVar.h = messageFlowWidget2;
            com.lazada.msg.ui.component.inputpanel.e inputPanel = messagePanel2.getInputPanel();
            InputPanelPresenter inputPanelPresenter = new InputPanelPresenter();
            inputPanelPresenter.a = new ArrayList();
            inputPanelPresenter.b = true;
            inputPanelPresenter.c = inputPanel;
            aVar.b = inputPanelPresenter;
            if (messagePanel2.isShowTranslationView()) {
                com.lazada.msg.ui.component.translationpanel.q translationPanel = messagePanel2.getTranslationPanel();
                com.lazada.msg.ui.component.translationpanel.h hVar = new com.lazada.msg.ui.component.translationpanel.h();
                hVar.a = translationPanel;
                aVar.c = hVar;
                inputPanelPresenter.a(hVar);
            }
            SellerQuickReplyPanel sellerQuickReplyPanel = messagePanel2.getSellerQuickReplyPanel();
            gp1.h hVar2 = new gp1.h();
            hVar2.a = sellerQuickReplyPanel;
            inputPanelPresenter.a(hVar2);
            aVar.l = new ArrayList<>();
            this.b = aVar;
            aVar.start();
            this.k = LayoutInflater.from(getActivity()).inflate(2131558924, (ViewGroup) null);
            this.b.n(new h(this));
            if (this.C) {
                this.n = new DefaultChatInfo(this.y, this.A, this.z, this.B, this.o);
            } else {
                this.n = new DefaultChatInfo(this.p.code, this.o);
            }
            zm1.f fVar = new zm1.f(this.o, this.n);
            this.m = fVar;
            EventListener messageFlowPresenter = new MessageFlowPresenter(this.c, fVar, this.D, this.o, this.M);
            this.d = messageFlowPresenter;
            this.c.setEventListener(messageFlowPresenter);
            this.d.setEventListener(this.l);
            FragmentActivity activity3 = getActivity();
            zm1.f fVar2 = this.m;
            MessageFlowWidget messageFlowWidget3 = this.c;
            zm1.e eVar = new zm1.e();
            eVar.f = new HashSet();
            eVar.a = activity3;
            eVar.b = fVar2;
            eVar.c = messageFlowWidget3;
            eVar.e = this;
            this.t = eVar;
            EventListener eventListener = this.l;
            if (eventListener != null) {
                eVar.b(eventListener);
            }
            this.b.m(this.d);
            this.b.l(this.o);
            bn1.j jVar = this.e;
            if (jVar != null) {
                jVar.stop();
                this.e.j();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "305119581")) {
                iSurgeon5.surgeon$dispatch("305119581", new Object[]{this});
            } else {
                bn1.j jVar2 = new bn1.j(this.m, this, this.f);
                this.e = jVar2;
                jVar2.g(CMDMessageContent.CMD_TYPE_REFRESH_TOP_BAR, new cn1.j(this));
                this.e.g(CMDMessageContent.CMD_TYPE_REFRESH_TOP_FLOAT, new cn1.k(this, this.i, this.l));
                this.e.g(CMDMessageContent.CMD_TYPE_OPEN_URL, new cn1.d(this));
                this.e.g(CMDMessageContent.CMD_TYPE_REFRESH_QUICK_REPLY, new cn1.i(this.a));
                this.e.g(CMDMessageContent.CMD_TYPE_REFRESH_PLUS_ACTION, new cn1.h(this.b));
                this.e.g(CMDMessageContent.CMD_TYPE_OTHER_ENTER, new cn1.g(this));
                this.e.g(CMDMessageContent.CMD_TYPE_BURN_UPDATE, new cn1.b(this.c));
            }
            this.e.start();
            FragmentActivity activity4 = getActivity();
            zm1.f fVar3 = this.m;
            zm1.e eVar2 = this.t;
            zm1.h hVar3 = new zm1.h();
            hVar3.a = activity4;
            hVar3.b = fVar3;
            hVar3.c = eVar2;
            this.u = hVar3;
            this.c.setOnTouchListener(new i(this));
            ConversationDO conversationDO = this.p;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon6, "1140616522")) {
                if (conversationDO != null && (map = conversationDO.extendData) != null) {
                    String str2 = map.get("account");
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            String strOptString = new JSONObject(str2).optString("data");
                            if (!TextUtils.isEmpty(strOptString)) {
                                String strOptString2 = new JSONObject(strOptString).optString(SpanField.TAGS);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    JSONArray jSONArray = new JSONArray(strOptString2);
                                    int i = 0;
                                    while (true) {
                                        if (i < jSONArray.length()) {
                                            String string = jSONArray.getString(i);
                                            if (!TextUtils.isEmpty(string) && "lzdMall".equals(string)) {
                                                zBooleanValue = true;
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        zBooleanValue = false;
                        break;
                    }
                    zBooleanValue = false;
                    break;
                }
                zBooleanValue = false;
                break;
            }
            zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("1140616522", new Object[]{this, conversationDO})).booleanValue();
            if (zBooleanValue) {
                this.c.setLzdMallBg();
                Y2("lzdMall");
                MessagePanel messagePanel3 = this.a;
                if (messagePanel3 != null) {
                    messagePanel3.getInputPanel().showLzdMallTheme();
                }
            } else {
                Y2("");
            }
            this.n.getNodeCode(new k(this));
            this.n.getConversationDO(new n(this));
        }
        if (!NetworkUtil.isNetworkAvailable(getActivity())) {
            F2(this.k);
        }
        EventListener eventListener2 = this.l;
        if (eventListener2 != null) {
            eventListener2.onEvent(new Event("component_ready"));
        }
        if (km1.a.b().g() && this.a.isShowTranslationView()) {
            if (m0.f() || !m0.i()) {
                if (this.a.isShowTranslationView() && this.a.getTranslationPanel() != null) {
                    this.a.getTranslationPanel().hideTranslationPanel(true);
                }
                ro1.h hVar4 = new ro1.h();
                hVar4.e = false;
                this.H = hVar4;
                hVar4.f(this.c, this.a, this.G);
                this.H.g(getActivity());
            } else if (this.a.getTranslationPanel() != null) {
                this.a.getTranslationPanel().hideTranslationPanel(!m0.i());
            }
        } else if (this.a.getTranslationPanel() != null) {
            this.a.getTranslationPanel().hideTranslationPanel(true);
        }
        if (Env.isSeller()) {
            ep1.e.b().e(null, false);
        }
    }

    public void setConversation(ConversationDO conversationDO) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282548334")) {
            iSurgeon.surgeon$dispatch("282548334", new Object[]{this, conversationDO});
            return;
        }
        this.p = conversationDO;
        if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.A) && conversationDO != null && (map = conversationDO.target) != null) {
            String str = map.get("targetId");
            if (!TextUtils.isEmpty(str)) {
                this.A = str;
                try {
                    MessagePanel messagePanel = this.a;
                    if (messagePanel != null) {
                        messagePanel.setAccountId(str);
                    }
                    tm1.a aVar = this.b;
                    if (aVar != null) {
                        aVar.j(str);
                    }
                    MessageFlowWidget messageFlowWidget = this.c;
                    if (messageFlowWidget != null) {
                        messageFlowWidget.setTargetAccountId(str);
                        MsgViewDelegate msgViewDelegate = this.c.getMsgViewDelegate(String.valueOf(10010));
                        if (msgViewDelegate instanceof hn1.a) {
                            ((hn1.a) msgViewDelegate).c(str);
                        }
                    }
                } catch (Exception e) {
                    e3(e);
                }
            }
        }
        for (com.lazada.msg.ui.fragment.c parentFragment = getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof com.lazada.msg.ui.fragment.c) {
                parentFragment.setConversation(conversationDO);
            }
        }
        com.lazada.msg.ui.fragment.c activity = getActivity();
        if (activity instanceof com.lazada.msg.ui.fragment.c) {
            activity.setConversation(conversationDO);
        }
    }

    public final void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072366237")) {
            iSurgeon.surgeon$dispatch("-2072366237", new Object[]{this, eventListener});
            return;
        }
        this.l = eventListener;
        zm1.e eVar = this.t;
        if (eVar != null && eventListener != null) {
            eVar.b(eventListener);
        }
        MessageFlowPresenter messageFlowPresenter = this.d;
        if (messageFlowPresenter != null) {
            messageFlowPresenter.setEventListener(this.l);
        }
    }
}
