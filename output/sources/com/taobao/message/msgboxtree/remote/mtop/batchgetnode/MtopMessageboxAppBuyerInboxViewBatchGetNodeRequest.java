package com.taobao.message.msgboxtree.remote.mtop.batchgetnode;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxAppBuyerInboxViewBatchGetNodeRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "mtop.messagebox.app.buyer.inboxView.batchGetNode";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = false;
    private boolean NEED_SESSION = true;
    private List<String> nodeIds = null;
    private String accessKey = null;
    private String accessToken = null;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1942254134") ? (String) iSurgeon.surgeon$dispatch("1942254134", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287248597") ? (String) iSurgeon.surgeon$dispatch("-1287248597", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655254139") ? (String) iSurgeon.surgeon$dispatch("-1655254139", new Object[]{this}) : this.accessToken;
    }

    public List<String> getNodeIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "87654669") ? (List) iSurgeon.surgeon$dispatch("87654669", new Object[]{this}) : this.nodeIds;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1309191272") ? (String) iSurgeon.surgeon$dispatch("1309191272", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "52928907") ? ((Boolean) iSurgeon.surgeon$dispatch("52928907", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "509458247") ? ((Boolean) iSurgeon.surgeon$dispatch("509458247", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198008168")) {
            iSurgeon.surgeon$dispatch("198008168", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079761579")) {
            iSurgeon.surgeon$dispatch("1079761579", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073221999")) {
            iSurgeon.surgeon$dispatch("-2073221999", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567176113")) {
            iSurgeon.surgeon$dispatch("-1567176113", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505287789")) {
            iSurgeon.surgeon$dispatch("-505287789", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNodeIds(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819241719")) {
            iSurgeon.surgeon$dispatch("1819241719", new Object[]{this, list});
        } else {
            this.nodeIds = list;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313970190")) {
            iSurgeon.surgeon$dispatch("313970190", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
