package up1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.lazada.msg.ui.view.tabs.AETabLayout;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AETabLayout a;
    public final List<T> b;
    public final int c;
    public final d.b d;
    public boolean e;

    public a(@NonNull AETabLayout aETabLayout, List list, int i, d.b bVar) {
        this.a = aETabLayout;
        this.b = list;
        this.c = i;
        this.d = bVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972989001")) {
            iSurgeon.surgeon$dispatch("-1972989001", new Object[]{this});
            return;
        }
        if (this.e) {
            throw new IllegalStateException("ListTabLayoutMediator is already attached");
        }
        this.e = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-99689780");
        AETabLayout aETabLayout = this.a;
        int i = this.c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-99689780", new Object[]{this});
        } else {
            aETabLayout.removeAllTabs();
            int size = this.b.size();
            for (int i2 = 0; i2 < size; i2++) {
                TabLayout.h hVarNewTab = aETabLayout.newTab();
                this.d.l(hVarNewTab, i2);
                aETabLayout.addTab(hVarNewTab, false);
            }
            if (size > 0 && i >= 0 && i < aETabLayout.getTabCount() && i != aETabLayout.getSelectedTabPosition()) {
                aETabLayout.selectTab(aETabLayout.getTabAt(i));
            }
        }
        if (i >= 0) {
            aETabLayout.setScrollPosition(i, BitmapDescriptorFactory.HUE_RED, true);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822230953")) {
            iSurgeon.surgeon$dispatch("822230953", new Object[]{this});
        } else {
            this.e = false;
        }
    }
}
