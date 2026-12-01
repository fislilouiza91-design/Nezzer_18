package os0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f65071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f65072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f65073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f65074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f65075e;

    public a(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view) {
        this.f65071a = relativeLayout;
        this.f65072b = imageView;
        this.f65073c = textView;
        this.f65074d = textView2;
        this.f65075e = view;
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536377382")) {
            return (a) iSurgeon.surgeon$dispatch("536377382", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        View viewInflate = layoutInflater.inflate(2131559760, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1221728513")) {
            return (a) iSurgeon2.surgeon$dispatch("-1221728513", new Object[]{viewInflate});
        }
        int i12 = 2131364161;
        ImageView imageView = (ImageView) v2.a.a(2131364161, viewInflate);
        if (imageView != null) {
            i12 = 2131367142;
            TextView textView = (TextView) v2.a.a(2131367142, viewInflate);
            if (textView != null) {
                i12 = 2131367205;
                TextView textView2 = (TextView) v2.a.a(2131367205, viewInflate);
                if (textView2 != null) {
                    i12 = 2131367211;
                    if (((TextView) v2.a.a(2131367211, viewInflate)) != null) {
                        i12 = 2131368062;
                        if (((TextView) v2.a.a(2131368062, viewInflate)) != null) {
                            i12 = 2131368258;
                            View viewA = v2.a.a(2131368258, viewInflate);
                            if (viewA != null) {
                                return new a((RelativeLayout) viewInflate, imageView, textView, textView2, viewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i12)));
    }

    @NonNull
    public final RelativeLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "527444760") ? (RelativeLayout) iSurgeon.surgeon$dispatch("527444760", new Object[]{this}) : this.f65071a;
    }
}
