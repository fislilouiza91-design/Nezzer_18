package bq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.homev3.view.AnimateTextView;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f6096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ char[] f6097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StringBuffer f6098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimateTextView f6099d;

    public a(Ref$IntRef ref$IntRef, char[] cArr, StringBuffer stringBuffer, AnimateTextView animateTextView) {
        this.f6096a = ref$IntRef;
        this.f6097b = cArr;
        this.f6098c = stringBuffer;
        this.f6099d = animateTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290874096")) {
            iSurgeon.surgeon$dispatch("-1290874096", new Object[]{this});
            return;
        }
        Ref$IntRef ref$IntRef = this.f6096a;
        int i12 = ref$IntRef.element;
        char[] cArr = this.f6097b;
        if (i12 < cArr.length) {
            ref$IntRef.element = 1 + i12;
            char c12 = cArr[i12];
            StringBuffer stringBuffer = this.f6098c;
            stringBuffer.append(c12);
            String string = stringBuffer.toString();
            AnimateTextView animateTextView = this.f6099d;
            animateTextView.setText(string);
            animateTextView.f31355a.postDelayed(this, animateTextView.getTime());
        }
    }
}
