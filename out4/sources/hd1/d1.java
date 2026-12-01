package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatCheckBox a;

    @NonNull
    public final RemoteImageView b;

    @NonNull
    public final View c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    public d1(@NonNull AppCompatCheckBox appCompatCheckBox, @NonNull RemoteImageView remoteImageView, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.a = appCompatCheckBox;
        this.b = remoteImageView;
        this.c = view;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
    }

    @NonNull
    public static d1 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850149849")) {
            return (d1) iSurgeon.surgeon$dispatch("850149849", new Object[]{view});
        }
        int i = 2131362750;
        AppCompatCheckBox appCompatCheckBoxFindViewById = view.findViewById(2131362750);
        if (appCompatCheckBoxFindViewById != null) {
            i = 2131364263;
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364263);
            if (remoteImageViewFindViewById != null) {
                i = 2131366486;
                View viewFindViewById = view.findViewById(2131366486);
                if (viewFindViewById != null) {
                    i = 2131367462;
                    TextView textView = (TextView) view.findViewById(2131367462);
                    if (textView != null) {
                        i = 2131367678;
                        TextView textView2 = (TextView) view.findViewById(2131367678);
                        if (textView2 != null) {
                            i = 2131367679;
                            TextView textView3 = (TextView) view.findViewById(2131367679);
                            if (textView3 != null) {
                                i = 2131367680;
                                TextView textView4 = (TextView) view.findViewById(2131367680);
                                if (textView4 != null) {
                                    i = 2131368056;
                                    TextView textView5 = (TextView) view.findViewById(2131368056);
                                    if (textView5 != null) {
                                        return new d1(appCompatCheckBoxFindViewById, remoteImageViewFindViewById, viewFindViewById, textView, textView2, textView3, textView4, textView5);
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
