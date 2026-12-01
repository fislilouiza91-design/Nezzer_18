package com.aliexpress.w.library.page.setting;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.content.res.a;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;
import kotlin.Metadata;
import oi.d;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/library/page/setting/WalletSettingActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletSettingActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
        if (InstrumentAPI.support(iSurgeon, "402003309")) {
            iSurgeon.surgeon$dispatch("402003309", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560033);
        d.e(a.b(getResources(), 2131101134, (Resources.Theme) null), 0, this);
        d.g(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        bVar.j(2131363631, new WalletSettingFragment(), "WalletSettingFragment");
        bVar.o(false);
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
