package com.aliexpress.component.ahe.event;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final Rect b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1219111644") ? (Rect) iSurgeon.surgeon$dispatch("-1219111644", new Object[]{this}) : i.b;
        }
    }

    static {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        b = new Rect(0, (int) (displayMetrics.density * 64), displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
