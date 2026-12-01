package com.aliexpress.module.placeorder.engine.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WithUtParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public UtParams utParams;

    public static class UtParams implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public HashMap<String, String> args;

        @Nullable
        public String clickName;

        @Nullable
        public String expName;

        @Nullable
        public HashMap<String, String> getArgs() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2052363448") ? (HashMap) iSurgeon.surgeon$dispatch("-2052363448", new Object[]{this}) : this.args;
        }

        @Nullable
        public String getClickName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1838739861") ? (String) iSurgeon.surgeon$dispatch("-1838739861", new Object[]{this}) : this.clickName;
        }

        @Nullable
        public String getExpName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "268811072") ? (String) iSurgeon.surgeon$dispatch("268811072", new Object[]{this}) : this.expName;
        }

        public void setArgs(@Nullable HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1943916154")) {
                iSurgeon.surgeon$dispatch("1943916154", new Object[]{this, map});
            } else {
                this.args = map;
            }
        }

        public void setClickName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1163401579")) {
                iSurgeon.surgeon$dispatch("1163401579", new Object[]{this, str});
            } else {
                this.clickName = str;
            }
        }

        public void setExpName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1873044938")) {
                iSurgeon.surgeon$dispatch("-1873044938", new Object[]{this, str});
            } else {
                this.expName = str;
            }
        }
    }

    @Nullable
    public UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1915493711") ? (UtParams) iSurgeon.surgeon$dispatch("-1915493711", new Object[]{this}) : this.utParams;
    }

    public void setUtParams(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315381523")) {
            iSurgeon.surgeon$dispatch("1315381523", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
