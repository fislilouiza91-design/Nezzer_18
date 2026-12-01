package kotlin.uuid;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nUuidJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n1#1,277:1\n277#1:278\n277#1:279\n277#1:280\n277#1:281\n277#1:282\n277#1:283\n277#1:284\n277#1:285\n*S KotlinDebug\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n139#1:278\n140#1:279\n184#1:280\n185#1:281\n224#1:282\n225#1:283\n271#1:284\n272#1:285\n*E\n"})
public class a {
    @ExperimentalUuidApi
    public static final void a(long j12, @NotNull byte[] bArr, int i12, int i13, int i14) {
        int i15 = 7 - i13;
        int i16 = 8 - i14;
        if (i16 > i15) {
            return;
        }
        while (true) {
            int i17 = g.f59774a[(int) ((j12 >> (i15 << 3)) & 255)];
            int i18 = i12 + 1;
            bArr[i12] = (byte) (i17 >> 8);
            i12 += 2;
            bArr[i18] = (byte) i17;
            if (i15 == i16) {
                return;
            } else {
                i15--;
            }
        }
    }

    @ExperimentalUuidApi
    public static final void b(long j12, @NotNull byte[] bArr, int i12) {
        int i13 = 7;
        while (-1 < i13) {
            bArr[i12] = (byte) (j12 >> (i13 << 3));
            i13--;
            i12++;
        }
    }
}
