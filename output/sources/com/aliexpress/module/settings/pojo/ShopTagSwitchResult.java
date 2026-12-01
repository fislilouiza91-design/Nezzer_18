package com.aliexpress.module.settings.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShopTagSwitchResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 5654742801389818265L;
    private String code;
    private Object data;
    private String message;
    private Object ret;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "157882010") ? (String) iSurgeon.surgeon$dispatch("157882010", new Object[]{this}) : this.code;
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749475799")) {
            return (String) iSurgeon.surgeon$dispatch("749475799", new Object[]{this});
        }
        Object obj = this.data;
        if (obj == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    public String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464965712") ? (String) iSurgeon.surgeon$dispatch("-1464965712", new Object[]{this}) : this.message;
    }

    public String getRet() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813107638")) {
            return (String) iSurgeon.surgeon$dispatch("-1813107638", new Object[]{this});
        }
        Object obj = this.ret;
        if (obj == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    public boolean isRetSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415330567") ? ((Boolean) iSurgeon.surgeon$dispatch("-415330567", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(getRet());
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306618244")) {
            iSurgeon.surgeon$dispatch("306618244", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165841913")) {
            iSurgeon.surgeon$dispatch("165841913", new Object[]{this, obj});
        } else {
            this.data = obj;
        }
    }

    public void setMessage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214449606")) {
            iSurgeon.surgeon$dispatch("214449606", new Object[]{this, str});
        } else {
            this.message = str;
        }
    }

    public void setRet(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253528450")) {
            iSurgeon.surgeon$dispatch("-253528450", new Object[]{this, obj});
        } else {
            this.ret = obj;
        }
    }
}
