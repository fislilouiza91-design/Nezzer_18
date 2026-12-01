package com.aliexpress.module.navigation.dispatchers;

import android.app.Activity;
import android.app.AlertDialog;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.j;
import com.aliexpress.module.navigation.annotation.OuterSupport;
import com.aliexpress.service.nav.Nav;
import eu0.i;
import java.io.Serializable;
import java.util.HashMap;
import zl.d;
import zt0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@OuterSupport(path = "account/auto_login")
public class AEAccountAutoLogin extends com.aliexpress.module.navigation.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements zt0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f33041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33042b;

        /* JADX INFO: renamed from: com.aliexpress.module.navigation.dispatchers.AEAccountAutoLogin$a$a, reason: collision with other inner class name */
        public class C0285a implements d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0285a() {
            }

            @Override // zl.d
            public final void a(int i12, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1505034438")) {
                    iSurgeon.surgeon$dispatch("-1505034438", new Object[]{this, Integer.valueOf(i12), str, verificationCodeInfo, serializable});
                } else {
                    new AlertDialog.Builder(a.this.f33041a).setMessage("账号自动登录失败，请重试").setPositiveButton("确定", new com.aliexpress.module.navigation.dispatchers.a(this)).create().show();
                }
            }

            @Override // zl.d
            public final void b(LoginInfo loginInfo, Serializable serializable) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "834806666")) {
                    iSurgeon.surgeon$dispatch("834806666", new Object[]{this, loginInfo, serializable});
                    return;
                }
                a aVar = a.this;
                Nav.d(aVar.f33041a).z("aliexpress://home");
                Activity activity = aVar.f33041a;
                if (activity.isFinishing()) {
                    return;
                }
                activity.finish();
            }
        }

        public a(Activity activity, String str) {
            this.f33041a = activity;
            this.f33042b = str;
        }

        @Override // zt0.a
        public final void a(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2011670519")) {
                iSurgeon.surgeon$dispatch("2011670519", new Object[]{this, Boolean.valueOf(z12)});
                return;
            }
            if (!z12) {
                this.f33041a.finish();
                return;
            }
            try {
                HashMap<String, String> mapC = j.c(this.f33042b);
                String str = mapC.get("email");
                String str2 = mapC.get(VerifyEntryActivity.SCENE_PWD);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    bg0.a.a(str, str2, ne.a.c(com.aidc.immortal.a.f8351a), new C0285a());
                }
            } catch (Exception e12) {
                i.a("AEAccountAutoLogin_error", e12);
                e12.printStackTrace();
            }
        }
    }

    @Override // com.aliexpress.module.navigation.a
    public final void run(h hVar, Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677838507")) {
            iSurgeon.surgeon$dispatch("-1677838507", new Object[]{this, hVar, activity, str});
        } else {
            b.f75667a.b(new a(activity, str));
        }
    }
}
