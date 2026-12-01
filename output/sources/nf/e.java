package nf;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnf/e;", "Lnf/a;", "<init>", "()V", "res-common_release"}, k = 1, mv = {1, 4, 2})
public abstract class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f62883a;

    @Override // nf.a
    public float F2() {
        return 0.7f;
    }

    @Override // nf.a
    @NotNull
    public final View G2() {
        return new View(getContext());
    }

    @NotNull
    public abstract String H2();

    @NotNull
    public abstract View I2();

    @Override // nf.a, com.google.android.material.bottomsheet.i, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.n
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return super.onCreateDialog(bundle);
        }
        h hVar = new h(context, 2131952122);
        hVar.setContentView(2131559916);
        ViewGroup viewGroup = (ViewGroup) hVar.getDelegate().findViewById(2131366100);
        ViewGroup viewGroup2 = (ViewGroup) hVar.getDelegate().findViewById(2131363023);
        View viewI2 = I2();
        if (viewGroup2 != null) {
            float fF2 = F2();
            Resources system = Resources.getSystem();
            i.e(system, "Resources.getSystem()");
            viewGroup2.addView(viewI2, new ViewGroup.LayoutParams(-1, (int) (fF2 * system.getDisplayMetrics().heightPixels)));
        }
        if (viewGroup != null) {
            this.f62883a = (TextView) viewGroup.findViewById(2131368062);
            viewGroup.findViewById(2131362486).setOnClickListener(new d(this));
            TextView textView = this.f62883a;
            if (textView != null) {
                textView.setText(H2());
            }
        }
        BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(hVar.findViewById(2131363070));
        i.e(bottomSheetBehaviorD, "BottomSheetBehavior.from(bottomSheet)");
        bottomSheetBehaviorD.H(3);
        return hVar;
    }

    @Override // nf.a, androidx.fragment.app.n, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // nf.a
    public void _$_clearFindViewByIdCache() {
    }
}
