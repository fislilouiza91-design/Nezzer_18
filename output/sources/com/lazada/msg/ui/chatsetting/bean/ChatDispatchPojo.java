package com.lazada.msg.ui.chatsetting.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ChatDispatchPojo implements Serializable {
    public List<Item> result;

    public static class Item implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final int STATUS_OFFLINE = 0;
        public static final int STATUS_ONLINE = 1;
        public String email;
        public String nickname;
        public int status;
        public String userId;

        public boolean isOnline() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-397287443")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-397287443", new Object[]{this})).booleanValue();
            }
            return this.status == 1;
        }
    }
}
