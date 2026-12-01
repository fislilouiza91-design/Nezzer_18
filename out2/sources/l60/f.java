package l60;

import aa0.z0;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import l60.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a;
        public final boolean b;

        public a(@NotNull b bVar, boolean z) {
            this.a = bVar;
            this.b = z;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1117609953") ? ((Boolean) iSurgeon.surgeon$dispatch("1117609953", new Object[]{this})).booleanValue() : this.b;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1486513168") ? (b) iSurgeon.surgeon$dispatch("-1486513168", new Object[]{this}) : this.a;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final long b;

        @Nullable
        public final String c;

        public b(int i, int i2) {
            long j = (i2 & 2) != 0 ? 0L : 20L;
            String str = (i2 & 8) != 0 ? null : "hide";
            this.a = i;
            this.b = j;
            this.c = str;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "653721033") ? ((Long) iSurgeon.surgeon$dispatch("653721033", new Object[]{this})).longValue() : this.b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1949774585")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1949774585", new Object[]{this})).booleanValue();
            }
            return true;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "909518461") ? (String) iSurgeon.surgeon$dispatch("909518461", new Object[]{this}) : this.c;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "793830015") ? ((Integer) iSurgeon.surgeon$dispatch("793830015", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1401685417")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1401685417", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.a == bVar.a && this.b == bVar.b && i.a(this.c, bVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-708678816")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-708678816", new Object[]{this})).intValue();
            }
            int i = this.a * 31;
            long j = this.b;
            int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + 1) * 31;
            String str = this.c;
            return i2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1614251172")) {
                return (String) iSurgeon.surgeon$dispatch("1614251172", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HideTarget(viewId=");
            sb.append(this.a);
            sb.append(", delayMillis=");
            sb.append(this.b);
            sb.append(", onlyIfVisible=true, tagOnHide=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static void a(View view, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582420926")) {
            iSurgeon.surgeon$dispatch("1582420926", new Object[]{view, bVar});
            return;
        }
        try {
            Result.constructor-impl(a.b(view, bVar));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final a b(View view, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20976960")) {
            return (a) iSurgeon.surgeon$dispatch("20976960", new Object[]{this, view, bVar});
        }
        if (bVar.b() && view.getVisibility() != 0) {
            return new a(bVar, false);
        }
        view.setVisibility(8);
        if (bVar.c() != null) {
            view.setTag(bVar.c());
        }
        return new a(bVar, true);
    }

    public final void c(@NotNull final AppCompatActivity appCompatActivity, @IdRes int i, @NotNull Fragment fragment, @NotNull String str, @NotNull List<b> list, boolean z, boolean z2, @Nullable kv1.a<l> aVar, @Nullable final kv1.a<l> aVar2) {
        a aVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880078405")) {
            iSurgeon.surgeon$dispatch("-1880078405", new Object[]{this, appCompatActivity, Integer.valueOf(i), fragment, str, list, Boolean.valueOf(z), Boolean.valueOf(z2), aVar, aVar2});
            return;
        }
        i.f(fragment, "fragment");
        i.f(list, "hideTargets");
        final FrameLayout frameLayout = (FrameLayout) appCompatActivity.findViewById(i);
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
        List<b> list2 = list;
        final ArrayList arrayList = new ArrayList(s.m(list2));
        for (b bVar : list2) {
            f fVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "830795475")) {
                aVar3 = (a) iSurgeon2.surgeon$dispatch("830795475", new Object[]{fVar, appCompatActivity, bVar});
            } else {
                View viewFindViewById = appCompatActivity.findViewById(bVar.d());
                if (viewFindViewById == null) {
                    aVar3 = new a(bVar, false);
                } else if (bVar.b() && viewFindViewById.getVisibility() != 0) {
                    aVar3 = new a(bVar, false);
                } else if (bVar.a() <= 0) {
                    aVar3 = fVar.b(viewFindViewById, bVar);
                } else {
                    viewFindViewById.postDelayed(new com.aliexpress.component.ahe.view.widgets.f(viewFindViewById, bVar, 1), bVar.a());
                    aVar3 = new a(bVar, true);
                }
            }
            arrayList.add(aVar3);
        }
        if (aVar != null) {
            aVar.invoke();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1068223920")) {
            iSurgeon3.surgeon$dispatch("1068223920", new Object[]{this, appCompatActivity, fragment, frameLayout, arrayList, aVar2});
        } else {
            fragment.getLifecycle().a(new v(arrayList, frameLayout, aVar2, appCompatActivity) { // from class: com.aliexpress.android.moduleaidetail.ui.picview.PicViewOverlayController$registerRestoreObserver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ ArrayList a;
                public final /* synthetic */ FrameLayout b;
                public final /* synthetic */ Lambda c;
                public final /* synthetic */ AppCompatActivity d;

                {
                    this.c = (Lambda) aVar2;
                    this.d = appCompatActivity;
                }

                public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
                    l lVar;
                    View viewFindViewById2;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1527377194")) {
                        iSurgeon4.surgeon$dispatch("1527377194", new Object[]{this, xVar, event});
                        return;
                    }
                    if (event != Lifecycle.Event.ON_DESTROY) {
                        return;
                    }
                    ArrayList<f.a> arrayList2 = this.a;
                    FrameLayout frameLayout2 = this.b;
                    AppCompatActivity appCompatActivity2 = this.d;
                    try {
                        for (f.a aVar4 : arrayList2) {
                            if (aVar4.a() && (viewFindViewById2 = appCompatActivity2.findViewById(aVar4.b().d())) != null) {
                                viewFindViewById2.setVisibility(0);
                                if (aVar4.b().c() != null) {
                                    viewFindViewById2.setTag(InitSecurityBridge.BLANK_STRING);
                                }
                            }
                        }
                        frameLayout2.setVisibility(8);
                        Lambda lambda = this.c;
                        if (lambda != null) {
                            lambda.invoke();
                            lVar = l.a;
                        } else {
                            lVar = null;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                    xVar.getLifecycle().c(this);
                }
            });
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
        bVar2.j(i, fragment, str);
        if (z) {
            bVar2.o(true);
        } else {
            bVar2.o(false);
        }
        if (z2) {
            appCompatActivity.overridePendingTransition(0, 0);
        }
    }
}
