package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j2 implements UniversalSafetyFilterCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuPanelFragment a;

    public j2(AISkuPanelFragment aISkuPanelFragment) {
        this.a = aISkuPanelFragment;
    }

    public final void onError(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598039505")) {
            iSurgeon.surgeon$dispatch("1598039505", new Object[]{this, str, str2});
            return;
        }
        View view = this.a.z;
        if (view != null) {
            view.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("viewMaskForDsa");
            throw null;
        }
    }

    public final void onFinish(boolean z) {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382349794")) {
            iSurgeon.surgeon$dispatch("1382349794", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        if (aISkuPanelFragment.getActivity() != null) {
            FragmentActivity activity = aISkuPanelFragment.getActivity();
            if (activity == null || !activity.isDestroyed()) {
                if (z) {
                    View view = aISkuPanelFragment.z;
                    if (view == null) {
                        kotlin.jvm.internal.i.o("viewMaskForDsa");
                        throw null;
                    }
                    view.setVisibility(8);
                } else {
                    FragmentActivity activity2 = aISkuPanelFragment.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }
                FragmentActivity activity3 = aISkuPanelFragment.getActivity();
                if (activity3 == null || (applicationContext = activity3.getApplicationContext()) == null) {
                    return;
                }
                l2.a.b(applicationContext).e(aISkuPanelFragment.A);
            }
        }
    }
}
