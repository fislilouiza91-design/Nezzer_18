package tk;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CodeInputView f16212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f16213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final f f16214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f16215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f16216e;

    public d(@NonNull CodeInputView codeInputView, @NonNull TextView textView, @NonNull f fVar, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f16212a = codeInputView;
        this.f16213b = textView;
        this.f16214c = fVar;
        this.f16215d = textView2;
        this.f16216e = textView3;
    }

    @NonNull
    public static d a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155285659")) {
            return (d) iSurgeon.surgeon$dispatch("155285659", new Object[]{view});
        }
        int i10 = 2131362820;
        CodeInputView codeInputView = (CodeInputView) view.findViewById(2131362820);
        if (codeInputView != null) {
            i10 = 2131363624;
            TextView textView = (TextView) view.findViewById(2131363624);
            if (textView != null) {
                i10 = 2131366823;
                View viewFindViewById = view.findViewById(2131366823);
                if (viewFindViewById != null) {
                    f fVarA = f.a(viewFindViewById);
                    i10 = 2131366988;
                    if (((TextView) view.findViewById(2131366988)) != null) {
                        i10 = 2131367570;
                        TextView textView2 = (TextView) view.findViewById(2131367570);
                        if (textView2 != null) {
                            i10 = 2131367573;
                            TextView textView3 = (TextView) view.findViewById(2131367573);
                            if (textView3 != null) {
                                return new d(codeInputView, textView, fVarA, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
