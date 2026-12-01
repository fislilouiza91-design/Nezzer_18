package tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.global.verifysdk.widget.CommonError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f16199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CommonError f16200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f16201c;

    public a(@NonNull ConstraintLayout constraintLayout, @NonNull CommonError commonError, @NonNull View view) {
        this.f16199a = constraintLayout;
        this.f16200b = commonError;
        this.f16201c = view;
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832137275")) {
            return (a) iSurgeon.surgeon$dispatch("-1832137275", new Object[]{layoutInflater});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1869424382")) {
            return (a) iSurgeon2.surgeon$dispatch("-1869424382", new Object[]{layoutInflater, null, Boolean.FALSE});
        }
        View viewInflate = layoutInflater.inflate(2131558531, (ViewGroup) null, false);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-506511845")) {
            return (a) iSurgeon3.surgeon$dispatch("-506511845", new Object[]{viewInflate});
        }
        int i10 = 2131363631;
        if (((FrameLayout) viewInflate.findViewById(2131363631)) != null) {
            i10 = 2131364668;
            CommonError commonError = (CommonError) viewInflate.findViewById(2131364668);
            if (commonError != null) {
                i10 = 2131364972;
                if (((FrameLayout) viewInflate.findViewById(2131364972)) != null) {
                    i10 = 2131368485;
                    View viewFindViewById = viewInflate.findViewById(2131368485);
                    if (viewFindViewById != null) {
                        return new a((ConstraintLayout) viewInflate, commonError, viewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557461430") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("1557461430", new Object[]{this}) : this.f16199a;
    }
}
