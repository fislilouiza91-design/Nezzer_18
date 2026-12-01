package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<StringBuilder> f2324b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f2325a;

    public e() {
        TextPaint textPaint = new TextPaint();
        this.f2325a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
