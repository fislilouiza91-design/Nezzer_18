package com.aliexpress.framework.componentized;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ig0.a;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BaseProps implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private a openContext;
    private Bundle param = new Bundle();
    private ViewGroup parentView;

    public BaseProps(@NonNull a aVar, @NonNull ViewGroup viewGroup) {
        this.openContext = aVar;
        this.parentView = viewGroup;
    }

    @NonNull
    public a getOpenContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "184812748") ? (a) iSurgeon.surgeon$dispatch("184812748", new Object[]{this}) : this.openContext;
    }

    @NonNull
    public Bundle getParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185372594") ? (Bundle) iSurgeon.surgeon$dispatch("1185372594", new Object[]{this}) : this.param;
    }

    @NonNull
    public ViewGroup getParentView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-247591851") ? (ViewGroup) iSurgeon.surgeon$dispatch("-247591851", new Object[]{this}) : this.parentView;
    }

    public void setOpenContext(@NonNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865887762")) {
            iSurgeon.surgeon$dispatch("-1865887762", new Object[]{this, aVar});
        } else {
            this.openContext = aVar;
        }
    }

    public void setParam(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130055450")) {
            iSurgeon.surgeon$dispatch("2130055450", new Object[]{this, bundle});
        } else {
            if (bundle == null) {
                return;
            }
            this.param = bundle;
        }
    }

    public void setParentView(@NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464696205")) {
            iSurgeon.surgeon$dispatch("-464696205", new Object[]{this, viewGroup});
        } else {
            this.parentView = viewGroup;
        }
    }
}
