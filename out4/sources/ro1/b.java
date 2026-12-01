package ro1;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b(FragmentActivity fragmentActivity) {
        super((Context) fragmentActivity);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140552980")) {
            iSurgeon.surgeon$dispatch("2140552980", new Object[]{this});
            return;
        }
        setHeight(-1);
        setWidth(-1);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(fragmentActivity.getResources().getColor(2131101090)));
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(2131558951, (ViewGroup) null, false);
        viewInflate.setOnClickListener(new a(this));
        setContentView(viewInflate);
    }
}
