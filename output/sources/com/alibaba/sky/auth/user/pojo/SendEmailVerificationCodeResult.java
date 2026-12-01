package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SendEmailVerificationCodeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -4244115647531917303L;
    private String code;
    private String codeInfo;
    private ReturnObjectBean returnObject;

    public static class ReturnObjectBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String securityTicket;

        public String getSecurityTicket() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-348762287") ? (String) iSurgeon.surgeon$dispatch("-348762287", new Object[]{this}) : this.securityTicket;
        }

        public void setSecurityTicket(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1338803027")) {
                iSurgeon.surgeon$dispatch("-1338803027", new Object[]{this, str});
            } else {
                this.securityTicket = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1205536403") ? (String) iSurgeon.surgeon$dispatch("1205536403", new Object[]{this}) : a0.b(new StringBuilder("ReturnObjectBean{securityTicket='"), this.securityTicket, "'}");
        }
    }

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1122676389") ? (String) iSurgeon.surgeon$dispatch("1122676389", new Object[]{this}) : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1390864525") ? (String) iSurgeon.surgeon$dispatch("-1390864525", new Object[]{this}) : this.codeInfo;
    }

    public ReturnObjectBean getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816072863") ? (ReturnObjectBean) iSurgeon.surgeon$dispatch("-816072863", new Object[]{this}) : this.returnObject;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150472921")) {
            iSurgeon.surgeon$dispatch("150472921", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49455157")) {
            iSurgeon.surgeon$dispatch("-49455157", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937985643")) {
            iSurgeon.surgeon$dispatch("937985643", new Object[]{this, returnObjectBean});
        } else {
            this.returnObject = returnObjectBean;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130700576")) {
            return (String) iSurgeon.surgeon$dispatch("1130700576", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SendEmailVerificationCodeResult{returnObject=");
        sb2.append(this.returnObject);
        sb2.append(", code='");
        sb2.append(this.code);
        sb2.append("', codeInfo='");
        return a0.b(sb2, this.codeInfo, "'}");
    }
}
