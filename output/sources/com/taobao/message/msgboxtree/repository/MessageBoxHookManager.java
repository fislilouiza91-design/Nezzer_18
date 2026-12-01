package com.taobao.message.msgboxtree.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.type.FetchType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageBoxHookManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final List<MessageBoxHook> list = new ArrayList(4);

    public interface MessageBoxHook {
        void HookBeforeQueryNodeList(Code code, FetchType fetchType, String str);
    }

    public static void beforeQueryNodeList(Code code, FetchType fetchType, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592979220")) {
            iSurgeon.surgeon$dispatch("1592979220", new Object[]{code, fetchType, str});
            return;
        }
        Iterator<MessageBoxHook> it = getAllMessageBoxHook().iterator();
        while (it.hasNext()) {
            try {
                it.next().HookBeforeQueryNodeList(code, fetchType, str);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public static synchronized List<MessageBoxHook> getAllMessageBoxHook() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283038685")) {
            return (List) iSurgeon.surgeon$dispatch("-1283038685", new Object[0]);
        }
        return new ArrayList(list);
    }

    public static synchronized void registerMessageBoxHook(MessageBoxHook messageBoxHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320363977")) {
            iSurgeon.surgeon$dispatch("-1320363977", new Object[]{messageBoxHook});
        } else {
            if (messageBoxHook == null) {
                return;
            }
            list.add(messageBoxHook);
        }
    }

    public static synchronized void unRegisterMessageBoxHook(MessageBoxHook messageBoxHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827996720")) {
            iSurgeon.surgeon$dispatch("827996720", new Object[]{messageBoxHook});
        } else {
            if (messageBoxHook == null) {
                return;
            }
            list.remove(messageBoxHook);
        }
    }
}
