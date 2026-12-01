package kotlin.text;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1249:1\n1198#1,7:1251\n1198#1,7:1258\n1198#1,7:1265\n1198#1,7:1272\n1198#1,7:1279\n1198#1,7:1286\n1198#1,7:1293\n1198#1,7:1300\n1209#1,5:1307\n1209#1,5:1312\n1198#1,7:1317\n1198#1,7:1324\n1209#1,5:1331\n1218#1,5:1336\n1#2:1250\n1188#3,3:1341\n1188#3,3:1344\n1188#3,3:1347\n1188#3,3:1350\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n457#1:1251,7\n490#1:1258,7\n494#1:1265,7\n497#1:1272,7\n538#1:1279,7\n541#1:1286,7\n546#1:1293,7\n551#1:1300,7\n558#1:1307,5\n559#1:1312,5\n1153#1:1317,7\n1155#1:1324,7\n1183#1:1331,5\n1191#1:1336,5\n43#1:1341,3\n44#1:1344,3\n55#1:1347,3\n56#1:1350,3\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final int[] f59774a;

    static {
        int[] iArr = new int[256];
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            iArr[i13] = "0123456789abcdef".charAt(i13 & 15) | ("0123456789abcdef".charAt(i13 >> 4) << '\b');
        }
        f59774a = iArr;
        int[] iArr2 = new int[256];
        for (int i14 = 0; i14 < 256; i14++) {
            iArr2[i14] = "0123456789ABCDEF".charAt(i14 & 15) | ("0123456789ABCDEF".charAt(i14 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i15 = 0; i15 < 256; i15++) {
            iArr3[i15] = -1;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i18)] = i19;
            i18++;
            i19++;
        }
        long[] jArr = new long[256];
        for (int i22 = 0; i22 < 256; i22++) {
            jArr[i22] = -1;
        }
        int i23 = 0;
        int i24 = 0;
        while (i23 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i23)] = i24;
            i23++;
            i24++;
        }
        int i25 = 0;
        while (i12 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i12)] = i25;
            i12++;
            i25++;
        }
    }
}
