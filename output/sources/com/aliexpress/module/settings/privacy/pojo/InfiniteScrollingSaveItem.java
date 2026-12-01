package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class InfiniteScrollingSaveItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String INFINITE_SCROLLING_SCENE = "INFINITE_SCROLLING.COMMODITY";
    private static final long serialVersionUID = -6079336497125077776L;
    public final String scene = "INFINITE_SCROLLING";
    public final List<SubScenesBean> subScenes = new ArrayList();

    public static class SubScenesBean implements Serializable {
        private static final long serialVersionUID = 4677876566617814032L;
        public boolean isAgree;
        public final String scene = InfiniteScrollingSaveItem.INFINITE_SCROLLING_SCENE;
    }

    public static boolean isInfiniteScrollingScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817081432") ? ((Boolean) iSurgeon.surgeon$dispatch("1817081432", new Object[]{str})).booleanValue() : INFINITE_SCROLLING_SCENE.equals(str);
    }
}
