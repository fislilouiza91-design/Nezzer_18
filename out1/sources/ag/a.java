package ag;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import cb0.b;
import com.alibaba.aliexpresshd.edm.ui.EdmDialogFragment;
import com.alibaba.aliexpresshd.push.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eg.d;
import eu0.i;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<FragmentManager> f111b;

    /* JADX INFO: renamed from: ag.a$a, reason: collision with other inner class name */
    public static class C0001a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f112a = new a();
    }

    public a() {
        d dVar = new d(this);
        dVar.f13203a = this;
        this.f110a = dVar;
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1812998124") ? (a) iSurgeon.surgeon$dispatch("1812998124", new Object[0]) : C0001a.f112a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106004988")) {
            iSurgeon.surgeon$dispatch("1106004988", new Object[]{this});
        } else {
            this.f110a.a();
        }
    }

    public final void c(FragmentManager fragmentManager, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-292785496")) {
            iSurgeon.surgeon$dispatch("-292785496", new Object[]{this, fragmentManager, str});
        } else {
            this.f111b = new WeakReference<>(fragmentManager);
            this.f110a.b(str);
        }
    }

    public final void d(FragmentManager fragmentManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798626992")) {
            iSurgeon.surgeon$dispatch("-798626992", new Object[]{this, fragmentManager});
        } else {
            this.f111b = new WeakReference<>(fragmentManager);
            this.f110a.c();
        }
    }

    public final void e(Activity activity, FragmentManager fragmentManager, int i10, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233675403")) {
            iSurgeon.surgeon$dispatch("233675403", new Object[]{this, activity, fragmentManager, Integer.valueOf(i10), mVar});
            return;
        }
        if (fragmentManager == null) {
            return;
        }
        EdmDialogFragment edmDialogFragment = new EdmDialogFragment();
        edmDialogFragment.L2(i10);
        if (i10 == 5) {
            edmDialogFragment.K2(ib0.a.c().n("geOpenPopTitleNoEmail", activity.getResources().getString(2131887811)));
            edmDialogFragment.I2(ib0.a.c().n("geOpenPopContentNoEmail", activity.getResources().getString(2131887809)));
            edmDialogFragment.H2(ib0.a.c().n("geOpenPopBtnNoEmail", activity.getResources().getString(2131887807)));
        } else if (i10 == 4) {
            edmDialogFragment.K2(ib0.a.c().n("geOpenPopTitle", activity.getResources().getString(2131887810)));
            edmDialogFragment.I2(ib0.a.c().n("geOpenPopContent", activity.getResources().getString(2131887808)));
            edmDialogFragment.H2(ib0.a.c().n("geOpenPopBtn", activity.getResources().getString(2131887807)));
        }
        edmDialogFragment.M2(mVar);
        try {
            edmDialogFragment.show(fragmentManager, "edmDailogFragment");
        } catch (Exception e10) {
            i.a("EdmManager_showEdmDialog", e10);
            e10.printStackTrace();
        }
    }

    public final void f(String str, int i10, String str2, String str3, String str4, String str5) {
        FragmentManager fragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635831368")) {
            iSurgeon.surgeon$dispatch("1635831368", new Object[]{this, Integer.valueOf(i10), str, str2, str3, str4, str5});
            return;
        }
        WeakReference<FragmentManager> weakReference = this.f111b;
        if (weakReference == null || (fragmentManager = weakReference.get()) == null) {
            return;
        }
        EdmDialogFragment edmDialogFragment = new EdmDialogFragment();
        edmDialogFragment.L2(i10);
        edmDialogFragment.K2(str2);
        edmDialogFragment.I2(str3);
        edmDialogFragment.H2(str4);
        edmDialogFragment.J2(str5);
        edmDialogFragment.N2(str);
        try {
            edmDialogFragment.show(fragmentManager, "edmDailogFragment");
        } catch (Exception e10) {
            i.a("EdmManager_showEdmDialog", e10);
            e10.printStackTrace();
        }
    }

    public final void registerPresenter(cb0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559942361")) {
            iSurgeon.surgeon$dispatch("1559942361", new Object[]{this, aVar});
        }
    }
}
