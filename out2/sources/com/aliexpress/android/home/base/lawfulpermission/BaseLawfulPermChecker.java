package com.aliexpress.android.home.base.lawfulpermission;

import android.app.Dialog;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.lawfulpermission.kr.LawfulPermCheckerKR;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.framework.base.AEBasicFragment;
import d61.e;
import d61.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/BaseLawfulPermChecker;", "Landroidx/lifecycle/i;", "a", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseLawfulPermChecker implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public final AEBasicFragment a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    @Nullable
    public AEBasicDialogFragment f;

    @NotNull
    public final c g = new c();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final BaseLawfulPermChecker a(@NotNull AEBasicFragment aEBasicFragment, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1120751520")) {
                return (BaseLawfulPermChecker) iSurgeon.surgeon$dispatch("-1120751520", new Object[]{this, str, aEBasicFragment});
            }
            if (kotlin.jvm.internal.i.a(str, "KR")) {
                return new LawfulPermCheckerKR(aEBasicFragment);
            }
            return null;
        }
    }

    public static final class b implements d61.b<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public static void c(BaseLawfulPermChecker baseLawfulPermChecker) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "764602296")) {
                iSurgeon.surgeon$dispatch("764602296", new Object[]{baseLawfulPermChecker});
                return;
            }
            kotlin.jvm.internal.i.f(baseLawfulPermChecker, "this$0");
            baseLawfulPermChecker.d = true;
            baseLawfulPermChecker.b();
        }

        public final void a(@Nullable d61.a<Boolean> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "262585247")) {
                iSurgeon.surgeon$dispatch("262585247", new Object[]{this, aVar});
            }
        }

        public final void b(@Nullable d61.a<Boolean> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1152650250")) {
                iSurgeon.surgeon$dispatch("-1152650250", new Object[]{this, aVar});
            } else if (kotlin.jvm.internal.i.a(aVar.get(), Boolean.TRUE)) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.global.wallet.ae.a(BaseLawfulPermChecker.this, 3));
            }
        }
    }

    public static final class c implements com.alibaba.aliexpress.masonry.track.visibility.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onInVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "274506651")) {
                iSurgeon.surgeon$dispatch("274506651", new Object[]{this, aVar});
            } else {
                BaseLawfulPermChecker.this.b = false;
            }
        }

        public final void onVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1463118678")) {
                iSurgeon.surgeon$dispatch("1463118678", new Object[]{this, aVar});
                return;
            }
            BaseLawfulPermChecker baseLawfulPermChecker = BaseLawfulPermChecker.this;
            baseLawfulPermChecker.b = true;
            baseLawfulPermChecker.b();
        }

        public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1413813293")) {
                iSurgeon.surgeon$dispatch("-1413813293", new Object[]{this, aVar, visibleState});
            } else {
                kotlin.jvm.internal.i.f(visibleState, "p1");
            }
        }
    }

    public BaseLawfulPermChecker(@NotNull AEBasicFragment aEBasicFragment) {
        this.a = aEBasicFragment;
    }

    public static Boolean a(BaseLawfulPermChecker baseLawfulPermChecker, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586487020")) {
            return (Boolean) iSurgeon.surgeon$dispatch("586487020", new Object[]{baseLawfulPermChecker, eVar});
        }
        kotlin.jvm.internal.i.f(baseLawfulPermChecker, "this$0");
        return Boolean.valueOf(baseLawfulPermChecker.e());
    }

    public final void b() {
        AEBasicDialogFragment aEBasicDialogFragmentC;
        AEBasicDialogFragment aEBasicDialogFragment;
        Dialog dialog;
        AEBasicDialogFragment aEBasicDialogFragment2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563262838")) {
            iSurgeon.surgeon$dispatch("-563262838", new Object[]{this});
            return;
        }
        if ((this.d & this.b & this.c) && (!this.e)) {
            this.e = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "724293409")) {
                iSurgeon2.surgeon$dispatch("724293409", new Object[]{this});
                return;
            }
            AEBasicDialogFragment aEBasicDialogFragment3 = this.f;
            if (aEBasicDialogFragment3 == null || aEBasicDialogFragment3.getDialog() == null || (aEBasicDialogFragment = this.f) == null || (dialog = aEBasicDialogFragment.getDialog()) == null || !dialog.isShowing() || (aEBasicDialogFragment2 = this.f) == null || aEBasicDialogFragment2.isRemoving()) {
                this.f = d();
                AEBasicFragment aEBasicFragment = this.a;
                if (aEBasicFragment.getFragmentManager() == null) {
                    return;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if ((InstrumentAPI.support(iSurgeon3, "-1971668482") ? (AEBasicFragment) iSurgeon3.surgeon$dispatch("-1971668482", new Object[]{this}) : aEBasicFragment).isAdded()) {
                    AEBasicDialogFragment aEBasicDialogFragmentC2 = c();
                    if (aEBasicDialogFragmentC2 != null) {
                        aEBasicDialogFragmentC2.setCancelable(false);
                    }
                    AEBasicDialogFragment aEBasicDialogFragmentC3 = c();
                    if (aEBasicDialogFragmentC3 != null) {
                        aEBasicDialogFragmentC3.setStyle(1, 2131952583);
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1971668482")) {
                        aEBasicFragment = (AEBasicFragment) iSurgeon4.surgeon$dispatch("-1971668482", new Object[]{this});
                    }
                    FragmentManager fragmentManager = aEBasicFragment.getFragmentManager();
                    if (fragmentManager == null || (aEBasicDialogFragmentC = c()) == null) {
                        return;
                    }
                    aEBasicDialogFragmentC.show(fragmentManager, "PermissionListDialog");
                }
            }
        }
    }

    @Nullable
    public final AEBasicDialogFragment c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219853606") ? (AEBasicDialogFragment) iSurgeon.surgeon$dispatch("1219853606", new Object[]{this}) : this.f;
    }

    @NotNull
    public abstract AEBasicDialogFragment d();

    public abstract boolean e();

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898566069")) {
            iSurgeon.surgeon$dispatch("898566069", new Object[]{this, xVar});
            return;
        }
        AEBasicFragment aEBasicFragment = this.a;
        this.b = aEBasicFragment.isVisible();
        aEBasicFragment.getVisibilityLifecycle().b(this.g);
        e.b().e(new com.aliexpress.anc.core.container.a(this), new b());
    }

    public final void onDestroy(@NotNull x xVar) {
        AEBasicDialogFragment aEBasicDialogFragment;
        Dialog dialog;
        AEBasicDialogFragment aEBasicDialogFragment2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436774737")) {
            iSurgeon.surgeon$dispatch("436774737", new Object[]{this, xVar});
            return;
        }
        this.a.getVisibilityLifecycle().c(this.g);
        AEBasicDialogFragment aEBasicDialogFragment3 = this.f;
        if ((aEBasicDialogFragment3 == null ? null : aEBasicDialogFragment3.getDialog()) != null && (aEBasicDialogFragment = this.f) != null && (dialog = aEBasicDialogFragment.getDialog()) != null && dialog.isShowing() && (aEBasicDialogFragment2 = this.f) != null) {
            aEBasicDialogFragment2.dismissAllowingStateLoss();
        }
        this.f = null;
    }

    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757795315")) {
            iSurgeon.surgeon$dispatch("-1757795315", new Object[]{this, xVar});
        } else {
            this.c = false;
        }
    }

    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11451866")) {
            iSurgeon.surgeon$dispatch("-11451866", new Object[]{this, xVar});
        } else {
            this.c = true;
            b();
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190041977")) {
            iSurgeon.surgeon$dispatch("1190041977", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566562693")) {
            iSurgeon.surgeon$dispatch("-1566562693", new Object[]{this, xVar});
        }
    }
}
