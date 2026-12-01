package com.taobao.message.platform.init;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.MsgTreeMonitor;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.platform.MessageInitializer;
import com.taobao.message.platform.session.SyncSessionAndEventHandle;
import com.taobao.message.ripple.RippleManager;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.dbmonitor.RippleMonitor;
import com.taobao.message.ripple.listener.RippleModelConverter;
import com.taobao.message.sync.MessageSyncFacade;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSDKInit {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageSDKInit";

    public static void checkTriggerSync(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834239574")) {
            iSurgeon.surgeon$dispatch("-834239574", new Object[]{Integer.valueOf(i)});
            return;
        }
        MessageLog.e(TAG, "checkTriggerSync,  fromType:" + i);
        if (ConfigManager.getInstance().getLoginAdapter() != null) {
            MessageDataInit.triggerSync(ConfigManager.getInstance().getLoginAdapter().getIdentifier(), i);
        }
    }

    public static void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336114668")) {
            iSurgeon.surgeon$dispatch("-336114668", new Object[0]);
        } else {
            init(true);
        }
    }

    private static void initBusinessLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619038440")) {
            iSurgeon.surgeon$dispatch("-619038440", new Object[0]);
            return;
        }
        MessageSyncFacade.getInstance().registerReInitHandler(new MessageDataReInitHandler());
        MessageSyncFacade.getInstance().registerSyncSessionHandler(new SyncSessionAndEventHandle());
        RippleManager.setRippleDatabaseModelConverter(new RippleModelConverter() { // from class: com.taobao.message.platform.init.MessageSDKInit.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
            
                r0 = Integer.MIN_VALUE;
             */
            @Override // com.taobao.message.ripple.listener.RippleModelConverter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.taobao.message.orm_common.model.MessageModel messageModelConvert(com.taobao.message.ripple.datasource.dataobject.Message r5, com.taobao.message.orm_common.model.MessageModel r6) {
                /*
                    r4 = this;
                    com.alibaba.surgeon.bridge.ISurgeon r0 = com.taobao.message.platform.init.MessageSDKInit.AnonymousClass1.$surgeonFlag
                    java.lang.String r1 = "-363555554"
                    boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
                    if (r2 == 0) goto L1d
                    r2 = 3
                    java.lang.Object[] r2 = new java.lang.Object[r2]
                    r3 = 0
                    r2[r3] = r4
                    r3 = 1
                    r2[r3] = r5
                    r5 = 2
                    r2[r5] = r6
                    java.lang.Object r5 = r0.surgeon$dispatch(r1, r2)
                    com.taobao.message.orm_common.model.MessageModel r5 = (com.taobao.message.orm_common.model.MessageModel) r5
                    return r5
                L1d:
                    if (r6 != 0) goto L20
                    return r6
                L20:
                    com.taobao.message.orm_common.model.ChatMessageBody r5 = r6.getBody()
                    if (r5 == 0) goto L67
                    com.taobao.message.orm_common.model.ChatMessageBody r5 = r6.getBody()
                    java.util.Map r5 = r5.getLayoutData()
                    if (r5 == 0) goto L67
                    com.taobao.message.orm_common.model.ChatMessageBody r5 = r6.getBody()
                    java.util.Map r5 = r5.getLayoutData()
                    java.lang.String r0 = "cardType"
                    java.lang.Object r0 = r5.get(r0)
                    if (r0 != 0) goto L46
                    java.lang.String r0 = "card"
                    java.lang.Object r0 = r5.get(r0)
                L46:
                    r5 = -2147483648(0xffffffff80000000, float:-0.0)
                    boolean r1 = r0 instanceof java.lang.String     // Catch: java.lang.Exception -> L53
                    if (r1 == 0) goto L55
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L53
                    int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L53
                    goto L62
                L53:
                    goto L60
                L55:
                    boolean r1 = r0 instanceof java.lang.Integer     // Catch: java.lang.Exception -> L53
                    if (r1 == 0) goto L60
                    java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L53
                    int r0 = r0.intValue()     // Catch: java.lang.Exception -> L53
                    goto L62
                L60:
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                L62:
                    if (r0 == r5) goto L67
                    r6.setCardType(r0)
                L67:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.taobao.message.platform.init.MessageSDKInit.AnonymousClass1.messageModelConvert(com.taobao.message.ripple.datasource.dataobject.Message, com.taobao.message.orm_common.model.MessageModel):com.taobao.message.orm_common.model.MessageModel");
            }

            @Override // com.taobao.message.ripple.listener.RippleModelConverter
            public SessionModel sessionModelConvert(Session session, SessionModel sessionModel) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-729118178")) {
                    return (SessionModel) iSurgeon2.surgeon$dispatch("-729118178", new Object[]{this, session, sessionModel});
                }
                if (sessionModel != null && sessionModel.getTarget() != null) {
                    int integer = ValueUtil.getInteger(session.getTarget(), "userAccountType");
                    String string = ValueUtil.getString(session.getTarget(), "targetId");
                    sessionModel.setTargetAccountType(integer);
                    sessionModel.setTargetAccountId(string);
                }
                return sessionModel;
            }
        });
    }

    private static void initMonitor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204714620")) {
            iSurgeon.surgeon$dispatch("204714620", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("accountType");
        arrayList.add("syncDataType");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("timeCost");
        arrayList2.add("syncCount");
        MsgMonitor.register("im", "sync_request", arrayList, arrayList2);
        RippleMonitor.init();
        MsgTreeMonitor.init();
        MsgKitMonitor.init();
        ImMonitorTrackUtil.init();
    }

    private static void preLoadData(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066561185")) {
            iSurgeon.surgeon$dispatch("1066561185", new Object[]{Boolean.valueOf(z)});
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (ConfigManager.getInstance().getLoginAdapter() != null) {
            arrayList.add(ConfigManager.getInstance().getLoginAdapter().getIdentifier());
            MessageInitializer.start(arrayList, z);
            MessageInitializer.preLoadSession((String) arrayList.get(0));
        }
    }

    public static void init(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829574336")) {
            iSurgeon.surgeon$dispatch("-1829574336", new Object[]{Boolean.valueOf(z)});
            return;
        }
        initBusinessLogic();
        initMonitor();
        preLoadData(z);
    }
}
