package xh0;

import android.text.TextPaint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f73039a = new a();

    public static final class a extends ThreadLocal<TextPaint> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.ThreadLocal
        public final TextPaint initialValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1460204630") ? (TextPaint) iSurgeon.surgeon$dispatch("1460204630", new Object[]{this}) : new TextPaint();
        }
    }

    public static final float a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729540018")) {
            return ((Float) iSurgeon.surgeon$dispatch("729540018", new Object[]{Float.valueOf(f12)})).floatValue();
        }
        TextPaint textPaint = f73039a.get();
        if (textPaint == null) {
            textPaint = new TextPaint();
        }
        if (textPaint.getTextSize() != f12) {
            textPaint.setTextSize(f12);
        }
        return textPaint.measureText(" ");
    }
}
