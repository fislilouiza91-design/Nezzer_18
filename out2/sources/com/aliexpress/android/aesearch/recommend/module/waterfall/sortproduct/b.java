package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ae_dai_wrapper.service.UserTrackActionType;
import du.f;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final void a(@Nullable SortProductModule sortProductModule, @NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577592780")) {
            iSurgeon.surgeon$dispatch("-577592780", new Object[]{this, "Page_Home", "appJustForYouNew", sortProductModule, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA != null && bVarA.isBXEnable()) {
            f fVarA = new f.a().i("Page_Home").d("appJustForYouNew").c((String[]) Arrays.copyOf(strArr, strArr.length)).e(sortProductModule).j(UserTrackActionType.COMMIT_ENTER).a();
            i.e(fVarA, "trackParams");
            bVarA.trackUserAction(fVarA);
        }
    }

    public final void b(@Nullable SortProductModule sortProductModule, @NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239849875")) {
            iSurgeon.surgeon$dispatch("1239849875", new Object[]{this, "Page_Home", "appJustForYouNew", sortProductModule, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA != null && bVarA.isBXEnable()) {
            f fVarA = new f.a().i("Page_Home").d("appJustForYouNew").c((String[]) Arrays.copyOf(strArr, strArr.length)).e(sortProductModule).j(UserTrackActionType.COMMIT_LEAVE).a();
            i.e(fVarA, "trackParams");
            bVarA.trackUserAction(fVarA);
        }
    }

    public final void c(@NotNull String str, @NotNull String str2, @NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473896883")) {
            iSurgeon.surgeon$dispatch("-473896883", new Object[]{this, "Page_Home", str, str2, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA != null && bVarA.isBXEnable()) {
            f fVarA = new f.a().i("Page_Home").b(str).d(str2).c((String[]) Arrays.copyOf(strArr, strArr.length)).j(UserTrackActionType.COMMIT_NEW_TAP).a();
            i.e(fVarA, "trackParams");
            bVarA.trackUserAction(fVarA);
        }
    }

    public final void d(@NotNull String str, @NotNull String str2, @NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351091335")) {
            iSurgeon.surgeon$dispatch("1351091335", new Object[]{this, "Page_Home", str, str2, null, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA != null && bVarA.isBXEnable()) {
            f fVarA = new f.a().i("Page_Home").b(str).d(str2).h().c((String[]) Arrays.copyOf(strArr, strArr.length)).j(UserTrackActionType.APPEAR).a();
            i.e(fVarA, "trackParams");
            bVarA.trackUserAction(fVarA);
        }
    }

    public final void e(@NotNull String str, @NotNull String str2, @NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097734241")) {
            iSurgeon.surgeon$dispatch("2097734241", new Object[]{this, "Page_Home", str, str2, null, strArr});
            return;
        }
        du.b bVarA = du.c.b.a();
        if (bVarA != null && bVarA.isBXEnable()) {
            f fVarA = new f.a().i("Page_Home").b(str).d(str2).h().c((String[]) Arrays.copyOf(strArr, strArr.length)).j(UserTrackActionType.DISAPPEAR).a();
            i.e(fVarA, "trackParams");
            bVarA.trackUserAction(fVarA);
        }
    }
}
