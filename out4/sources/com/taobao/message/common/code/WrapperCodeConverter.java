package com.taobao.message.common.code;

import android.taobao.windvane.embed.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.MessageWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WrapperCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Code fromFolder(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-796221591") ? (Code) iSurgeon.surgeon$dispatch("-796221591", new Object[]{str}) : new Code(a.c(MessageWrapper.CUSTOM_PRIX, str));
    }

    public static Code fromMessage(Code code) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420120261")) {
            return (Code) iSurgeon.surgeon$dispatch("420120261", new Object[]{code});
        }
        String str2 = null;
        if (code.getId() == null) {
            str = null;
        } else {
            str = MessageWrapper.MESSAGE_PRIX + code.getId();
        }
        if (code.getClientId() != null) {
            str2 = MessageWrapper.MESSAGE_PRIX + code.getClientId();
        }
        return new Code(str, str2);
    }

    public static Code fromSession(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243643092")) {
            return (Code) iSurgeon.surgeon$dispatch("243643092", new Object[]{code});
        }
        return new Code(MessageWrapper.SESSION_PRIX + code.getId());
    }
}
