package com.aliexpress.android.globalhouyi;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Domain {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int APP = 1;
    public static final int PAGE = 2;
    public static final int VIEW = 3;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DomainSet {
    }

    public static String toString(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065954800")) {
            return (String) iSurgeon.surgeon$dispatch("1065954800", new Object[]{Integer.valueOf(i12)});
        }
        if (i12 == 1) {
            return "App";
        }
        if (i12 != 2) {
            return i12 != 3 ? "Unknow" : "View";
        }
        return "Page";
    }
}
