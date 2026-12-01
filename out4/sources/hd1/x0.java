package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final n0 a;

    @NonNull
    public final n0 b;

    @NonNull
    public final n0 c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final LinearLayout e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final View g;

    @NonNull
    public final View h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    public x0(@NonNull n0 n0Var, @NonNull n0 n0Var2, @NonNull n0 n0Var3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull View view, @NonNull View view2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = n0Var;
        this.b = n0Var2;
        this.c = n0Var3;
        this.d = linearLayout;
        this.e = linearLayout2;
        this.f = linearLayout3;
        this.g = view;
        this.h = view2;
        this.i = textView;
        this.j = textView2;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188671975")) {
            return (x0) iSurgeon.surgeon$dispatch("-1188671975", new Object[]{view});
        }
        int i = 2131362333;
        View viewFindViewById = view.findViewById(2131362333);
        if (viewFindViewById != null) {
            n0 n0VarA = n0.a(viewFindViewById);
            i = 2131362334;
            View viewFindViewById2 = view.findViewById(2131362334);
            if (viewFindViewById2 != null) {
                n0 n0VarA2 = n0.a(viewFindViewById2);
                i = 2131362335;
                View viewFindViewById3 = view.findViewById(2131362335);
                if (viewFindViewById3 != null) {
                    n0 n0VarA3 = n0.a(viewFindViewById3);
                    i = 2131362337;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(2131362337);
                    if (linearLayout != null) {
                        i = 2131362338;
                        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(2131362338);
                        if (linearLayout2 != null) {
                            i = 2131362339;
                            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(2131362339);
                            if (linearLayout3 != null) {
                                i = 2131366486;
                                View viewFindViewById4 = view.findViewById(2131366486);
                                if (viewFindViewById4 != null) {
                                    i = 2131366487;
                                    View viewFindViewById5 = view.findViewById(2131366487);
                                    if (viewFindViewById5 != null) {
                                        i = 2131367089;
                                        TextView textView = (TextView) view.findViewById(2131367089);
                                        if (textView != null) {
                                            i = 2131368128;
                                            TextView textView2 = (TextView) view.findViewById(2131368128);
                                            if (textView2 != null) {
                                                return new x0(n0VarA, n0VarA2, n0VarA3, linearLayout, linearLayout2, linearLayout3, viewFindViewById4, viewFindViewById5, textView, textView2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
