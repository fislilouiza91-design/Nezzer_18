package com.alibaba.aliexpresshd.home.manager.lottie;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Menu;
import android.view.MenuItem;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.k;
import com.airbnb.lottie.p;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f8252b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public b f8253a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-203190581")) {
                iSurgeon.surgeon$dispatch("-203190581", new Object[]{this, fVar});
                return;
            }
            com.airbnb.lottie.e.b(com.aidc.immortal.a.f6247a, fVar.d());
            com.airbnb.lottie.e.b(com.aidc.immortal.a.f6247a, fVar.b());
            com.airbnb.lottie.e.b(com.aidc.immortal.a.f6247a, fVar.a());
            com.airbnb.lottie.e.b(com.aidc.immortal.a.f6247a, fVar.e());
            if (fVar.c() == null) {
                return;
            }
            com.airbnb.lottie.e.b(com.aidc.immortal.a.f6247a, fVar.c());
        }
    }

    public static abstract class b {
        @NotNull
        public abstract String a();

        @NotNull
        public abstract String b();

        @NotNull
        public abstract String c();

        @NotNull
        public abstract String d();

        @NotNull
        public abstract String e();
    }

    public static void a(LottieDrawable lottieDrawable, BottomNavigationView bottomNavigationView, int i10, com.airbnb.lottie.d dVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313343814")) {
            iSurgeon.surgeon$dispatch("1313343814", new Object[]{lottieDrawable, bottomNavigationView, Integer.valueOf(i10), dVar});
            return;
        }
        lottieDrawable.l(dVar);
        try {
            Menu menu = bottomNavigationView.getMenu();
            MenuItem menuItemFindItem = menu == null ? null : menu.findItem(i10);
            if (menuItemFindItem != null) {
                menuItemFindItem.setIcon(lottieDrawable);
            }
            if (i10 == 2131365186) {
                lottieDrawable.setProgress(1.0f);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            q40.b bVar = q40.b.a;
            bVar.a(bVar.g(), "loadLottieDrawable", "setIcon");
        }
    }

    public static void b(LottieDrawable lottieDrawable, RemoteImageView remoteImageView, com.airbnb.lottie.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966515929")) {
            iSurgeon.surgeon$dispatch("-966515929", new Object[]{lottieDrawable, remoteImageView, dVar});
            return;
        }
        lottieDrawable.l(dVar);
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setImageDrawable(lottieDrawable);
    }

    @NotNull
    public final ArrayList<com.alibaba.aliexpresshd.home.manager.lottie.a> c(@NotNull BottomNavigationView bottomNavigationView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027317516")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("2027317516", new Object[]{this, bottomNavigationView});
        }
        ArrayList<com.alibaba.aliexpresshd.home.manager.lottie.a> arrayList = new ArrayList<>();
        SharedPreferences sharedPreferences = com.aidc.immortal.a.f6247a.getSharedPreferences("home_bottom_bar", 0);
        String str = CodeInputView.EMPTY_TEXT;
        String string = sharedPreferences.getString("homeIconItems", CodeInputView.EMPTY_TEXT);
        if (string != null) {
            str = string;
        }
        boolean zU = w.u(str, "home", false);
        b bVar = this.f8253a;
        if (!zU) {
            arrayList.add(new com.alibaba.aliexpresshd.home.manager.lottie.a(2131889817, 2131365186, d(2131365186, bVar.d(), bottomNavigationView)));
        }
        if (!w.u(str, "category", false)) {
            arrayList.add(new com.alibaba.aliexpresshd.home.manager.lottie.a(2131889815, 2131365182, d(2131365182, bVar.b(), bottomNavigationView)));
        }
        arrayList.add(new com.alibaba.aliexpresshd.home.manager.lottie.a(2131890816, 2131365183, d(2131365183, bVar.c(), bottomNavigationView)));
        if (!w.u(str, "cart", false)) {
            arrayList.add(new com.alibaba.aliexpresshd.home.manager.lottie.a(2131889814, 2131365181, d(2131365181, bVar.a(), bottomNavigationView)));
        }
        if (!w.u(str, "myae", false)) {
            arrayList.add(new com.alibaba.aliexpresshd.home.manager.lottie.a(2131889819, 2131365188, d(2131365188, bVar.e(), bottomNavigationView)));
        }
        return arrayList;
    }

    @NotNull
    public final LottieDrawable d(final int i10, @NotNull String str, @NotNull final BottomNavigationView bottomNavigationView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940026160")) {
            return (LottieDrawable) iSurgeon.surgeon$dispatch("-940026160", new Object[]{this, Integer.valueOf(i10), str, bottomNavigationView});
        }
        i.f(str, "animation");
        if (str.length() == 0) {
            return new LottieDrawable();
        }
        final LottieDrawable lottieDrawable = new LottieDrawable();
        p<com.airbnb.lottie.d> pVarB = com.airbnb.lottie.e.b(bottomNavigationView.getContext().getApplicationContext(), str);
        lottieDrawable.setCallback(bottomNavigationView);
        pVarB.c(new k() { // from class: com.alibaba.aliexpresshd.home.manager.lottie.c
            @Override // com.airbnb.lottie.k
            public final void onResult(Object obj) {
                d.a(lottieDrawable, bottomNavigationView, i10, (com.airbnb.lottie.d) obj);
            }
        });
        return lottieDrawable;
    }

    @NotNull
    public final LottieDrawable e(@Nullable final RemoteImageView remoteImageView, @NotNull String str) {
        p<com.airbnb.lottie.d> pVarE;
        Context context;
        Context context2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842143665")) {
            return (LottieDrawable) iSurgeon.surgeon$dispatch("1842143665", new Object[]{this, str, remoteImageView});
        }
        i.f(str, "url");
        if (str.length() == 0) {
            return new LottieDrawable();
        }
        final LottieDrawable lottieDrawable = new LottieDrawable();
        Context applicationContext = null;
        if (t.t(str, "assets://", false)) {
            String strI = w.I(str, "assets://");
            if (remoteImageView != null && (context2 = remoteImageView.getContext()) != null) {
                applicationContext = context2.getApplicationContext();
            }
            pVarE = com.airbnb.lottie.e.b(applicationContext, strI);
            i.e(pVarE, "fromAsset(\n             …setsUrl\n                )");
        } else {
            if (!t.t(str, "http://", false) && !t.t(str, "https://", false)) {
                return new LottieDrawable();
            }
            if (remoteImageView != null && (context = remoteImageView.getContext()) != null) {
                applicationContext = context.getApplicationContext();
            }
            pVarE = com.airbnb.lottie.e.e(applicationContext, str);
            i.e(pVarE, "fromUrl(\n               …xt, url\n                )");
        }
        lottieDrawable.setCallback(remoteImageView);
        pVarE.c(new k() { // from class: com.alibaba.aliexpresshd.home.manager.lottie.b
            @Override // com.airbnb.lottie.k
            public final void onResult(Object obj) {
                d.b(lottieDrawable, remoteImageView, (com.airbnb.lottie.d) obj);
            }
        });
        return lottieDrawable;
    }
}
