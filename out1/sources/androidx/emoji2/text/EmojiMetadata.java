package androidx.emoji2.text;

import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AnyThread
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class EmojiMetadata {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<androidx.emoji2.text.flatbuffer.a> f2319d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final n f2321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f2322c = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HasGlyph {
    }

    public EmojiMetadata(@NonNull n nVar, @IntRange(from = 0) int i10) {
        this.f2321b = nVar;
        this.f2320a = i10;
    }

    public final int a(int i10) {
        androidx.emoji2.text.flatbuffer.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarB.f2329b;
        int i11 = iA + aVarB.f2328a;
        return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
    }

    public final androidx.emoji2.text.flatbuffer.a b() {
        ThreadLocal<androidx.emoji2.text.flatbuffer.a> threadLocal = f2319d;
        androidx.emoji2.text.flatbuffer.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new androidx.emoji2.text.flatbuffer.a();
            threadLocal.set(aVar);
        }
        androidx.emoji2.text.flatbuffer.b bVar = this.f2321b.f2359a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i10 = iA + bVar.f2328a;
            int i11 = (this.f2320a * 4) + bVar.f2329b.getInt(i10) + i10 + 4;
            int i12 = bVar.f2329b.getInt(i11) + i11;
            ByteBuffer byteBuffer = bVar.f2329b;
            aVar.f2329b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f2328a = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                aVar.f2330c = i13;
                aVar.f2331d = aVar.f2329b.getShort(i13);
                return aVar;
            }
            aVar.f2328a = 0;
            aVar.f2330c = 0;
            aVar.f2331d = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        androidx.emoji2.text.flatbuffer.a aVarB = b();
        int iA = aVarB.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? aVarB.f2329b.getInt(iA + aVarB.f2328a) : 0));
        sb2.append(", codepoints:");
        androidx.emoji2.text.flatbuffer.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i11 = iA2 + aVarB2.f2328a;
            i10 = aVarB2.f2329b.getInt(aVarB2.f2329b.getInt(i11) + i11);
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(Integer.toHexString(a(i12)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
