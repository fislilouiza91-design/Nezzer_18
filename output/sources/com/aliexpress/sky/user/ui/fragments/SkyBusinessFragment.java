package com.aliexpress.sky.user.ui.fragments;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.c0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyBusinessFragment extends s61.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f39527b = new a();

    public class a implements n61.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // n61.d
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1037265098")) {
                iSurgeon.surgeon$dispatch("-1037265098", new Object[]{this});
            } else {
                SkyBusinessFragment.this.J2();
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766072740")) {
            iSurgeon.surgeon$dispatch("-766072740", new Object[]{this, str});
            return;
        }
        try {
            String str2 = "";
            if (x.f(str)) {
                String[] strArrSplit = str.split("\\|");
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    if (i12 == 0) {
                        str2 = strArrSplit[i12];
                    } else if (i12 == 1) {
                        String str3 = strArrSplit[i12];
                    }
                }
            }
            Activity activityR = PopLayer.m().r();
            if (activityR != null) {
                if (c0.g().k().f()) {
                    c0.g().k().j(activityR, str2);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(Uri.parse(str2));
                activityR.startActivity(intent);
            }
        } catch (Exception e12) {
            j.a("SkyBusinessFragment_handleDisabledAccountClick_error", e12);
        }
    }

    public boolean I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010600899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1010600899", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421648285")) {
            iSurgeon.surgeon$dispatch("-421648285", new Object[]{this});
            return;
        }
        l.e("SkyBusinessFragment", "onCountryChanged " + this, new Object[0]);
    }

    public final void K2(@StringRes int i12, @StringRes int i13, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252295585")) {
            iSurgeon.surgeon$dispatch("-1252295585", new Object[]{this, Integer.valueOf(R.string.skyuser_account_disabled_title), Integer.valueOf(i12), Integer.valueOf(R.string.skyuser_cancel), Integer.valueOf(i13), bVar});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.alibaba.felin.optional.dialog.b bVar2 = new com.alibaba.felin.optional.dialog.b(activity);
            bVar2.f12645a.h(R.string.skyuser_account_disabled_title);
            bVar2.c(i12);
            Resources resources = getResources();
            bVar2.e(resources.getString(R.string.skyuser_cancel).toUpperCase(resources.getConfiguration().locale), new com.aliexpress.sky.user.ui.fragments.b(bVar));
            bVar2.g(resources.getString(i13).toUpperCase(resources.getConfiguration().locale), new com.aliexpress.sky.user.ui.fragments.a(bVar));
            bVar2.i();
        }
    }

    @Override // s61.e, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676700670")) {
            iSurgeon.surgeon$dispatch("676700670", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        if (I2()) {
            SkyConfigManager.l().i(this.f39527b);
        }
    }

    @Override // s61.e, androidx.fragment.app.Fragment
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263536962")) {
            iSurgeon.surgeon$dispatch("-263536962", new Object[]{this});
            return;
        }
        super.onDestroy();
        if (I2()) {
            SkyConfigManager.l().y(this.f39527b);
        }
    }
}
