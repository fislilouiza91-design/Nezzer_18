package com.aliexpress.sky.user.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.aliexpress.featuremanager.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import net.openid.appauth.AuthorizationManagementActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyRedirectUriReceiverActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549036949")) {
            iSurgeon.surgeon$dispatch("-549036949", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        if (!p.h(this).k("oidcOnly")) {
            finish();
        } else {
            startActivity(AuthorizationManagementActivity.createResponseHandlingIntent(this, getIntent().getData()));
            finish();
        }
    }
}
