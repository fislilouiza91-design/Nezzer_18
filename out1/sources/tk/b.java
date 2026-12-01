package tk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f16202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final IconTextView f16203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final f f16204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f16205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f16206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f16207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f16208g;

    public b(@NonNull LinearLayout linearLayout, @NonNull IconTextView iconTextView, @NonNull f fVar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f16202a = linearLayout;
        this.f16203b = iconTextView;
        this.f16204c = fVar;
        this.f16205d = textView;
        this.f16206e = textView2;
        this.f16207f = textView3;
        this.f16208g = textView4;
    }

    @NonNull
    public static b a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573786875")) {
            return (b) iSurgeon.surgeon$dispatch("1573786875", new Object[]{view});
        }
        int i10 = 2131362608;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131362608);
        if (linearLayout != null) {
            i10 = 2131363734;
            if (((Guideline) view.findViewById(2131363734)) != null) {
                i10 = 2131363737;
                if (((Guideline) view.findViewById(2131363737)) != null) {
                    i10 = 2131363879;
                    IconTextView iconTextView = (IconTextView) view.findViewById(2131363879);
                    if (iconTextView != null) {
                        i10 = 2131366823;
                        View viewFindViewById = view.findViewById(2131366823);
                        if (viewFindViewById != null) {
                            f fVarA = f.a(viewFindViewById);
                            i10 = 2131366988;
                            TextView textView = (TextView) view.findViewById(2131366988);
                            if (textView != null) {
                                i10 = 2131367353;
                                TextView textView2 = (TextView) view.findViewById(2131367353);
                                if (textView2 != null) {
                                    i10 = 2131367573;
                                    TextView textView3 = (TextView) view.findViewById(2131367573);
                                    if (textView3 != null) {
                                        i10 = 2131368018;
                                        TextView textView4 = (TextView) view.findViewById(2131368018);
                                        if (textView4 != null) {
                                            return new b(linearLayout, iconTextView, fVarA, textView, textView2, textView3, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
