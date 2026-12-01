package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AppCompatActivity a;
    public final /* synthetic */ AISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1 b;

    public n(AppCompatActivity appCompatActivity, AISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1 aISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1) {
        this.a = appCompatActivity;
        this.b = aISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807467290")) {
            iSurgeon.surgeon$dispatch("1807467290", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870930963")) {
            iSurgeon.surgeon$dispatch("1870930963", new Object[]{this});
        } else {
            if (this.a.isDestroyed()) {
                return;
            }
            try {
                Result.constructor-impl(invoke());
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
