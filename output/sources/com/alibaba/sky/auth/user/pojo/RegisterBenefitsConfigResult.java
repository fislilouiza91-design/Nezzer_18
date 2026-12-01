package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegisterBenefitsConfigResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -5843441009178555858L;
    private int code;
    private String codeInfo;
    private ReturnObjectBean returnObject;
    private boolean success;

    public static class ReturnObjectBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String benefitsPageUrl;
        private boolean display;
        private String displayType;

        public String getBenefitsPageUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2146285106") ? (String) iSurgeon.surgeon$dispatch("-2146285106", new Object[]{this}) : this.benefitsPageUrl;
        }

        public String getDisplayType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1150416486") ? (String) iSurgeon.surgeon$dispatch("1150416486", new Object[]{this}) : this.displayType;
        }

        public boolean isDisplay() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1080326218") ? ((Boolean) iSurgeon.surgeon$dispatch("-1080326218", new Object[]{this})).booleanValue() : this.display;
        }

        public void setBenefitsPageUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1828515480")) {
                iSurgeon.surgeon$dispatch("-1828515480", new Object[]{this, str});
            } else {
                this.benefitsPageUrl = str;
            }
        }

        public void setDisplay(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-311298508")) {
                iSurgeon.surgeon$dispatch("-311298508", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.display = z12;
            }
        }

        public void setDisplayType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-996778544")) {
                iSurgeon.surgeon$dispatch("-996778544", new Object[]{this, str});
            } else {
                this.displayType = str;
            }
        }
    }

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1679956779") ? ((Integer) iSurgeon.surgeon$dispatch("-1679956779", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177620044") ? (String) iSurgeon.surgeon$dispatch("177620044", new Object[]{this}) : this.codeInfo;
    }

    public ReturnObjectBean getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834427327") ? (ReturnObjectBean) iSurgeon.surgeon$dispatch("1834427327", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1198462960") ? ((Boolean) iSurgeon.surgeon$dispatch("-1198462960", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627602579")) {
            iSurgeon.surgeon$dispatch("-627602579", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328926226")) {
            iSurgeon.surgeon$dispatch("1328926226", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307755549")) {
            iSurgeon.surgeon$dispatch("1307755549", new Object[]{this, returnObjectBean});
        } else {
            this.returnObject = returnObjectBean;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408109936")) {
            iSurgeon.surgeon$dispatch("1408109936", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }
}
