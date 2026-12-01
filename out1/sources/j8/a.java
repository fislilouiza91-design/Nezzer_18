package j8;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.p002lifecycle.z0;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Nav.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0144a f14219a = new C0144a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f14220b;

    /* JADX INFO: renamed from: j8.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nSearchActivateNaviProccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchActivateNaviProccessor.kt\ncom/alibaba/aliexpress/android/search/activate/viewmodel/SearchActivateNaviProcess$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1855#2,2:67\n1855#2,2:69\n1855#2,2:71\n1855#2,2:73\n*S KotlinDebug\n*F\n+ 1 SearchActivateNaviProccessor.kt\ncom/alibaba/aliexpress/android/search/activate/viewmodel/SearchActivateNaviProcess$Companion\n*L\n33#1:67,2\n38#1:69,2\n49#1:71,2\n54#1:73,2\n*E\n"})
    public static final class C0144a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v2, types: [androidx.lifecycle.f1, com.alibaba.aliexpress.android.search.nav.SearchActivity] */
        public final void a(@Nullable Context context, @Nullable Intent intent) {
            ?? r6;
            Object obj;
            SearchActivity searchActivity;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2077035010")) {
                iSurgeon.surgeon$dispatch("2077035010", new Object[]{this, context, intent});
                return;
            }
            if (context instanceof SearchActivity) {
                searchActivity = (SearchActivity) context;
            } else {
                r6 = 0;
            }
            if (r6 == 0) {
                r6 = searchActivity;
                return;
            }
            try {
                r6 = searchActivity;
                b bVar = (b) new z0(r6).a(b.class);
                if (bVar.U0()) {
                    Map<String, String> mapP0 = bVar.P0();
                    for (String str : mapP0.keySet()) {
                        if (intent != null) {
                            intent.putExtra(str, mapP0.get(str));
                        }
                    }
                } else if (bVar.V0(r6)) {
                    Map<String, String> mapS0 = bVar.S0();
                    for (String str2 : mapS0.keySet()) {
                        if (intent != null) {
                            intent.putExtra(str2, mapS0.get(str2));
                        }
                    }
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v2, types: [androidx.lifecycle.f1, com.alibaba.aliexpress.android.search.nav.SearchActivity] */
        public final void b(@Nullable Context context, @Nullable Bundle bundle) {
            ?? r6;
            Object obj;
            SearchActivity searchActivity;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1212101777")) {
                iSurgeon.surgeon$dispatch("-1212101777", new Object[]{this, context, bundle});
                return;
            }
            if (context instanceof SearchActivity) {
                searchActivity = (SearchActivity) context;
            } else {
                r6 = 0;
            }
            if (r6 == 0) {
                r6 = searchActivity;
                return;
            }
            try {
                r6 = searchActivity;
                b bVar = (b) new z0(r6).a(b.class);
                if (bVar.U0()) {
                    Map<String, String> mapP0 = bVar.P0();
                    for (String str : mapP0.keySet()) {
                        bundle.putString(str, mapP0.get(str));
                    }
                } else if (bVar.V0(r6)) {
                    Map<String, String> mapS0 = bVar.S0();
                    for (String str2 : mapS0.keySet()) {
                        bundle.putString(str2, mapS0.get(str2));
                    }
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1502742503")) {
                iSurgeon.surgeon$dispatch("-1502742503", new Object[]{this});
            } else {
                if (a.f14220b) {
                    return;
                }
                a.f14220b = true;
                Nav.n(new a());
            }
        }
    }

    public final boolean a(@Nullable Context context, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103730735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1103730735", new Object[]{this, context, intent})).booleanValue();
        }
        f14219a.a(context, intent);
        return true;
    }
}
