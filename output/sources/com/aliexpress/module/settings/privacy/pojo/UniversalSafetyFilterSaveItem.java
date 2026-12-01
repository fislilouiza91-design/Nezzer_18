package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UniversalSafetyFilterSaveItem implements Serializable {
    private static final String RISK_SAFETY_FILTER_BR = "RISK.SAFETY_FILTER_BR";
    private static final String RISK_SAFETY_FILTER_EU = "RISK.SAFETY_FILTER";
    private static final long serialVersionUID = 5705615707455032284L;
    public final String scene = "RISK";
    public final List<SubScenesBean> subScenes = new ArrayList();

    public static class SubScenesBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -7257989196706785609L;
        public boolean isAgree;
        public String scene = "";

        public void setSceneForBr() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "596100259")) {
                iSurgeon.surgeon$dispatch("596100259", new Object[]{this});
            } else {
                this.scene = UniversalSafetyFilterSaveItem.RISK_SAFETY_FILTER_BR;
            }
        }

        public void setSceneForEu() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "598960195")) {
                iSurgeon.surgeon$dispatch("598960195", new Object[]{this});
            } else {
                this.scene = "RISK.SAFETY_FILTER";
            }
        }
    }
}
