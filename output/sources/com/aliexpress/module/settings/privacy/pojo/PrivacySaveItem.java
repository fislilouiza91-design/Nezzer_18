package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PrivacySaveItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1220873645087788727L;
    private String closeReasonType;
    private String scene;
    private List<SubScenesBean> subScenes;

    public static class SubScenesBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -282943355667891424L;
        private boolean isAgree;
        private String scene;

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-348675663") ? (String) iSurgeon.surgeon$dispatch("-348675663", new Object[]{this}) : this.scene;
        }

        public boolean isIsAgree() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1331983729") ? ((Boolean) iSurgeon.surgeon$dispatch("1331983729", new Object[]{this})).booleanValue() : this.isAgree;
        }

        public void setIsAgree(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1652772113")) {
                iSurgeon.surgeon$dispatch("-1652772113", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.isAgree = z12;
            }
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "272356581")) {
                iSurgeon.surgeon$dispatch("272356581", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }
    }

    public String getCloseReasonType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1536227592") ? (String) iSurgeon.surgeon$dispatch("1536227592", new Object[]{this}) : this.closeReasonType;
    }

    public String getScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1248329630") ? (String) iSurgeon.surgeon$dispatch("1248329630", new Object[]{this}) : this.scene;
    }

    public List<SubScenesBean> getSubScenes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-324777024") ? (List) iSurgeon.surgeon$dispatch("-324777024", new Object[]{this}) : this.subScenes;
    }

    public void setCloseReasonType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660228462")) {
            iSurgeon.surgeon$dispatch("660228462", new Object[]{this, str});
        } else {
            this.closeReasonType = str;
        }
    }

    public void setScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760086888")) {
            iSurgeon.surgeon$dispatch("-1760086888", new Object[]{this, str});
        } else {
            this.scene = str;
        }
    }

    public void setSubScenes(List<SubScenesBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106107300")) {
            iSurgeon.surgeon$dispatch("2106107300", new Object[]{this, list});
        } else {
            this.subScenes = list;
        }
    }
}
