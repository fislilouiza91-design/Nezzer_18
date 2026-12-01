package com.aliexpress.sky.user.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.p;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyKCBVerifyFragment;
import com.aliexpress.sky.user.util.c0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/sky/user/ui/SkyKCBVerifyActivity;", "Lcom/aliexpress/sky/user/ui/SkyBaseTrackActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyKCBVerifyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyKCBVerifyActivity.kt\ncom/aliexpress/sky/user/ui/SkyKCBVerifyActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class SkyKCBVerifyActivity extends SkyBaseTrackActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long c;

    @Nullable
    public l61.d d;

    @NotNull
    public final String a = "SkyVerifyActivity";
    public int b = 2;

    @NotNull
    public final SkyKCBVerifyActivity$broadcastReceiver$1 e = new BroadcastReceiver() { // from class: com.aliexpress.sky.user.ui.SkyKCBVerifyActivity$broadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "938709990")) {
                iSurgeon.surgeon$dispatch("938709990", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (kotlin.jvm.internal.i.a(intent.getAction(), "SKY_BROADCAST_ACTION_KCB_VERIFY_RESULT")) {
                Bundle extras = intent.getExtras();
                Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("sky_broadcast_key_kcb_verify_result")) : null;
                if (numValueOf != null) {
                    this.this$0.b = numValueOf.intValue();
                }
                int i = this.this$0.b;
                if (i == 0) {
                    c0.f("AEMember_KR_KCB_Verify_Failed", new HashMap());
                    l61.d dVar = this.this$0.d;
                    if (dVar != null) {
                        dVar.c();
                    }
                } else if (i == 1) {
                    c0.f("AEMember_KR_KCB_Verify_Success", new HashMap());
                    l61.d dVar2 = this.this$0.d;
                    if (dVar2 != null) {
                        dVar2.b();
                    }
                } else if (i == 2) {
                    c0.f("AEMember_KR_KCB_Verify_Cancel", new HashMap());
                    l61.d dVar3 = this.this$0.d;
                    if (dVar3 != null) {
                        dVar3.e();
                    }
                }
                this.this$0.finish();
            }
        }
    };

    @Override // com.aliexpress.sky.user.ui.SkyBaseActivity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404447698")) {
            iSurgeon.surgeon$dispatch("-1404447698", new Object[]{this});
            return;
        }
        super.onBackPressed();
        Intent intentB = android.taobao.windvane.jsbridge.api.c.b("SKY_BROADCAST_ACTION_KCB_VERIFY_RESULT");
        Bundle bundle = new Bundle();
        bundle.putInt("sky_broadcast_key_kcb_verify_result", 2);
        intentB.putExtras(bundle);
        if (getBaseContext() == null) {
            l2.a.b(com.aidc.immortal.a.a).d(intentB);
            return;
        }
        Context baseContext = getBaseContext();
        if (baseContext != null) {
            l2.a.b(baseContext).d(intentB);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275652593")) {
            iSurgeon.surgeon$dispatch("-275652593", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558530);
        if (savedInstanceState != null) {
            this.c = savedInstanceState.getLong("TransactionId");
        } else {
            this.c = getIntent().getLongExtra("TransactionId", -1L);
        }
        long j = this.c;
        l61.c cVarA = k61.f.a(j);
        if (cVarA != null) {
            k61.f.c(j);
            if (cVarA instanceof l61.d) {
                this.d = (l61.d) cVarA;
            }
        }
        l2.a.b(this).c(this.e, p.a("SKY_BROADCAST_ACTION_KCB_VERIFY_RESULT"));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.i.e(supportFragmentManager, "supportFragmentManager");
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        try {
            bVar.j(2131362901, SkyKCBVerifyFragment.j.a(), "SkyKCBVerifyFragment");
            bVar.o(true);
        } catch (Exception e) {
            if (e.getMessage() != null) {
                dm.j.a("SkyKCBVerifyActivity_commitAllowingStateLoss_error", e);
            }
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433196815")) {
            iSurgeon.surgeon$dispatch("433196815", new Object[]{this});
            return;
        }
        l2.a.b(this).e(this.e);
        super.onDestroy();
        com.aliexpress.service.utils.l.e(this.a, this + " onDestroy", new Object[0]);
    }
}
