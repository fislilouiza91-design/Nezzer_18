package com.aliexpress.w.library.page.home;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import kotlin.Metadata;
import kotlin.l;
import oi.d;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/library/page/home/WalletHomeMyCardActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletHomeMyCardActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-413901481")) {
            iSurgeon.surgeon$dispatch("-413901481", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558650);
        d.e(Color.parseColor("#f2f2f2"), 0, this);
        d.g(this);
        ((AliExpressWalletActionBar) findViewById(2131361908)).setTitle(getString(2131886774));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        WalletHomeMyCardFragment walletHomeMyCardFragmentA = WalletHomeMyCardFragment.k.a();
        walletHomeMyCardFragmentA.W2();
        l lVar = l.a;
        bVar.j(2131363631, walletHomeMyCardFragmentA, "WalletHomeMyCard");
        bVar.o(false);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
