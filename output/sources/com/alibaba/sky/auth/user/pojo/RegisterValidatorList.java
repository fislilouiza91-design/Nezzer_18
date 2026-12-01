package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegisterValidatorList implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 358580208596867623L;
    private int code;
    private String codeInfo;
    private List<ReturnObjectBean> returnObject;
    private boolean success;

    public static class ReturnObjectBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -6191915995658465026L;
        private String defaultDescription;
        private String defaultErrorMessage;
        private String description;
        private String errorMessage;
        private String handler;
        private int priority;
        private String regExp;
        private String type;

        public ReturnObjectBean() {
        }

        public String getDefaultDescription() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "975235156") ? (String) iSurgeon.surgeon$dispatch("975235156", new Object[]{this}) : this.defaultDescription;
        }

        public String getDefaultErrorMessage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "896647741") ? (String) iSurgeon.surgeon$dispatch("896647741", new Object[]{this}) : this.defaultErrorMessage;
        }

        public String getDescription() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1600513145") ? (String) iSurgeon.surgeon$dispatch("1600513145", new Object[]{this}) : this.description;
        }

        public String getErrorMessage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1194571080") ? (String) iSurgeon.surgeon$dispatch("-1194571080", new Object[]{this}) : this.errorMessage;
        }

        public String getHandler() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1167142343") ? (String) iSurgeon.surgeon$dispatch("1167142343", new Object[]{this}) : this.handler;
        }

        public int getPriority() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-671416074") ? ((Integer) iSurgeon.surgeon$dispatch("-671416074", new Object[]{this})).intValue() : this.priority;
        }

        public String getRegExp() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1852614590") ? (String) iSurgeon.surgeon$dispatch("-1852614590", new Object[]{this}) : this.regExp;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "526294931") ? (String) iSurgeon.surgeon$dispatch("526294931", new Object[]{this}) : this.type;
        }

        public void setDefaultDescription(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "125512202")) {
                iSurgeon.surgeon$dispatch("125512202", new Object[]{this, str});
            } else {
                this.defaultDescription = str;
            }
        }

        public void setDefaultErrorMessage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-594001703")) {
                iSurgeon.surgeon$dispatch("-594001703", new Object[]{this, str});
            } else {
                this.defaultErrorMessage = str;
            }
        }

        public void setDescription(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71315997")) {
                iSurgeon.surgeon$dispatch("71315997", new Object[]{this, str});
            } else {
                this.description = str;
            }
        }

        public void setErrorMessage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2020883238")) {
                iSurgeon.surgeon$dispatch("2020883238", new Object[]{this, str});
            } else {
                this.errorMessage = str;
            }
        }

        public void setHandler(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "205420687")) {
                iSurgeon.surgeon$dispatch("205420687", new Object[]{this, str});
            } else {
                this.handler = str;
            }
        }

        public void setPriority(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1571720556")) {
                iSurgeon.surgeon$dispatch("1571720556", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.priority = i12;
            }
        }

        public void setRegExp(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1303397852")) {
                iSurgeon.surgeon$dispatch("1303397852", new Object[]{this, str});
            } else {
                this.regExp = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1157483093")) {
                iSurgeon.surgeon$dispatch("-1157483093", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-606639329")) {
                return (String) iSurgeon.surgeon$dispatch("-606639329", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ReturnObjectBean{defaultDescription='");
            sb2.append(this.defaultDescription);
            sb2.append("', defaultErrorMessage='");
            sb2.append(this.defaultErrorMessage);
            sb2.append("', description='");
            sb2.append(this.description);
            sb2.append("', errorMessage='");
            sb2.append(this.errorMessage);
            sb2.append("', handler='");
            sb2.append(this.handler);
            sb2.append("', priority=");
            sb2.append(this.priority);
            sb2.append(", regExp='");
            sb2.append(this.regExp);
            sb2.append("', type='");
            return a0.b(sb2, this.type, "'}");
        }

        public ReturnObjectBean(String str, String str2, String str3, String str4, String str5, int i12, String str6, String str7) {
            this.defaultDescription = str;
            this.defaultErrorMessage = str2;
            this.description = str3;
            this.errorMessage = str4;
            this.handler = str5;
            this.priority = i12;
            this.regExp = str6;
            this.type = str7;
        }
    }

    public RegisterValidatorList() {
    }

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672945218") ? ((Integer) iSurgeon.surgeon$dispatch("1672945218", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505732865") ? (String) iSurgeon.surgeon$dispatch("-505732865", new Object[]{this}) : this.codeInfo;
    }

    public List<ReturnObjectBean> getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "664009018") ? (List) iSurgeon.surgeon$dispatch("664009018", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-285115843") ? ((Boolean) iSurgeon.surgeon$dispatch("-285115843", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233144224")) {
            iSurgeon.surgeon$dispatch("233144224", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619822527")) {
            iSurgeon.surgeon$dispatch("1619822527", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(List<ReturnObjectBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094893614")) {
            iSurgeon.surgeon$dispatch("-2094893614", new Object[]{this, list});
        } else {
            this.returnObject = list;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333606307")) {
            iSurgeon.surgeon$dispatch("-1333606307", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100769516")) {
            return (String) iSurgeon.surgeon$dispatch("-100769516", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RegisterValidatorList{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', success=");
        sb2.append(this.success);
        sb2.append(", returnObject=");
        return c.a(sb2, this.returnObject, '}');
    }

    public RegisterValidatorList(int i12, String str, boolean z12, List<ReturnObjectBean> list) {
        this.code = i12;
        this.codeInfo = str;
        this.success = z12;
        this.returnObject = list;
    }
}
