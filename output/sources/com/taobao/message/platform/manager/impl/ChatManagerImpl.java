package com.taobao.message.platform.manager.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.platform.manager.ChatManager;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChatManagerImpl implements ChatManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Code> mChatCodeList;

    @Override // com.taobao.message.platform.manager.ChatManager
    public void add(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395017235")) {
            iSurgeon.surgeon$dispatch("-1395017235", new Object[]{this, code});
        } else {
            synchronized (this) {
                this.mChatCodeList.add(code);
            }
        }
    }

    @Override // com.taobao.message.platform.manager.ChatManager
    public boolean isChatting(Code code) {
        boolean zContains;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928410924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-928410924", new Object[]{this, code})).booleanValue();
        }
        synchronized (this) {
            zContains = this.mChatCodeList.contains(code);
        }
        return zContains;
    }

    @Override // com.taobao.message.platform.manager.ChatManager
    public void remove(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789152452")) {
            iSurgeon.surgeon$dispatch("789152452", new Object[]{this, code});
        } else {
            synchronized (this) {
                this.mChatCodeList.remove(code);
            }
        }
    }
}
