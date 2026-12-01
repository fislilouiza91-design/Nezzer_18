package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SensitiveContentBlurringSaveItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String RISK_SENSITIVE_CONTENT_BLURRING_EU = "RISK.SENSITIVE_CONTENT_BLURRING_EU";
    private static final long serialVersionUID = 6294064119548120572L;
    public final String scene = "RISK";
    public final List<SubScenesBean> subScenes = new ArrayList();

    public static class SubScenesBean implements Serializable {
        private static final long serialVersionUID = -1174436137119520489L;
        public boolean isAgree;
        public final String scene = SensitiveContentBlurringSaveItem.RISK_SENSITIVE_CONTENT_BLURRING_EU;
    }

    public static boolean isSensitiveContentBlurringEuScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "120316530") ? ((Boolean) iSurgeon.surgeon$dispatch("120316530", new Object[]{str})).booleanValue() : RISK_SENSITIVE_CONTENT_BLURRING_EU.equals(str);
    }
}
