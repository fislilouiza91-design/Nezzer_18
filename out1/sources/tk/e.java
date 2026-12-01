package tk;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f16217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CodeInputView f16218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final f f16219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f16220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f16221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f16222f;

    public e(@NonNull TextView textView, @NonNull CodeInputView codeInputView, @NonNull f fVar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f16217a = textView;
        this.f16218b = codeInputView;
        this.f16219c = fVar;
        this.f16220d = textView2;
        this.f16221e = textView3;
        this.f16222f = textView4;
    }

    @NonNull
    public static e a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896337239")) {
            return (e) iSurgeon.surgeon$dispatch("-1896337239", new Object[]{view});
        }
        int i10 = 2131363724;
        if (((Guideline) view.findViewById(2131363724)) != null) {
            i10 = 2131363727;
            if (((Guideline) view.findViewById(2131363727)) != null) {
                i10 = 2131365792;
                TextView textView = (TextView) view.findViewById(2131365792);
                if (textView != null) {
                    i10 = 2131366456;
                    CodeInputView codeInputView = (CodeInputView) view.findViewById(2131366456);
                    if (codeInputView != null) {
                        i10 = 2131366823;
                        View viewFindViewById = view.findViewById(2131366823);
                        if (viewFindViewById != null) {
                            f fVarA = f.a(viewFindViewById);
                            i10 = 2131366988;
                            TextView textView2 = (TextView) view.findViewById(2131366988);
                            if (textView2 != null) {
                                i10 = 2131367573;
                                TextView textView3 = (TextView) view.findViewById(2131367573);
                                if (textView3 != null) {
                                    i10 = 2131368018;
                                    TextView textView4 = (TextView) view.findViewById(2131368018);
                                    if (textView4 != null) {
                                        return new e(textView, codeInputView, fVarA, textView2, textView3, textView4);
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
