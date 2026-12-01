package com.taobao.tao.powermsg;

import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.network.NetworkManager;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import java.util.HashMap;
import uu1.e;
import uu1.l;
import yu1.h;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StrategyHandler implements MsgRouter.ISendStrategy, MsgRouter.IResponseStrategy {
    public static final String CONF_SEND_SWITCH = "send_switch";
    public static final String CONF_SEND_SWITCH_OPEN = "0";
    private static final String TAG = "Strategy";
    private HashMap<String, Package<BaseMessage>> retries = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public void SwitchIfNeed(Package<BaseMessage> r7) {
        M m = r7.msg;
        if (((BaseMessage) m).header.subType == 402 || ((BaseMessage) m).header.subType == 403 || ((BaseMessage) m).type == 2 || ((BaseMessage) m).type == 1) {
            this.retries.put(((BaseMessage) m).getID(), r7);
            return;
        }
        BaseConnection connection = NetworkManager.getConnection(r7.connectionType);
        if (connection == null || !connection.available()) {
            MsgLog.i(TAG, ((BaseMessage) r7.msg).getID(), Integer.valueOf(r7.connectionType), "connection is broken");
            r7.connectionType = reverseConnection(r7.connectionType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int reverseConnection(int i) {
        return i == 1 ? 0 : 1;
    }

    @Override // com.taobao.tao.messagekit.base.MsgRouter.IResponseStrategy
    public e<Package> onResponse(e<Package> eVar) {
        i<Package> iVar = new i<Package>() { // from class: com.taobao.tao.powermsg.StrategyHandler.3
            @Override // yu1.i
            public boolean test(Package r6) throws Exception {
                Package r7;
                if (1000 == r6.msg.statusCode() || (r7 = (Package) StrategyHandler.this.retries.remove(r6.msg.getID())) == null) {
                    return true;
                }
                MsgLog.e(StrategyHandler.TAG, ((BaseMessage) r7.msg).getID(), Integer.valueOf(r7.connectionType), "failed retry another connection");
                r7.connectionType = StrategyHandler.reverseConnection(r7.connectionType);
                l.f(r7).h(MsgRouter.getInstance().getNetworkManager());
                return false;
            }
        };
        eVar.getClass();
        return new io.reactivex.internal.operators.flowable.e(eVar, iVar);
    }

    @Override // com.taobao.tao.messagekit.base.MsgRouter.ISendStrategy
    public e<Package> onSend(e<Package> eVar) {
        i<Package> iVar = new i<Package>() { // from class: com.taobao.tao.powermsg.StrategyHandler.2
            @Override // yu1.i
            public boolean test(Package r3) throws Exception {
                return (Utils.powerMsgRouter().getCommandManager().internalExecute(MsgSubType.flowLimit, r3) || Utils.powerMsgRouter().getCommandManager().internalExecute(MsgSubType.addBlackList, r3)) ? false : true;
            }
        };
        eVar.getClass();
        return new io.reactivex.internal.operators.flowable.i(new io.reactivex.internal.operators.flowable.e(eVar, iVar), new h<Package, Package>() { // from class: com.taobao.tao.powermsg.StrategyHandler.1
            @Override // yu1.h
            public Package apply(Package r9) throws Exception {
                int i = MsgEnvironment.connectionSetting;
                if (i == 0 || i == 1) {
                    r9.connectionType = i;
                    return r9;
                }
                M m = r9.msg;
                if (((BaseMessage) m).msgType == 8 || ((BaseMessage) m).msgType == 10 || ((BaseMessage) m).type == 7 || ((BaseMessage) m).header.subType == 405) {
                    r9.connectionType = 1;
                } else {
                    if (((BaseMessage) m).type == 6 || ((BaseMessage) m).header.subType == 402 || ((BaseMessage) m).header.subType == 403 || ((BaseMessage) m).type == 2 || ((BaseMessage) m).type == 1) {
                        r9.connectionType = 0;
                    }
                    if ("0".equals(ConfigManager.getRemoteString(StrategyHandler.CONF_SEND_SWITCH, "0"))) {
                        StrategyHandler.this.SwitchIfNeed(r9);
                    }
                }
                MsgLog.d(StrategyHandler.TAG, ((BaseMessage) r9.msg).getID(), Integer.valueOf(((BaseMessage) r9.msg).type()), Integer.valueOf(((BaseMessage) r9.msg).subType()), "connection use", Integer.valueOf(r9.connectionType));
                return r9;
            }
        });
    }
}
