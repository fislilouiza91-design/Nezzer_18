package com.aliexpress.framework.base.mvp;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BaseState implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String state;

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
        public static final String EMPTY = "empty";
        public static final String ERROR = "error";
        public static final String LOADING = "loading";
        public static final String NORMAL = "normal";
    }

    public Bundle computeNewState(BaseState baseState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008701202")) {
            return (Bundle) iSurgeon.surgeon$dispatch("1008701202", new Object[]{this, baseState});
        }
        return null;
    }
}
