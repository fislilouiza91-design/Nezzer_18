package mk;

import android.app.Activity;
import android.view.KeyEvent;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.util.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements TextView.OnEditorActionListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0164a f14765a;

    /* JADX INFO: renamed from: mk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0164a {
        void c(TextView textView);
    }

    public final void a(InterfaceC0164a interfaceC0164a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855781739")) {
            iSurgeon.surgeon$dispatch("-855781739", new Object[]{this, interfaceC0164a});
        } else {
            this.f14765a = interfaceC0164a;
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889168778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-889168778", new Object[]{this, textView, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        if (i10 != 6) {
            return false;
        }
        textView.clearFocus();
        if (textView.getContext() instanceof Activity) {
            h.d((Activity) textView.getContext(), textView);
        }
        InterfaceC0164a interfaceC0164a = this.f14765a;
        if (interfaceC0164a != null) {
            interfaceC0164a.c(textView);
        }
        return true;
    }
}
