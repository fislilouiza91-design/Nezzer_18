package com.aliexpress.sky.user.ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class SkyBaseStatusBarActivity extends SkyBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357717980")) {
            iSurgeon.surgeon$dispatch("1357717980", new Object[]{this, bundle});
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980215268")) {
            iSurgeon.surgeon$dispatch("-980215268", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }
}
