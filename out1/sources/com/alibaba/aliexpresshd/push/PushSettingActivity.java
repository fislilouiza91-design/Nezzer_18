package com.alibaba.aliexpresshd.push;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.message.service.IMessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PushSettingActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f8743b = o.b("ae_notification_setting", "forceToOld", "false");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fragment f8744a;

    public static boolean isNotificationForceToOld() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1888281952") ? ((Boolean) iSurgeon.surgeon$dispatch("1888281952", new Object[0])).booleanValue() : f8743b;
    }

    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438463083") ? (String) iSurgeon.surgeon$dispatch("1438463083", new Object[]{this}) : "pushNotificationSetting";
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892784283")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-892784283", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onCreate(Bundle bundle) {
        String queryParameter;
        String queryParameter2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911958877")) {
            iSurgeon.surgeon$dispatch("911958877", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558447);
        ISurgeon iSurgeon2 = $surgeonFlag;
        NotificationExtendView notificationExtendView = null;
        if (InstrumentAPI.support(iSurgeon2, "1193533307")) {
            queryParameter = (String) iSurgeon2.surgeon$dispatch("1193533307", new Object[]{this});
        } else {
            Uri data = getIntent().getData();
            queryParameter = (data == null || data.getQueryParameter("from") == null) ? null : data.getQueryParameter("from");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1946152642")) {
            queryParameter2 = (String) iSurgeon3.surgeon$dispatch("1946152642", new Object[]{this});
        } else {
            Uri data2 = getIntent().getData();
            queryParameter2 = (data2 == null || data2.getQueryParameter("pageTitle") == null) ? null : data2.getQueryParameter("pageTitle");
        }
        boolean z10 = f8743b;
        if (z10 && !"messages".equals(queryParameter)) {
            notificationExtendView = new NotificationExtendView(this);
        }
        try {
            IMessageService iMessageService = (IMessageService) li.a.f14610b.a(IMessageService.class);
            if (iMessageService != null) {
                if (z10) {
                    this.f8744a = iMessageService.startNotificationSettingFragment(notificationExtendView);
                } else {
                    this.f8744a = iMessageService.startNotificationSettingFragment(queryParameter2);
                }
            }
            if (this.f8744a == null) {
                return;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.j(2131362937, this.f8744a, "notificationFragment");
            bVar.o(true);
        } catch (Exception e10) {
            eu0.i.a("PushSettingActivity_onCreate", e10);
            com.aliexpress.service.utils.l.d(((AEBasicActivity) this).TAG, e10, new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
