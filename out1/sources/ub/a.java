package ub;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f16474a = new a();

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    public static final class C0209a extends androidx.core.view.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(@Nullable View view, @NotNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1127843518")) {
                iSurgeon.surgeon$dispatch("1127843518", new Object[]{this, view, wVar});
                return;
            }
            i.f(wVar, "info");
            try {
                super.onInitializeAccessibilityNodeInfo(view, wVar);
                wVar.j("android.widget.Button");
            } catch (Exception unused) {
            }
        }
    }

    public final void a(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550270356")) {
            iSurgeon.surgeon$dispatch("-1550270356", new Object[]{this, view});
        } else if (view != null) {
            ViewCompat.p(view, new C0209a());
        }
    }

    public final void b(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690202050")) {
            iSurgeon.surgeon$dispatch("-1690202050", new Object[]{this, view});
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.setImportantForAccessibility(1);
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                viewGroup.getChildAt(i10).setImportantForAccessibility(4);
            }
        }
    }
}
