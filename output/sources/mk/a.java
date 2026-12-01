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
    public InterfaceC0771a f61937a;

    /* JADX INFO: renamed from: mk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0771a {
        void c(TextView textView);
    }

    public final void a(InterfaceC0771a interfaceC0771a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855781739")) {
            iSurgeon.surgeon$dispatch("-855781739", new Object[]{this, interfaceC0771a});
        } else {
            this.f61937a = interfaceC0771a;
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889168778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-889168778", new Object[]{this, textView, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 6) {
            return false;
        }
        textView.clearFocus();
        if (textView.getContext() instanceof Activity) {
            h.d((Activity) textView.getContext(), textView);
        }
        InterfaceC0771a interfaceC0771a = this.f61937a;
        if (interfaceC0771a != null) {
            interfaceC0771a.c(textView);
        }
        return true;
    }
}
