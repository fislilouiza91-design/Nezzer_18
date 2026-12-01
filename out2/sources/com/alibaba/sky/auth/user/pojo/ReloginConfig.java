package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ReloginConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String accountName;
    public String countryNum;
    public String email;
    public String firstName;
    public String lastName;
    public int loginType;
    public String mobileNum;
    public String portraitUrl;
    public String snsType;
    public long userId = -1;
    public boolean accountHavePassword = true;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941279135")) {
            return (String) iSurgeon.surgeon$dispatch("1941279135", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ReloginConfig{firstName='");
        sb.append(this.firstName);
        sb.append("', accountName='");
        sb.append(this.accountName);
        sb.append("', portraitUrl='");
        sb.append(this.portraitUrl);
        sb.append("', loginType=");
        sb.append(this.loginType);
        sb.append(", snsType='");
        return a0.b(sb, this.snsType, "'}");
    }
}
