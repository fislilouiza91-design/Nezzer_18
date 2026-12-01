package ro1;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public i(FragmentActivity fragmentActivity) {
        super((Context) fragmentActivity);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152213646")) {
            iSurgeon.surgeon$dispatch("1152213646", new Object[]{this});
            return;
        }
        setHeight(-2);
        setWidth(-1);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(LayoutInflater.from(fragmentActivity).inflate(2131558954, (ViewGroup) null, false));
    }
}
