package com.aliexpress.android.aeaicart.usecase;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements ke.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CartChoiceBarManager a;

    public j(CartChoiceBarManager cartChoiceBarManager) {
        this.a = cartChoiceBarManager;
    }

    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556070008")) {
            iSurgeon.surgeon$dispatch("1556070008", new Object[]{this});
        }
    }

    @NotNull
    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904560296")) {
            return (Activity) iSurgeon.surgeon$dispatch("1904560296", new Object[]{this});
        }
        AppCompatActivity appCompatActivity = this.a.a;
        Activity activity = appCompatActivity instanceof Activity ? (Activity) appCompatActivity : null;
        if (activity != null) {
            return activity;
        }
        kotlin.jvm.internal.i.d(appCompatActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return appCompatActivity;
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2030191593") ? (Map) iSurgeon.surgeon$dispatch("-2030191593", new Object[]{this}) : new LinkedHashMap();
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "82571864") ? (String) iSurgeon.surgeon$dispatch("82571864", new Object[]{this}) : "ChoiceCart";
    }

    @NotNull
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2031624403") ? (String) iSurgeon.surgeon$dispatch("2031624403", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500451455")) {
            return (String) iSurgeon.surgeon$dispatch("1500451455", new Object[]{this});
        }
        String strA = ch0.a.a();
        kotlin.jvm.internal.i.e(strA, "getSPM_A()");
        return strA;
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1711802368") ? (String) iSurgeon.surgeon$dispatch("1711802368", new Object[]{this}) : "choicecart";
    }

    @NotNull
    public final ke.g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436600114") ? (ke.g) iSurgeon.surgeon$dispatch("-436600114", new Object[]{this}) : new ke.g(this);
    }

    public final /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593395708")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("593395708", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setPage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027996282")) {
            iSurgeon.surgeon$dispatch("-2027996282", new Object[]{this, str});
        }
    }

    public final boolean skipViewPagerTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77839147")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-77839147", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
