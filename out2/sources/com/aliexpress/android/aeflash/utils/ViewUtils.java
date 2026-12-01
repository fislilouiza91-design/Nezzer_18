package com.aliexpress.android.aeflash.utils;

import android.app.Application;
import android.view.View;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ViewUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final ViewUtils a = new ViewUtils();

    @NotNull
    public static final kotlin.e b = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.android.aeflash.utils.ViewUtils$screenWidth$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m202invoke() {
            int width = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1009525520")) {
                return (Integer) iSurgeon.surgeon$dispatch("1009525520", new Object[]{this});
            }
            AESreFlash.a aVar = AESreFlash.f;
            if (aVar.a().d() != null) {
                Application applicationD = aVar.a().d();
                kotlin.jvm.internal.i.c(applicationD);
                Object systemService = applicationD.getSystemService("window");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
                }
                width = ((WindowManager) systemService).getDefaultDisplay().getWidth();
            }
            return Integer.valueOf(width);
        }
    });

    @NotNull
    public static final kotlin.e c = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.android.aeflash.utils.ViewUtils$screenHeight$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m201invoke() {
            int height = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2104670733")) {
                return (Integer) iSurgeon.surgeon$dispatch("2104670733", new Object[]{this});
            }
            AESreFlash.a aVar = AESreFlash.f;
            if (aVar.a().d() != null) {
                Application applicationD = aVar.a().d();
                kotlin.jvm.internal.i.c(applicationD);
                Object systemService = applicationD.getSystemService("window");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
                }
                height = ((WindowManager) systemService).getDefaultDisplay().getHeight();
            }
            return Integer.valueOf(height);
        }
    });

    @NotNull
    public final int[] a(@NotNull View view, @Nullable View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287267931")) {
            return (int[]) iSurgeon.surgeon$dispatch("-287267931", new Object[]{this, view, view2});
        }
        kotlin.jvm.internal.i.f(view, "view");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }
}
