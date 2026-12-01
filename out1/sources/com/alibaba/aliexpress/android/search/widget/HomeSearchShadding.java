package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import android.view.ViewGroup;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import androidx.p002lifecycle.w;
import androidx.p002lifecycle.x;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.widget.ISearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HomeSearchShadding implements ISearchBar, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void attatchParent(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069219137")) {
            iSurgeon.surgeon$dispatch("-1069219137", new Object[]{this, viewGroup});
        }
    }

    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843193901")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("843193901", new Object[]{this});
        }
        return null;
    }

    public final void offsetHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99327670")) {
            iSurgeon.surgeon$dispatch("99327670", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final void onDestroy(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052741984")) {
            iSurgeon.surgeon$dispatch("2052741984", new Object[]{this, context});
            return;
        }
        try {
            if (context instanceof x) {
                ((x) context).getLifecycle().c(this);
            }
        } catch (Exception e10) {
            ph.e.i("HomeSearchShadding", a8.a.a(CodeInputView.EMPTY_TEXT, e10));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806222757")) {
            iSurgeon.surgeon$dispatch("-1806222757", new Object[]{this});
        }
    }

    public final void removeFromParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529130193")) {
            iSurgeon.surgeon$dispatch("-1529130193", new Object[]{this});
        }
    }

    public final void showNewHomeSearchBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744054942")) {
            iSurgeon.surgeon$dispatch("1744054942", new Object[]{this});
        }
    }

    public final void showNewHomeSearchBar(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768825866")) {
            iSurgeon.surgeon$dispatch("-1768825866", new Object[]{this, Boolean.valueOf(z10)});
        }
    }
}
