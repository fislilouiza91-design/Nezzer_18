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
public final class j extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public j(FragmentActivity fragmentActivity) {
        super((Context) fragmentActivity);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454050303")) {
            iSurgeon.surgeon$dispatch("454050303", new Object[]{this});
            return;
        }
        setHeight(-2);
        setWidth(-2);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(LayoutInflater.from(fragmentActivity).inflate(2131558953, (ViewGroup) null, false));
    }
}
