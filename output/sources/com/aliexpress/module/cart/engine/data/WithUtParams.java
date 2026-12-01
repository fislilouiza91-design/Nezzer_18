package com.aliexpress.module.cart.engine.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WithUtParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public UtParams utParams;

    public static class UtParams implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public HashMap<String, String> args;
        public String clickName;
        public String expName;

        public HashMap<String, String> getArgs() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1425177087") ? (HashMap) iSurgeon.surgeon$dispatch("-1425177087", new Object[]{this}) : this.args;
        }

        public String getClickName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1352981340") ? (String) iSurgeon.surgeon$dispatch("-1352981340", new Object[]{this}) : this.clickName;
        }

        public String getExpName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1699482553") ? (String) iSurgeon.surgeon$dispatch("1699482553", new Object[]{this}) : this.expName;
        }

        public void setArgs(HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-88143135")) {
                iSurgeon.surgeon$dispatch("-88143135", new Object[]{this, map});
            } else {
                this.args = map;
            }
        }

        public void setClickName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-957953454")) {
                iSurgeon.surgeon$dispatch("-957953454", new Object[]{this, str});
            } else {
                this.clickName = str;
            }
        }

        public void setExpName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-471901987")) {
                iSurgeon.surgeon$dispatch("-471901987", new Object[]{this, str});
            } else {
                this.expName = str;
            }
        }
    }

    public UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1854912879") ? (UtParams) iSurgeon.surgeon$dispatch("-1854912879", new Object[]{this}) : this.utParams;
    }

    public void setUtParams(UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494779359")) {
            iSurgeon.surgeon$dispatch("-1494779359", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
