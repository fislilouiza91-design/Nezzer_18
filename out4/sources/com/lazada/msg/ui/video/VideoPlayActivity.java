package com.lazada.msg.ui.video;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VideoPlayActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String EXTRA_KEY_VIDEO_PATH = "key_video_path";

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737025681")) {
            iSurgeon.surgeon$dispatch("1737025681", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        String[] stringArrayExtra = getIntent().getStringArrayExtra(EXTRA_KEY_VIDEO_PATH);
        if (stringArrayExtra == null || stringArrayExtra.length == 0) {
            finish();
            return;
        }
        setContentView(2131558532);
        a aVar = new a();
        aVar.J2(new lp1.a(aVar, stringArrayExtra));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        bVar.g(2131363641, aVar, (String) null, 1);
        bVar.o(false);
    }
}
