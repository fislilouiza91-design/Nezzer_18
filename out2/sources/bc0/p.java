package bc0;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.StyleSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final MetricAffectingSpan a(int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1018836057")) {
                return (MetricAffectingSpan) iSurgeon.surgeon$dispatch("1018836057", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            }
            return z ? new h(i) : new AbsoluteSizeSpan(i);
        }

        @JvmStatic
        @Nullable
        public final SpannableStringBuilder b(@NotNull q qVar) {
            String str;
            String str2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2051249155")) {
                return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("2051249155", new Object[]{this, qVar});
            }
            kotlin.jvm.internal.i.f(qVar, "priceConfig");
            String str3 = qVar.c;
            if (str3 == null || qVar.e == null || qVar.h == null || qVar.f == null || qVar.g == null) {
                return null;
            }
            List listM = w.M(str3, new String[]{"."}, 0, 6);
            if (listM.isEmpty()) {
                return null;
            }
            String str4 = qVar.e;
            if (qVar.n) {
                str4 = "\u200e" + ((Object) qVar.e) + (char) 8206;
            }
            String str5 = (String) listM.get(0);
            StringBuilder sb = new StringBuilder();
            int length = str5.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    sb.insert(0, str5.charAt(length));
                    int length2 = str5.length() - length;
                    if (length2 != str5.length() && length2 % 3 == 0) {
                        sb.insert(0, qVar.d);
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            if (kotlin.jvm.internal.i.a(qVar.g, "left")) {
                sb.insert(0, str4);
            }
            int length3 = sb.length();
            if (qVar.p) {
                String str6 = qVar.h;
                if (str6 != null && !str6.equals("KRW") && (str = qVar.h) != null && !str.equals("JPY") && listM.size() != 1 && !kotlin.jvm.internal.i.a(listM.get(1), "0") && (str2 = qVar.f) != null) {
                    sb.append(str2);
                    sb.append((String) listM.get(1));
                }
            } else if (!kotlin.jvm.internal.i.a(qVar.h, "KRW") && !kotlin.jvm.internal.i.a(qVar.h, "JPY")) {
                sb.append(qVar.f);
                if (listM.size() == 1) {
                    sb.append("00");
                } else {
                    String str7 = (String) listM.get(1);
                    if (str7.length() == 1) {
                        sb.append(str7);
                        sb.append("0");
                    } else {
                        sb.append(str7);
                    }
                }
            }
            if (kotlin.jvm.internal.i.a(qVar.g, "right")) {
                sb.append(str4);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb);
            int i2 = qVar.i;
            int i3 = qVar.j;
            int i4 = qVar.k;
            boolean z = qVar.o && kotlin.jvm.internal.i.a(qVar.h, "GBP");
            if (qVar.i == 0 || qVar.j == 0 || qVar.k == 0) {
                i2 = (int) qVar.b;
                String str8 = qVar.a;
                if (str8 == null) {
                    i3 = i2;
                    i4 = i3;
                } else {
                    int i5 = str8.equals("INTEGER_STRESS") ? (int) ((qVar.b * 5) / 3) : i2;
                    i3 = i2;
                    i4 = i3;
                    i2 = i5;
                }
            }
            try {
                if (kotlin.jvm.internal.i.a(qVar.g, "left")) {
                    spannableStringBuilder.setSpan(a(i4, z), 0, str4.length(), 18);
                    spannableStringBuilder.setSpan(a(i2, z), str4.length(), length3, 18);
                    spannableStringBuilder.setSpan(a(i3, z), length3, sb.length(), 18);
                    if (qVar.l.equals("Bold")) {
                        spannableStringBuilder.setSpan(new StyleSpan(1), 0, str4.length(), 18);
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(0), 0, str4.length(), 18);
                    }
                    if (qVar.m.equals("Bold")) {
                        spannableStringBuilder.setSpan(new StyleSpan(1), str4.length(), sb.length(), 18);
                        return spannableStringBuilder;
                    }
                    spannableStringBuilder.setSpan(new StyleSpan(0), str4.length(), sb.length(), 18);
                    return spannableStringBuilder;
                }
                spannableStringBuilder.setSpan(a(i2, z), 0, length3, 18);
                spannableStringBuilder.setSpan(a(i3, z), length3, sb.length() - str4.length(), 18);
                spannableStringBuilder.setSpan(a(i4, z), sb.length() - str4.length(), sb.length(), 18);
                if (qVar.l.equals("Bold")) {
                    spannableStringBuilder.setSpan(new StyleSpan(1), sb.length() - str4.length(), sb.length(), 18);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(0), sb.length() - str4.length(), sb.length(), 18);
                }
                if (qVar.m.equals("Bold")) {
                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, sb.length() - str4.length(), 18);
                    return spannableStringBuilder;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), 0, sb.length() - str4.length(), 18);
                return spannableStringBuilder;
            } catch (Exception unused) {
            }
        }
    }

    @JvmStatic
    @Nullable
    public static final SpannableStringBuilder a(@NotNull q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-947360245") ? (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-947360245", new Object[]{qVar}) : a.b(qVar);
    }
}
