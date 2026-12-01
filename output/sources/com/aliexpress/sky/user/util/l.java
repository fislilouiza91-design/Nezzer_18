package com.aliexpress.sky.user.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f40182a;

    public l(Activity activity) {
        this.f40182a = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067224816")) {
            iSurgeon.surgeon$dispatch("2067224816", new Object[]{this, view});
            return;
        }
        try {
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(Uri.parse("https://rule.alibaba.com/rule/detail/2042.htm"));
            this.f40182a.startActivity(intent);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
            dm.j.a("SkyAccountDialogUtils_tv_content_click_error", e12);
        }
    }
}
