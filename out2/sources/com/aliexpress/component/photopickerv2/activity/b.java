package com.aliexpress.component.photopickerv2.activity;

import android.view.MenuItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements NavigationBarView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhotoPickerHomeFragment a;

    public b(PhotoPickerHomeFragment photoPickerHomeFragment) {
        this.a = photoPickerHomeFragment;
    }

    public final boolean a(@NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152960107")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-152960107", new Object[]{this, menuItem})).booleanValue();
        }
        i.g(menuItem, "item");
        this.a.H2(menuItem.getItemId());
        return true;
    }
}
