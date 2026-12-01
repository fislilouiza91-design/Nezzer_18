package com.alibaba.aliexpresshd.home.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/HomeFragmentActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HomeFragmentActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38398481")) {
            iSurgeon.surgeon$dispatch("38398481", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1760344181")) {
            iSurgeon.surgeon$dispatch("1760344181", new Object[]{this, savedInstanceState});
            return;
        }
        setTheme(2131951706);
        o40.h hVar = o40.h.a;
        o40.j jVar = o40.j.a;
        String strC0 = jVar.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": lifecycle--HomeFragmentActivity.onCreate start"));
            if (hVar.d()) {
                hVar.a().add("lifecycle--HomeFragmentActivity.onCreate start");
            }
        }
        jVar.N1();
        AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
        com.aliexpress.module.launcher.monitor.d.a.a.getClass();
        com.aliexpress.module.launcher.monitor.d.d();
        super.onCreate(savedInstanceState);
        setContentView(2131558521);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131364635, new ANCHomeTabViewPagerFragment(), null);
        bVar.o(true);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
