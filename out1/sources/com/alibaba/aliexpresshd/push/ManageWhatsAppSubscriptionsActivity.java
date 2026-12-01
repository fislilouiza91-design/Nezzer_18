package com.alibaba.aliexpresshd.push;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentManager;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ManageWhatsAppSubscriptionsActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744211228")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("744211228", new Object[]{this})).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.ManageWhatsAppSubscriptionsFragment, com.aliexpress.framework.base.AEBasicFragment] */
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477777094")) {
            iSurgeon.surgeon$dispatch("477777094", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558448);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        String stringExtra = getIntent().getStringExtra("pageTitle");
        ?? manageWhatsAppSubscriptionsFragment = new ManageWhatsAppSubscriptionsFragment();
        manageWhatsAppSubscriptionsFragment.f8659i = new com.aliexpress.service.task.task.async.a();
        manageWhatsAppSubscriptionsFragment.f8661k = CodeInputView.EMPTY_TEXT;
        manageWhatsAppSubscriptionsFragment.f8662l = 0;
        manageWhatsAppSubscriptionsFragment.f8673w = new Handler();
        manageWhatsAppSubscriptionsFragment.f8661k = stringExtra;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131362937, manageWhatsAppSubscriptionsFragment, "ManageEDMsubscriptionsFragment");
        bVar.o(true);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
