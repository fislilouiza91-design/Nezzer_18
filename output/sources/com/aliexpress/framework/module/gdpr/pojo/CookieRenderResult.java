package com.aliexpress.framework.module.gdpr.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CookieRenderResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean acceptCookies;
    public Integer acceptCookiesFatigue;
    public String displayStyle;
    public boolean inGdpr;
    public Boolean later;
    public Integer laterFatigue;
    public Boolean personalizeCookies;
    public Boolean rejectCookies;
    public Integer rejectCookiesFatigue;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346061251")) {
            return (String) iSurgeon.surgeon$dispatch("-1346061251", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CookieRenderResult{inGdpr=");
        sb2.append(this.inGdpr);
        sb2.append(", acceptCookies=");
        sb2.append(this.acceptCookies);
        sb2.append(", rejectCookies=");
        sb2.append(this.rejectCookies);
        sb2.append(", personalizedCookies=");
        sb2.append(this.personalizeCookies);
        sb2.append(", later=");
        sb2.append(this.later);
        sb2.append(", acceptCookiesFatigue=");
        sb2.append(this.acceptCookiesFatigue);
        sb2.append(", rejectCookiesFatigue=");
        sb2.append(this.rejectCookiesFatigue);
        sb2.append(", laterFatigue=");
        sb2.append(this.laterFatigue);
        sb2.append(", displayStyle='");
        return a0.b(sb2, this.displayStyle, "'}");
    }
}
