package com.alibaba.snsauth.user.interf.configs;

import com.alibaba.snsauth.user.interf.ISnsConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FacebookConfig implements ISnsConfig, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean enableReqMessengerContact;

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FacebookConfig f14930a = new FacebookConfig();

        public static FacebookConfig b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-203299583") ? (FacebookConfig) iSurgeon.surgeon$dispatch("-203299583", new Object[0]) : new FacebookConfig();
        }

        public final FacebookConfig a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1124017204") ? (FacebookConfig) iSurgeon.surgeon$dispatch("-1124017204", new Object[]{this}) : this.f14930a;
        }

        public final b c(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1936174633")) {
                return (b) iSurgeon.surgeon$dispatch("-1936174633", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f14930a.enableReqMessengerContact = z12;
            return this;
        }
    }

    public boolean isEnableReqMessengerContact() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007224257") ? ((Boolean) iSurgeon.surgeon$dispatch("-2007224257", new Object[]{this})).booleanValue() : this.enableReqMessengerContact;
    }

    private FacebookConfig() {
        this.enableReqMessengerContact = true;
    }
}
