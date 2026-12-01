package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CountrySelectView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ImageView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final AppCompatTextView c;

    public r0(@NonNull ImageView imageView, @NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = imageView;
        this.b = textView;
        this.c = appCompatTextView;
    }

    @NonNull
    public static r0 a(@NonNull LayoutInflater layoutInflater, @Nullable CountrySelectView countrySelectView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085063436")) {
            return (r0) iSurgeon.surgeon$dispatch("2085063436", new Object[]{layoutInflater, countrySelectView, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560081, (ViewGroup) countrySelectView, false);
        countrySelectView.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1892304339")) {
            return (r0) iSurgeon2.surgeon$dispatch("1892304339", new Object[]{viewInflate});
        }
        int i = 2131364305;
        ImageView imageView = (ImageView) viewInflate.findViewById(2131364305);
        if (imageView != null) {
            i = 2131367211;
            TextView textView = (TextView) viewInflate.findViewById(2131367211);
            if (textView != null) {
                i = 2131367226;
                AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131367226);
                if (appCompatTextViewFindViewById != null) {
                    return new r0(imageView, textView, appCompatTextViewFindViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
