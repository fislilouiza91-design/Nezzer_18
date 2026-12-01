package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CountrySelectView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final CountrySelectView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final View f;

    public n(@NonNull ConstraintLayout constraintLayout, @NonNull CountrySelectView countrySelectView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view) {
        this.a = constraintLayout;
        this.b = countrySelectView;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = view;
    }

    @NonNull
    public static n b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760988704")) {
            return (n) iSurgeon.surgeon$dispatch("-1760988704", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560045, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-17278599")) {
            return (n) iSurgeon2.surgeon$dispatch("-17278599", new Object[]{constraintLayoutInflate});
        }
        int i = 2131362985;
        CountrySelectView countrySelectView = (CountrySelectView) constraintLayoutInflate.findViewById(2131362985);
        if (countrySelectView != null) {
            i = 2131366753;
            if (((TextView) constraintLayoutInflate.findViewById(2131366753)) != null) {
                i = 2131366754;
                if (((TextView) constraintLayoutInflate.findViewById(2131366754)) != null) {
                    i = 2131366993;
                    TextView textView = (TextView) constraintLayoutInflate.findViewById(2131366993);
                    if (textView != null) {
                        i = 2131367573;
                        TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131367573);
                        if (textView2 != null) {
                            i = 2131368018;
                            TextView textView3 = (TextView) constraintLayoutInflate.findViewById(2131368018);
                            if (textView3 != null) {
                                i = 2131368289;
                                View viewFindViewById = constraintLayoutInflate.findViewById(2131368289);
                                if (viewFindViewById != null) {
                                    return new n(constraintLayoutInflate, countrySelectView, textView, textView2, textView3, viewFindViewById);
                                }
                            }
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
        return InstrumentAPI.support(iSurgeon, "1958998582") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("1958998582", new Object[]{this}) : this.a;
    }
}
