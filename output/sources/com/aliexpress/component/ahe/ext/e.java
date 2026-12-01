package com.aliexpress.component.ahe.ext;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25396a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Rect f25397b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1474638388") ? (Rect) iSurgeon.surgeon$dispatch("1474638388", new Object[]{this}) : e.f25397b;
        }
    }

    static {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        f25397b = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
