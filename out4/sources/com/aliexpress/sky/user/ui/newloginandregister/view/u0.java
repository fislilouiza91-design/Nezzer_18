package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 implements zl.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public u0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public static void c(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078205876")) {
            iSurgeon.surgeon$dispatch("1078205876", new Object[]{skyLoginOrRegisterFragment});
        } else {
            skyLoginOrRegisterFragment.J = false;
        }
    }

    public static void d(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80034905")) {
            iSurgeon.surgeon$dispatch("80034905", new Object[]{skyLoginOrRegisterFragment});
        } else {
            skyLoginOrRegisterFragment.J = false;
        }
    }

    public final void a(@Nullable RetrievePasswordInfo retrievePasswordInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650317825")) {
            iSurgeon.surgeon$dispatch("1650317825", new Object[]{this, retrievePasswordInfo, null});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        Activity activity = skyLoginOrRegisterFragment.getActivity();
        if (activity != null) {
            String str = !TextUtils.isEmpty(retrievePasswordInfo.passwordRetrieveH5Url) ? retrievePasswordInfo.passwordRetrieveH5Url : skyLoginOrRegisterFragment.m;
            if (com.aliexpress.sky.user.manager.c0.g().k().f()) {
                com.aliexpress.sky.user.manager.c0.g().k().j(activity, str);
            } else {
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse(str));
                activity.startActivity(intentB);
            }
        }
        skyLoginOrRegisterFragment.a.postDelayed(new androidx.activity.i(skyLoginOrRegisterFragment, 7), 2000L);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668478583")) {
            iSurgeon.surgeon$dispatch("1668478583", new Object[]{this, 1099, "", null});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        Activity activity = skyLoginOrRegisterFragment.getActivity();
        if (activity != null) {
            boolean zF = com.aliexpress.sky.user.manager.c0.g().k().f();
            String str = skyLoginOrRegisterFragment.m;
            if (zF) {
                com.aliexpress.sky.user.manager.c0.g().k().j(activity, str);
            } else {
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse(str));
                activity.startActivity(intentB);
            }
        }
        skyLoginOrRegisterFragment.a.postDelayed(new com.alibaba.aliexpresshd.home.ui.y(skyLoginOrRegisterFragment, 4), 2000L);
    }
}
