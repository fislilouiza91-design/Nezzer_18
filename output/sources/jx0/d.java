package jx0;

import android.content.ClipboardManager;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements View.OnLongClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f57340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f57341b;

    public d(TextView textView, String str) {
        this.f57340a = textView;
        this.f57341b = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        TextView textView = this.f57340a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525618907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-525618907", new Object[]{this, view})).booleanValue();
        }
        try {
            ((ClipboardManager) textView.getContext().getSystemService("clipboard")).setText(this.f57341b);
            m.c(2131888196, textView.getContext());
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
        return true;
    }
}
