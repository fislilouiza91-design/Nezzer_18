package com.aliexpress.android.placeorder.types;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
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
            return InstrumentAPI.support(iSurgeon, "2121822982") ? (HashMap) iSurgeon.surgeon$dispatch("2121822982", new Object[]{this}) : this.args;
        }

        @Nullable
        public String getClickName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-909244631") ? (String) iSurgeon.surgeon$dispatch("-909244631", new Object[]{this}) : this.clickName;
        }

        @Nullable
        public String getExpName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "162515838") ? (String) iSurgeon.surgeon$dispatch("162515838", new Object[]{this}) : this.expName;
        }

        public void setArgs(@Nullable HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1800290692")) {
                iSurgeon.surgeon$dispatch("-1800290692", new Object[]{this, map});
            } else {
                this.args = map;
            }
        }

        public void setClickName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-87017363")) {
                iSurgeon.surgeon$dispatch("-87017363", new Object[]{this, str});
            } else {
                this.clickName = str;
            }
        }

        public void setExpName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-873229896")) {
                iSurgeon.surgeon$dispatch("-873229896", new Object[]{this, str});
            } else {
                this.expName = str;
            }
        }
    }

    @Nullable
    public UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1755578618") ? (UtParams) iSurgeon.surgeon$dispatch("-1755578618", new Object[]{this}) : this.utParams;
    }

    public void setUtParams(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753359846")) {
            iSurgeon.surgeon$dispatch("-753359846", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
