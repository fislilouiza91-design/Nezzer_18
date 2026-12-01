package i6;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f55747b;

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1011299253")) {
                return (String) iSurgeon.surgeon$dispatch("1011299253", new Object[]{this});
            }
            return "TransformProp{method=" + this.f55746a + ", args=" + Arrays.toString(this.f55747b) + '}';
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    @Nullable
    public static List<a> a(@Nullable String str) {
        char c12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547053384")) {
            return (List) iSurgeon.surgeon$dispatch("-1547053384", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        float[] fArr = new float[3];
        Arrays.fill(fArr, Float.NaN);
        LinkedList linkedList = new LinkedList();
        int i12 = 0;
        boolean z12 = false;
        int i13 = 0;
        int iIntValue = -1;
        int i14 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == ' ') {
                i13++;
            } else if (z12) {
                if (!z12) {
                    continue;
                } else if (cCharAt == ',') {
                    float fB = b(iIntValue, i14, str.substring(i13, i12).trim());
                    if (i14 >= 3) {
                        throw new IllegalArgumentException("Invalid Transform args, too many args: ".concat(str));
                    }
                    fArr[i14] = fB;
                    i14++;
                    i13 = i12 + 1;
                } else if (cCharAt == ')') {
                    float fB2 = b(iIntValue, i14, str.substring(i13, i12).trim());
                    if (i14 >= 3) {
                        throw new IllegalArgumentException("Invalid Transform args, too many args: ".concat(str));
                    }
                    fArr[i14] = fB2;
                    a aVar = new a();
                    aVar.f55746a = iIntValue;
                    aVar.f55747b = fArr;
                    linkedList.add(aVar);
                    float[] fArr2 = new float[3];
                    Arrays.fill(fArr2, Float.NaN);
                    i13 = i12 + 1;
                    fArr = fArr2;
                    z12 = false;
                    iIntValue = -1;
                    i14 = 0;
                } else {
                    continue;
                }
            } else if (cCharAt == '(') {
                String strTrim = str.substring(i13, i12).trim();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1950753716")) {
                    Object[] objArr = new Object[1];
                    objArr[c12] = strTrim;
                    iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("1950753716", objArr)).intValue();
                } else {
                    if (strTrim == null) {
                        throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Invalid Transform method: ", strTrim));
                    }
                    switch (strTrim) {
                        case "translate3d":
                            iIntValue = 1;
                            break;
                        case "translateX":
                            iIntValue = 2;
                            break;
                        case "translateY":
                            iIntValue = 3;
                            break;
                        case "rotate":
                            iIntValue = 4;
                            break;
                        case "scaleX":
                            iIntValue = 7;
                            break;
                        case "scaleY":
                            iIntValue = 8;
                            break;
                        case "scale":
                            iIntValue = 6;
                            break;
                        case "translate":
                            iIntValue = 0;
                            break;
                        case "rotateZ":
                            iIntValue = 5;
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid Transform method: ".concat(strTrim));
                    }
                }
                i13 = i12 + 1;
                z12 = true;
            } else {
                continue;
            }
            i12++;
            c12 = 0;
        }
        LinkedList linkedList2 = linkedList.isEmpty() ? null : linkedList;
        if (linkedList2 != null || TextUtils.isEmpty(str.trim())) {
            return linkedList2;
        }
        throw new IllegalArgumentException("Invalid Transform format: ".concat(str));
    }

    public static float b(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899333918")) {
            return ((Float) iSurgeon.surgeon$dispatch("899333918", new Object[]{str, Integer.valueOf(i12), Integer.valueOf(i13)})).floatValue();
        }
        switch (i12) {
            case 0:
            case 1:
            case 2:
            case 3:
                return Float.parseFloat(str);
            case 4:
            case 5:
                if (str.endsWith("deg")) {
                    return Float.parseFloat(str.substring(0, str.length() - 3));
                }
                throw new IllegalArgumentException("Invalid Transform deg arg: ".concat(str));
            case 6:
            case 7:
            case 8:
                return Float.parseFloat(str);
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Invalid Transform method: "));
        }
    }
}
