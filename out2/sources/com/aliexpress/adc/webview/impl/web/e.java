package com.aliexpress.adc.webview.impl.web;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.y;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AdcWebPageView a;

    public e(@NotNull AdcWebPageView adcWebPageView) {
        this.a = adcWebPageView;
    }

    public final void a(@Nullable MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66333054")) {
            iSurgeon.surgeon$dispatch("66333054", new Object[]{this, motionEvent});
            return;
        }
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                i(false);
            } else {
                if (action != 1) {
                    return;
                }
                j();
                i(true);
            }
        }
    }

    public final AdcPageViewModel b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961248458")) {
            return (AdcPageViewModel) iSurgeon.surgeon$dispatch("961248458", new Object[]{this});
        }
        try {
            Fragment fragmentB = this.a.b();
            if (fragmentB != null && !fragmentB.isDetached()) {
                return (AdcPageViewModel) y.a(fragmentB, AdcPageViewModel.class);
            }
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121575679")) {
            iSurgeon.surgeon$dispatch("1121575679", new Object[]{this});
        } else {
            i(true);
            j();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673490526")) {
            iSurgeon.surgeon$dispatch("1673490526", new Object[]{this});
        } else {
            j();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142162087")) {
            iSurgeon.surgeon$dispatch("-1142162087", new Object[]{this});
        }
    }

    public final void f(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273800735")) {
            iSurgeon.surgeon$dispatch("273800735", new Object[]{this, Integer.valueOf(i)});
        } else if (i >= 90) {
            j();
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438138884")) {
            iSurgeon.surgeon$dispatch("1438138884", new Object[]{this});
        } else {
            j();
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190693762")) {
            iSurgeon.surgeon$dispatch("-1190693762", new Object[]{this, str});
            return;
        }
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        Fragment fragmentB = this.a.b();
        FragmentActivity activity = fragmentB != null ? fragmentB.getActivity() : null;
        if (activity == null) {
            return;
        }
        activity.setTitle(str);
    }

    public final void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270959724")) {
            iSurgeon.surgeon$dispatch("270959724", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        AdcPageViewModel adcPageViewModelB = b();
        e0<Boolean> enableRefreshLiveData = adcPageViewModelB != null ? adcPageViewModelB.getEnableRefreshLiveData() : null;
        if (enableRefreshLiveData == null) {
            return;
        }
        enableRefreshLiveData.m(Boolean.valueOf(z));
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890363985")) {
            iSurgeon.surgeon$dispatch("-1890363985", new Object[]{this, Boolean.FALSE});
            return;
        }
        AdcPageViewModel adcPageViewModelB = b();
        e0<Boolean> refreshLiveData = adcPageViewModelB != null ? adcPageViewModelB.getRefreshLiveData() : null;
        if (refreshLiveData == null) {
            return;
        }
        refreshLiveData.m(Boolean.FALSE);
    }
}
