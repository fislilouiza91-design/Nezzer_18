package com.aliexpress.framework.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressCity {

    public static class Pair implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String key;
        public String value;

        public Pair(String str, String str2) {
            this.key = str;
            this.value = str2;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "482640370") ? (String) iSurgeon.surgeon$dispatch("482640370", new Object[]{this}) : this.value;
        }

        public Pair() {
        }
    }

    public static class DisplayPair {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String engvalue;
        public String key;
        public String locvalue;

        public DisplayPair(String str, String str2, String str3) {
            this.key = str;
            this.engvalue = str2;
            this.locvalue = str3;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-574779404") ? (String) iSurgeon.surgeon$dispatch("-574779404", new Object[]{this}) : this.engvalue;
        }

        public DisplayPair() {
        }
    }
}
