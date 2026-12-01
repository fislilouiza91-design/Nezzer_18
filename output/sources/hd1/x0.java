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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final n0 f54880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final n0 f54881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final n0 f54882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f54883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f54884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f54885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f54886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final View f54887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f54888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f54889j;

    public x0(@NonNull n0 n0Var, @NonNull n0 n0Var2, @NonNull n0 n0Var3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull View view, @NonNull View view2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f54880a = n0Var;
        this.f54881b = n0Var2;
        this.f54882c = n0Var3;
        this.f54883d = linearLayout;
        this.f54884e = linearLayout2;
        this.f54885f = linearLayout3;
        this.f54886g = view;
        this.f54887h = view2;
        this.f54888i = textView;
        this.f54889j = textView2;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188671975")) {
            return (x0) iSurgeon.surgeon$dispatch("-1188671975", new Object[]{view});
        }
        int i12 = 2131362333;
        View viewFindViewById = view.findViewById(2131362333);
        if (viewFindViewById != null) {
            n0 n0VarA = n0.a(viewFindViewById);
            i12 = 2131362334;
            View viewFindViewById2 = view.findViewById(2131362334);
            if (viewFindViewById2 != null) {
                n0 n0VarA2 = n0.a(viewFindViewById2);
                i12 = 2131362335;
                View viewFindViewById3 = view.findViewById(2131362335);
                if (viewFindViewById3 != null) {
                    n0 n0VarA3 = n0.a(viewFindViewById3);
                    i12 = 2131362337;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(2131362337);
                    if (linearLayout != null) {
                        i12 = 2131362338;
                        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(2131362338);
                        if (linearLayout2 != null) {
                            i12 = 2131362339;
                            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(2131362339);
                            if (linearLayout3 != null) {
                                i12 = 2131366486;
                                View viewFindViewById4 = view.findViewById(2131366486);
                                if (viewFindViewById4 != null) {
                                    i12 = 2131366487;
                                    View viewFindViewById5 = view.findViewById(2131366487);
                                    if (viewFindViewById5 != null) {
                                        i12 = 2131367089;
                                        TextView textView = (TextView) view.findViewById(2131367089);
                                        if (textView != null) {
                                            i12 = 2131368128;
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i12)));
    }
}
