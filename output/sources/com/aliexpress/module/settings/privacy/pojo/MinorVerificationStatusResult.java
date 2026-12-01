package com.aliexpress.module.settings.privacy.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MinorVerificationStatusResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String STATUS_VERIFIED_VALID = "VERIFIED_VALID";
    private static final long serialVersionUID = 3241578296501927664L;
    private DataBean data;
    private int status;

    public static class DataBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -4570119830146842013L;
        private String status;

        public String getStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2009660329") ? (String) iSurgeon.surgeon$dispatch("-2009660329", new Object[]{this}) : this.status;
        }

        public void setStatus(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "729947239")) {
                iSurgeon.surgeon$dispatch("729947239", new Object[]{this, str});
            } else {
                this.status = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1309839853") ? (String) iSurgeon.surgeon$dispatch("-1309839853", new Object[]{this}) : a0.b(new StringBuilder("DataBean{status='"), this.status, "'}");
        }
    }

    public DataBean getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "339926977") ? (DataBean) iSurgeon.surgeon$dispatch("339926977", new Object[]{this}) : this.data;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100893788") ? ((Integer) iSurgeon.surgeon$dispatch("-2100893788", new Object[]{this})).intValue() : this.status;
    }

    public boolean isStatusSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711323286")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1711323286", new Object[]{this})).booleanValue();
        }
        return this.status == 1;
    }

    public boolean isVerifiedValid() {
        DataBean dataBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228749485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-228749485", new Object[]{this})).booleanValue();
        }
        return isStatusSuccess() && (dataBean = this.data) != null && STATUS_VERIFIED_VALID.equals(dataBean.getStatus());
    }

    public void setData(DataBean dataBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586935217")) {
            iSurgeon.surgeon$dispatch("1586935217", new Object[]{this, dataBean});
        } else {
            this.data = dataBean;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70963070")) {
            iSurgeon.surgeon$dispatch("70963070", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180551589")) {
            return (String) iSurgeon.surgeon$dispatch("-1180551589", new Object[]{this});
        }
        return "MinorVerificationStatusResult{status=" + this.status + ", data=" + this.data + '}';
    }
}
