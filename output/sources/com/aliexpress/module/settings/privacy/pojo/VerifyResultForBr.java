package com.aliexpress.module.settings.privacy.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class VerifyResultForBr implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6759858782029560112L;
    private Data data;
    private String status;

    public static class Data implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 6759858782029560113L;
        private String verified;
        private String verifyCode;
        private String verifyDesc;

        public String getVerified() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-809800095") ? (String) iSurgeon.surgeon$dispatch("-809800095", new Object[]{this}) : this.verified;
        }

        public String getVerifyCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "94228255") ? (String) iSurgeon.surgeon$dispatch("94228255", new Object[]{this}) : this.verifyCode;
        }

        public String getVerifyDesc() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-464296509") ? (String) iSurgeon.surgeon$dispatch("-464296509", new Object[]{this}) : this.verifyDesc;
        }

        public void setVerified(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "783672989")) {
                iSurgeon.surgeon$dispatch("783672989", new Object[]{this, str});
            } else {
                this.verified = str;
            }
        }

        public void setVerifyCode(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "811192479")) {
                iSurgeon.surgeon$dispatch("811192479", new Object[]{this, str});
            } else {
                this.verifyCode = str;
            }
        }

        public void setVerifyDesc(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "676793979")) {
                iSurgeon.surgeon$dispatch("676793979", new Object[]{this, str});
            } else {
                this.verifyDesc = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-429463073")) {
                return (String) iSurgeon.surgeon$dispatch("-429463073", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Data{verified='");
            sb2.append(this.verified);
            sb2.append("', verifyCode='");
            sb2.append(this.verifyCode);
            sb2.append("', verifyDesc='");
            return a0.b(sb2, this.verifyDesc, "'}");
        }
    }

    public Data getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231150959") ? (Data) iSurgeon.surgeon$dispatch("-231150959", new Object[]{this}) : this.data;
    }

    public String getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371129045") ? (String) iSurgeon.surgeon$dispatch("-371129045", new Object[]{this}) : this.status;
    }

    public void setData(Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198727991")) {
            iSurgeon.surgeon$dispatch("-1198727991", new Object[]{this, data});
        } else {
            this.data = data;
        }
    }

    public void setStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15190509")) {
            iSurgeon.surgeon$dispatch("-15190509", new Object[]{this, str});
        } else {
            this.status = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118436673")) {
            return (String) iSurgeon.surgeon$dispatch("-1118436673", new Object[]{this});
        }
        return "VerifyResultForBr{status='" + this.status + "', data=" + this.data + '}';
    }
}
