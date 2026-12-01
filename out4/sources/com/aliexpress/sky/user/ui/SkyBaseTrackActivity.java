package com.aliexpress.sky.user.ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class SkyBaseTrackActivity extends SkyBaseStatusBarActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567102746")) {
            iSurgeon.surgeon$dispatch("-567102746", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083931738")) {
            iSurgeon.surgeon$dispatch("-2083931738", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451835158")) {
            iSurgeon.surgeon$dispatch("-1451835158", new Object[]{this});
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onPause();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409430435")) {
            iSurgeon.surgeon$dispatch("-409430435", new Object[]{this});
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onResume();
        }
    }
}
