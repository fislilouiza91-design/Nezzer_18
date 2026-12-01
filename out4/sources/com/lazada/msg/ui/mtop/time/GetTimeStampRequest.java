package com.lazada.msg.ui.mtop.time;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CodeInputView;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetTimeStampRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String API_NAME = "mtop.common.getTimestamp";
    public boolean NEED_ECODE = false;
    private String VERSION = CodeInputView.MASK_TEXT;
    private boolean NEED_SESSION = true;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1261189393") ? (String) iSurgeon.surgeon$dispatch("1261189393", new Object[]{this}) : this.API_NAME;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "594484781") ? (String) iSurgeon.surgeon$dispatch("594484781", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980844134") ? ((Boolean) iSurgeon.surgeon$dispatch("980844134", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1117206174") ? ((Boolean) iSurgeon.surgeon$dispatch("-1117206174", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559837677")) {
            iSurgeon.surgeon$dispatch("559837677", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101126762")) {
            iSurgeon.surgeon$dispatch("1101126762", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361700626")) {
            iSurgeon.surgeon$dispatch("-361700626", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367094551")) {
            iSurgeon.surgeon$dispatch("-367094551", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
