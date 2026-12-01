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
public class NotificationSettingActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f8705b = o.b("ae_notification_setting", "forceToOld", "false");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fragment f8706a;

    public static boolean isNotificationForceToOld() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132744527") ? ((Boolean) iSurgeon.surgeon$dispatch("-2132744527", new Object[0])).booleanValue() : f8705b;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413131830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("413131830", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void onCreate(Bundle bundle) {
        String queryParameter;
        String queryParameter2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444975724")) {
            iSurgeon.surgeon$dispatch("1444975724", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558447);
        ISurgeon iSurgeon2 = $surgeonFlag;
        NotificationExtendView notificationExtendView = null;
        if (InstrumentAPI.support(iSurgeon2, "-1973352246")) {
            queryParameter = (String) iSurgeon2.surgeon$dispatch("-1973352246", new Object[]{this});
        } else {
            Uri data = getIntent().getData();
            queryParameter = (data == null || data.getQueryParameter("from") == null) ? null : data.getQueryParameter("from");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "744701651")) {
            queryParameter2 = (String) iSurgeon3.surgeon$dispatch("744701651", new Object[]{this});
        } else {
            Uri data2 = getIntent().getData();
            queryParameter2 = (data2 == null || data2.getQueryParameter("pageTitle") == null) ? null : data2.getQueryParameter("pageTitle");
        }
        boolean z10 = f8705b;
        if (z10 && !"messages".equals(queryParameter)) {
            notificationExtendView = new NotificationExtendView(this);
        }
        try {
            IMessageService iMessageService = (IMessageService) li.a.f14610b.a(IMessageService.class);
            if (iMessageService != null) {
                if (z10) {
                    this.f8706a = iMessageService.startNotificationSettingFragment(notificationExtendView);
                } else if ("messages".equals(queryParameter) || "setting".equals(queryParameter)) {
                    this.f8706a = iMessageService.startNotificationSettingFragment(queryParameter2);
                } else {
                    this.f8706a = new NotificationSettingsFragment();
                }
            }
            if (this.f8706a == null) {
                return;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.j(2131362937, this.f8706a, "notificationFragment");
            bVar.o(true);
        } catch (Exception e10) {
            eu0.i.a("NotificationSettingActivity_onCreate", e10);
            com.aliexpress.service.utils.l.d(((AEBasicActivity) this).TAG, e10, new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
