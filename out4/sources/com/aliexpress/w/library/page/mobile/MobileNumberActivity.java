package com.aliexpress.w.library.page.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.p;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.mobile.fragment.MobileNumberFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import l2.a;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/aliexpress/w/library/page/mobile/MobileNumberActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MobileNumberActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public BroadcastReceiver b;

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202187381")) {
            iSurgeon.surgeon$dispatch("-202187381", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560032);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("bundle_data");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        MobileNumberFragment mobileNumberFragment = new MobileNumberFragment();
        if (serializableExtra != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bundle_data", serializableExtra);
            mobileNumberFragment.setArguments(bundle);
        }
        l lVar = l.a;
        bVarA.j(2131363631, mobileNumberFragment, "MobileNumberFragment");
        bVarA.o(false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        BroadcastReceiver broadcastReceiver = InstrumentAPI.support(iSurgeon2, "-296547874") ? (BroadcastReceiver) iSurgeon2.surgeon$dispatch("-296547874", new Object[]{this}) : new BroadcastReceiver() { // from class: com.aliexpress.w.library.page.mobile.MobileNumberActivity$makeReceiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1617676459")) {
                    iSurgeon3.surgeon$dispatch("-1617676459", new Object[]{this, context, intent});
                    return;
                }
                if (i.a(intent != null ? intent.getAction() : null, "wallet_change_phone_success")) {
                    this.this$0.finish();
                }
            }
        };
        IntentFilter intentFilterA = p.a("wallet_change_phone_success");
        this.b = broadcastReceiver;
        a.b(this).c(broadcastReceiver, intentFilterA);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819495541")) {
            iSurgeon.surgeon$dispatch("-1819495541", new Object[]{this});
            return;
        }
        super.onDestroy();
        BroadcastReceiver broadcastReceiver = this.b;
        if (broadcastReceiver != null) {
            a.b(this).e(broadcastReceiver);
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
