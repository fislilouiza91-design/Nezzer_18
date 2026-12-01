package lm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(@NonNull FragmentActivity fragmentActivity, @StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281793158")) {
            iSurgeon.surgeon$dispatch("281793158", new Object[]{fragmentActivity, 2131232487, Integer.valueOf(i)});
            return;
        }
        Toast toast = new Toast(fragmentActivity);
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(2131560855, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(2131364263);
        TextView textView = (TextView) viewInflate.findViewById(2131367211);
        toast.setView(viewInflate);
        imageView.setImageResource(2131232487);
        textView.setText(i);
        toast.setGravity(17, 0, 0);
        toast.setDuration(1);
        toast.show();
    }
}
