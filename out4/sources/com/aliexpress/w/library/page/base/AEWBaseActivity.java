package com.aliexpress.w.library.page.base;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "checkLogin", "processGlobalParams", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AEWBaseActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a = new Handler(Looper.getMainLooper());

    public static final class a implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1888306951")) {
                iSurgeon.surgeon$dispatch("-1888306951", new Object[]{this});
            } else {
                AEWBaseActivity.access$onLoginFailed(AEWBaseActivity.this);
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1028920812")) {
                iSurgeon.surgeon$dispatch("-1028920812", new Object[]{this});
            } else {
                AEWBaseActivity.access$onSignInSuccess(AEWBaseActivity.this);
            }
        }
    }

    public static final void access$onLoginFailed(AEWBaseActivity aEWBaseActivity) {
        aEWBaseActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880120741")) {
            iSurgeon.surgeon$dispatch("-880120741", new Object[]{aEWBaseActivity});
        }
    }

    public static final void access$onSignInSuccess(AEWBaseActivity aEWBaseActivity) {
        aEWBaseActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122854048")) {
            iSurgeon.surgeon$dispatch("2122854048", new Object[]{aEWBaseActivity});
        }
    }

    public static void n(AEWBaseActivity aEWBaseActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522696255")) {
            iSurgeon.surgeon$dispatch("-522696255", new Object[]{aEWBaseActivity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2122854048")) {
            iSurgeon2.surgeon$dispatch("2122854048", new Object[]{aEWBaseActivity});
        }
    }

    public void checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31591367")) {
            iSurgeon.surgeon$dispatch("31591367", new Object[]{this});
            return;
        }
        try {
            if (j61.a.b().k()) {
                this.a.post(new com.aliexpress.android.aesearch.category.module.content.floor.lv3.b(this, 5));
            } else {
                bg0.a.b(this, new a());
            }
        } catch (Throwable unused) {
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229717479")) {
            iSurgeon.surgeon$dispatch("229717479", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        checkLogin();
        processGlobalParams();
    }

    public final void processGlobalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811606922")) {
            iSurgeon.surgeon$dispatch("811606922", new Object[]{this});
            return;
        }
        pe1.a aVar = pe1.a.a;
        aVar.a();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("source") : null;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra(OpenSourceData.BUSINESS_REDIRECT_URL) : null;
        Intent intent3 = getIntent();
        String stringExtra3 = intent3 != null ? intent3.getStringExtra(OpenSourceData.BIZ_SCENE_URL) : null;
        OpenSourceData openSourceData = new OpenSourceData();
        openSourceData.setSource(stringExtra);
        openSourceData.setBusinessRedirectUrl(stringExtra2);
        Intent intent4 = getIntent();
        String stringExtra4 = intent4 != null ? intent4.getStringExtra("ext_data") : null;
        if (stringExtra4 != null) {
            try {
                aVar.f(JSON.parseObject(stringExtra4));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        aVar.h(openSourceData);
        aVar.g(stringExtra3);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
