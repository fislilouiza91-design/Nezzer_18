package com.aliexpress.module.widget.api.windvane;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WidgetInstallSupportABResponse implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public DataDTO data;

    public static class DataDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String abResult;
        public String bucketId;
        public String bucketVal;

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-525018452")) {
                return (String) iSurgeon.surgeon$dispatch("-525018452", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("WidgetInstallSupportABResponse{abResult='");
            sb2.append(this.abResult);
            sb2.append("', bucketId='");
            sb2.append(this.bucketId);
            sb2.append("', bucketVal='");
            return a0.b(sb2, this.bucketVal, "'}");
        }
    }

    public DataDTO getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-308122104") ? (DataDTO) iSurgeon.surgeon$dispatch("-308122104", new Object[]{this}) : this.data;
    }

    public void setData(DataDTO dataDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614082312")) {
            iSurgeon.surgeon$dispatch("-1614082312", new Object[]{this, dataDTO});
        } else {
            this.data = dataDTO;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818167387")) {
            return (String) iSurgeon.surgeon$dispatch("1818167387", new Object[]{this});
        }
        return "WidgetInstallSupportABResponse{data=" + this.data + '}';
    }
}
