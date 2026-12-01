package com.aliexpress.sky.user.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import com.alibaba.sky.auth.user.pojo.BindPhoneParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyBindPhoneFragment;
import com.aliexpress.sky.user.util.x;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyBindPhoneActivity extends SkyBaseTrackActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final a a = new a();
    public BindPhoneParam b;

    public class a implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public void onEventHandler(EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1137086268")) {
                iSurgeon.surgeon$dispatch("-1137086268", new Object[]{this, eventBean});
                return;
            }
            EventType eventType = eventBean.eventType;
            if (eventType != null && eventType.name.equals("BindPhoneEvent") && eventBean.eventType.id == 1007) {
                SkyBindPhoneActivity.this.finish();
            }
        }
    }

    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659775809")) {
            iSurgeon.surgeon$dispatch("-1659775809", new Object[]{this});
            return;
        }
        super/*android.app.Activity*/.finish();
        try {
            com.aliexpress.sky.user.manager.c.c().d(this);
        } catch (Exception e) {
            dm.j.a("SkyBindPhoneActivityFinish", e);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseActivity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069178044")) {
            iSurgeon.surgeon$dispatch("2069178044", new Object[]{this});
        } else if (this.b == null || !SkyConfigManager.l().h(this.b.countryCode)) {
            super.onBackPressed();
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790274589")) {
            iSurgeon.surgeon$dispatch("790274589", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131560744);
        x.e(this);
        x.h(this);
        x.d(this);
        Intent intent = getIntent();
        if (intent != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            Serializable serializableExtra = intent.getSerializableExtra("bindPhoneParam");
            if (serializableExtra instanceof BindPhoneParam) {
                try {
                    BindPhoneParam bindPhoneParam = (BindPhoneParam) serializableExtra;
                    this.b = bindPhoneParam;
                    SkyBindPhoneFragment skyBindPhoneFragment = new SkyBindPhoneFragment();
                    skyBindPhoneFragment.u = 0;
                    skyBindPhoneFragment.v = new Handler(Looper.getMainLooper());
                    skyBindPhoneFragment.h = bindPhoneParam;
                    bVarA.j(2131362937, skyBindPhoneFragment, "bindPhoneFragment");
                    bVarA.o(true);
                    EventCenter.b().e(this.a, new EventType[]{EventType.build("BindPhoneEvent", CloseFrame.NO_UTF8)});
                } catch (Exception e) {
                    com.aliexpress.service.utils.l.d("SkyBindPhoneActivity", e, new Object[0]);
                    dm.j.a("SkyBindPhoneActivity", e);
                }
            }
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597219485")) {
            iSurgeon.surgeon$dispatch("597219485", new Object[]{this});
        } else {
            super.onDestroy();
            EventCenter.b().f(this.a);
        }
    }
}
