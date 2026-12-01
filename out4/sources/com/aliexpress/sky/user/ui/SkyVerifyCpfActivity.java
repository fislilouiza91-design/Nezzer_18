package com.aliexpress.sky.user.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import com.alibaba.sky.auth.user.pojo.CpfVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyVerifyCpfActivity extends SkyBaseTrackActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void hideKeyboard() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666873914")) {
            iSurgeon.surgeon$dispatch("666873914", new Object[]{this});
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || getWindow().getAttributes().softInputMode == 2 || getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 2);
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseActivity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147174699")) {
            iSurgeon.surgeon$dispatch("147174699", new Object[]{this});
            return;
        }
        super.onBackPressed();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-7590936")) {
            iSurgeon2.surgeon$dispatch("-7590936", new Object[]{this});
        } else {
            l2.a.b(this).d(android.taobao.windvane.jsbridge.api.c.b("BROADCAST_CPF_TO_SNS_CANCEL"));
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    @RequiresApi(api = 23)
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597541452")) {
            iSurgeon.surgeon$dispatch("597541452", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558492);
        Intent intent = getIntent();
        if (intent != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            Serializable serializableExtra = intent.getSerializableExtra("verifyCPFIntentParam");
            if (serializableExtra instanceof CpfVerifyRequestParams) {
                bVarA.j(2131363641, SkyCpfVerifyFragment.x.a((CpfVerifyRequestParams) serializableExtra), "CpfVerifyFragment");
                bVarA.o(false);
            }
        }
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473523842")) {
            iSurgeon.surgeon$dispatch("1473523842", new Object[]{this});
        } else {
            super.onStop();
            hideKeyboard();
        }
    }
}
