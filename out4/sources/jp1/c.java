package jp1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.lock.AsyncToSyncLock;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook;
import dp1.m;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements ISendMessageHook<List<MessageDO>, CallContext> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public volatile boolean a;
    }

    public final Object hookBeforeSaveToLocalDB(@NonNull Object obj, @NonNull Object obj2, Map map) {
        List list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237203144") ? (List) iSurgeon.surgeon$dispatch("-237203144", new Object[]{this, list, callContext, map}) : list;
    }

    public final Object hookBeforeSendRemote(@NonNull Object obj, @NonNull Object obj2, Map map) {
        String strValueOf;
        List<MessageDO> list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055183255")) {
            return (List) iSurgeon.surgeon$dispatch("1055183255", new Object[]{this, list, callContext, map});
        }
        for (MessageDO messageDO : list) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1833428133")) {
                strValueOf = (String) iSurgeon2.surgeon$dispatch("-1833428133", new Object[]{this, messageDO});
            } else {
                try {
                    strValueOf = String.valueOf(messageDO.localData.get("localUrl"));
                } catch (Exception e) {
                    MessageLog.e("SendImageMessageHook", e, new Object[0]);
                    strValueOf = null;
                }
            }
            if (!TextUtils.isEmpty(strValueOf)) {
                a aVar = new a();
                aVar.a = false;
                AsyncToSyncLock asyncToSyncLock = new AsyncToSyncLock();
                long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
                ((dp1.g) m.a().b(dp1.g.class)).f(strValueOf, new b(messageDO, aVar, asyncToSyncLock));
                asyncToSyncLock.tryWait(30000L);
                if (!aVar.a) {
                    return null;
                }
                map.put("uploadTime", Long.valueOf(TimeStamp.getCurrentTimeStamp() - currentTimeStamp));
                try {
                    map.put("uploadSize", Long.valueOf(new File(strValueOf).length()));
                } catch (Exception unused) {
                }
            }
        }
        return list;
    }

    public final Object hookBeforeUpdateRemoteData(@NonNull Object obj, @NonNull Object obj2, Map map) {
        List list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "463366434") ? (List) iSurgeon.surgeon$dispatch("463366434", new Object[]{this, list, callContext, map}) : list;
    }
}
