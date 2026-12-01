package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.fragment.app.FragmentActivity;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @NotNull
    public final ArrayList b = new ArrayList();

    public a(@Nullable FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092946054")) {
            iSurgeon.surgeon$dispatch("1092946054", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1170985210")) {
            iSurgeon2.surgeon$dispatch("1170985210", new Object[]{this, arrayList});
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vm.e.a().g((vm.b) it.next());
        }
        arrayList.clear();
    }

    public final void b(@NotNull String str, @NotNull me0.a aVar) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272000215")) {
            iSurgeon.surgeon$dispatch("-1272000215", new Object[]{this, str, aVar});
            return;
        }
        StringBuilder sb = new StringBuilder();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "824716308")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("824716308", new Object[]{this});
        } else {
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity == null) {
                str2 = null;
            } else {
                str2 = fragmentActivity.getClass().getSimpleName() + fragmentActivity.hashCode();
            }
        }
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        vm.b bVar = new vm.b(a0.b(sb, str2, str), aVar);
        this.b.add(bVar);
        vm.e.a().b(bVar);
    }
}
