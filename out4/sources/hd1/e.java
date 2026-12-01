package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CommonError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final ConstraintLayout b;

    @NonNull
    public final CommonError c;

    @NonNull
    public final View d;

    @NonNull
    public final View e;

    public e(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull CommonError commonError, @NonNull View view, @NonNull View view2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = commonError;
        this.d = view;
        this.e = view2;
    }

    @NonNull
    public static e b(@NonNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876934197")) {
            return (e) iSurgeon.surgeon$dispatch("-1876934197", new Object[]{layoutInflater});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-268950944")) {
            return (e) iSurgeon2.surgeon$dispatch("-268950944", new Object[]{layoutInflater, null, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560031, (ViewGroup) null, false);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-759084615")) {
            return (e) iSurgeon3.surgeon$dispatch("-759084615", new Object[]{constraintLayoutInflate});
        }
        int i = 2131363631;
        if (((FrameLayout) constraintLayoutInflate.findViewById(2131363631)) != null) {
            i = 2131363641;
            ConstraintLayout constraintLayoutFindViewById = constraintLayoutInflate.findViewById(2131363641);
            if (constraintLayoutFindViewById != null) {
                i = 2131364668;
                CommonError commonError = (CommonError) constraintLayoutInflate.findViewById(2131364668);
                if (commonError != null) {
                    i = 2131364769;
                    View viewFindViewById = constraintLayoutInflate.findViewById(2131364769);
                    if (viewFindViewById != null) {
                        i = 2131368485;
                        View viewFindViewById2 = constraintLayoutInflate.findViewById(2131368485);
                        if (viewFindViewById2 != null) {
                            return new e(constraintLayoutInflate, constraintLayoutFindViewById, commonError, viewFindViewById, viewFindViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443335294") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("-1443335294", new Object[]{this}) : this.a;
    }
}
