package com.aliexpress.component.ahe.demo;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEUnitTestActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733617907")) {
            iSurgeon.surgeon$dispatch("1733617907", new Object[]{this, bundle});
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
            setContentView(2131559684);
        }
    }
}
