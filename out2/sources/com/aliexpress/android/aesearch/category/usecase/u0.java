package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$5;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface u0 {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull b bVar, @NotNull String str, @NotNull String str2, @NotNull Map map, @NotNull Map map2, @NotNull CategorySubPageViewModel$refresh$5 categorySubPageViewModel$refresh$5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "938651535")) {
                iSurgeon.surgeon$dispatch("938651535", new Object[]{bVar, str, str2, map, map2, categorySubPageViewModel$refresh$5});
                return;
            }
            kotlin.jvm.internal.i.f(str, "pageKey");
            kotlin.jvm.internal.i.f(str2, "selectedTab");
            kotlin.jvm.internal.i.f(map, "filterParams");
            bVar.b(str, str2, categorySubPageViewModel$refresh$5);
        }
    }

    public static final class b implements u0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final b a = new b();

        @Override // com.aliexpress.android.aesearch.category.usecase.u0
        public final void a(@NotNull String str, @NotNull String str2, @NotNull Map map, @NotNull Map map2, @NotNull CategorySubPageViewModel$refresh$5 categorySubPageViewModel$refresh$5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700178572")) {
                iSurgeon.surgeon$dispatch("1700178572", new Object[]{this, str, str2, map, map2, categorySubPageViewModel$refresh$5});
            } else {
                a.a(this, str, str2, map, map2, categorySubPageViewModel$refresh$5);
            }
        }

        @Override // com.aliexpress.android.aesearch.category.usecase.u0
        public final void b(@NotNull String str, @NotNull String str2, @NotNull kv1.l<? super hx.b, kotlin.l> lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1968785367")) {
                iSurgeon.surgeon$dispatch("1968785367", new Object[]{this, str, str2, lVar});
            } else {
                kotlin.jvm.internal.i.f(str, "pageKey");
                kotlin.jvm.internal.i.f(str2, "selectedTab");
            }
        }

        @Override // com.aliexpress.android.aesearch.category.usecase.u0
        @Nullable
        public final hx.b c(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-989446695")) {
                return (hx.b) iSurgeon.surgeon$dispatch("-989446695", new Object[]{this, str, str2});
            }
            kotlin.jvm.internal.i.f(str, "pageKey");
            return null;
        }
    }

    void a(@NotNull String str, @NotNull String str2, @NotNull Map map, @NotNull Map map2, @NotNull CategorySubPageViewModel$refresh$5 categorySubPageViewModel$refresh$5);

    void b(@NotNull String str, @NotNull String str2, @NotNull kv1.l<? super hx.b, kotlin.l> lVar);

    @Nullable
    hx.b c(@NotNull String str, @NotNull String str2);
}
