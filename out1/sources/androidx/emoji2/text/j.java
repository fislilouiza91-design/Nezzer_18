package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final EmojiMetadata f2346b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f2345a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2347c = 1.0f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public j(@NonNull EmojiMetadata emojiMetadata) {
        androidx.core.util.g.d(emojiMetadata, "metadata cannot be null");
        this.f2346b = emojiMetadata;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f2345a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        EmojiMetadata emojiMetadata = this.f2346b;
        androidx.emoji2.text.flatbuffer.a aVarB = emojiMetadata.b();
        int iA = aVarB.a(14);
        this.f2347c = fAbs / (iA != 0 ? aVarB.f2329b.getShort(iA + aVarB.f2328a) : (short) 0);
        androidx.emoji2.text.flatbuffer.a aVarB2 = emojiMetadata.b();
        int iA2 = aVarB2.a(14);
        if (iA2 != 0) {
            aVarB2.f2329b.getShort(iA2 + aVarB2.f2328a);
        }
        androidx.emoji2.text.flatbuffer.a aVarB3 = emojiMetadata.b();
        int iA3 = aVarB3.a(12);
        short s10 = (short) ((iA3 != 0 ? aVarB3.f2329b.getShort(iA3 + aVarB3.f2328a) : (short) 0) * this.f2347c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s10;
    }
}
