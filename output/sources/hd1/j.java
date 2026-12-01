package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f54752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f54753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f54754c;

    public j(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f54752a = linearLayout;
        this.f54753b = imageView;
        this.f54754c = textView;
    }

    @NonNull
    public static j b(@NonNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776382285")) {
            return (j) iSurgeon.surgeon$dispatch("-1776382285", new Object[]{layoutInflater});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-378091808")) {
            return (j) iSurgeon2.surgeon$dispatch("-378091808", new Object[]{layoutInflater, null, Boolean.FALSE});
        }
        View viewInflate = layoutInflater.inflate(2131560041, (ViewGroup) null, false);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "984043385")) {
            return (j) iSurgeon3.surgeon$dispatch("984043385", new Object[]{viewInflate});
        }
        int i12 = 2131363877;
        ImageView imageView = (ImageView) viewInflate.findViewById(2131363877);
        if (imageView != null) {
            i12 = 2131368004;
            TextView textView = (TextView) viewInflate.findViewById(2131368004);
            if (textView != null) {
                return new j((LinearLayout) viewInflate, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i12)));
    }

    @NonNull
    public final LinearLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808612324") ? (LinearLayout) iSurgeon.surgeon$dispatch("808612324", new Object[]{this}) : this.f54752a;
    }
}
