package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AnyThread
@RequiresApi(19)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final androidx.emoji2.text.flatbuffer.b f2359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final char[] f2360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final a f2361c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Typeface f2362d;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f2363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public EmojiMetadata f2364b;

        public a() {
            this(1);
        }

        public final void a(@NonNull EmojiMetadata emojiMetadata, int i10, int i11) {
            int iA = emojiMetadata.a(i10);
            SparseArray<a> sparseArray = this.f2363a;
            a aVar = sparseArray == null ? null : sparseArray.get(iA);
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(emojiMetadata.a(i10), aVar);
            }
            if (i11 > i10) {
                aVar.a(emojiMetadata, i10 + 1, i11);
            } else {
                aVar.f2364b = emojiMetadata;
            }
        }

        public a(int i10) {
            this.f2363a = new SparseArray<>(i10);
        }
    }

    public n(@NonNull Typeface typeface, @NonNull androidx.emoji2.text.flatbuffer.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        this.f2362d = typeface;
        this.f2359a = bVar;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i14 = iA + bVar.f2328a;
            i10 = bVar.f2329b.getInt(bVar.f2329b.getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        this.f2360b = new char[i10 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i15 = iA2 + bVar.f2328a;
            i11 = bVar.f2329b.getInt(bVar.f2329b.getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            EmojiMetadata emojiMetadata = new EmojiMetadata(this, i16);
            androidx.emoji2.text.flatbuffer.a aVarB = emojiMetadata.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? aVarB.f2329b.getInt(iA3 + aVarB.f2328a) : 0, this.f2360b, i16 * 2);
            androidx.emoji2.text.flatbuffer.a aVarB2 = emojiMetadata.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i17 = iA4 + aVarB2.f2328a;
                i12 = aVarB2.f2329b.getInt(aVarB2.f2329b.getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            androidx.core.util.g.a("invalid metadata codepoint length", i12 > 0);
            androidx.emoji2.text.flatbuffer.a aVarB3 = emojiMetadata.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i18 = iA5 + aVarB3.f2328a;
                i13 = aVarB3.f2329b.getInt(aVarB3.f2329b.getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            this.f2361c.a(emojiMetadata, 0, i13 - 1);
        }
    }
}
