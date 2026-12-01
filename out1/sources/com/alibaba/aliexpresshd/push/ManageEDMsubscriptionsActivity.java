package com.alibaba.aliexpresshd.push;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ManageEDMsubscriptionsActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734244808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("734244808", new Object[]{this})).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.fragment.app.b, androidx.fragment.app.p0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public void onCreate(Bundle bundle) {
        ?? manageEDMsubscriptionsFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000817510")) {
            iSurgeon.surgeon$dispatch("-2000817510", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558448);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        Intent intent = getIntent();
        if (NotificationSettingActivity.isNotificationForceToOld()) {
            manageEDMsubscriptionsFragment = new ManageEDMsubscriptionsFragment((ArrayList) intent.getSerializableExtra("datalist"));
        } else {
            String stringExtra = intent.getStringExtra("pageTitle");
            String stringExtra2 = intent.getStringExtra("statusType");
            ManageEDMsubscriptionsFragment manageEDMsubscriptionsFragment2 = new ManageEDMsubscriptionsFragment();
            manageEDMsubscriptionsFragment2.f8638e = new com.aliexpress.service.task.task.async.a();
            manageEDMsubscriptionsFragment2.f8640g = stringExtra;
            manageEDMsubscriptionsFragment2.f8641h = stringExtra2;
            manageEDMsubscriptionsFragment = manageEDMsubscriptionsFragment2;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        ?? bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131362937, manageEDMsubscriptionsFragment, "ManageEDMsubscriptionsFragment");
        bVar.o(true);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
