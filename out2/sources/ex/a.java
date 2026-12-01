package ex;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$1;
import com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$3;
import com.aliexpress.android.aesearch.category.page.m;
import com.aliexpress.android.aesearch.category.usecase.n0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.category.page.m, com.aliexpress.android.aesearch.category.page.a
    public final void a(@NotNull String str, @NotNull CategoryPageViewModel$startRequest$3 categoryPageViewModel$startRequest$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091352127")) {
            iSurgeon.surgeon$dispatch("-2091352127", new Object[]{this, str, categoryPageViewModel$startRequest$3});
        } else {
            i.f(str, "selectedTab");
            categoryPageViewModel$startRequest$3.invoke((Object) null);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.page.m, com.aliexpress.android.aesearch.category.page.a
    public final void c(@NotNull String str, @NotNull String str2, @NotNull CategoryPageViewModel$startRequest$1 categoryPageViewModel$startRequest$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000737118")) {
            iSurgeon.surgeon$dispatch("2000737118", new Object[]{this, str, str2, categoryPageViewModel$startRequest$1});
            return;
        }
        i.f(str, "pageKey");
        i.f(str2, "selectedTab");
        categoryPageViewModel$startRequest$1.invoke((Object) null);
    }

    @Override // com.aliexpress.android.aesearch.category.page.m
    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "267950243") ? (String) iSurgeon.surgeon$dispatch("267950243", new Object[]{this}) : "newViewMore";
    }

    @Override // com.aliexpress.android.aesearch.category.page.m
    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377372108")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1377372108", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.aesearch.category.page.m
    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4678260")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("4678260", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.aesearch.category.page.m
    @Nullable
    public final n0 o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076597133")) {
            return (n0) iSurgeon.surgeon$dispatch("2076597133", new Object[]{this, str});
        }
        i.f(str, "pageKey");
        return null;
    }
}
