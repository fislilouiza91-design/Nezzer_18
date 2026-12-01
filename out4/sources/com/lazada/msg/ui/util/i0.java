package com.lazada.msg.ui.util;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.mtop.pojo.Placeholder;
import com.taobao.message.kit.util.MessageLog;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nPlaceholderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderHelper.kt\ncom/lazada/msg/ui/util/PlaceholderHelper\n+ 2 IMLog.kt\ncom/lazada/msg/ui/util/IMLogKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n23#2,6:150\n15#2,6:156\n63#2,6:163\n1#3:162\n*S KotlinDebug\n*F\n+ 1 PlaceholderHelper.kt\ncom/lazada/msg/ui/util/PlaceholderHelper\n*L\n67#1:150,6\n70#1:156,6\n104#1:163,6\n*E\n"})
public final class i0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a implements Comparator<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "692371801")) {
                return ((Integer) iSurgeon.surgeon$dispatch("692371801", new Object[]{this, cVar3, cVar4})).intValue();
            }
            kotlin.jvm.internal.i.f(cVar3, "a");
            kotlin.jvm.internal.i.f(cVar4, "b");
            int i = cVar3.b;
            int i2 = cVar4.b;
            if (i < i2) {
                return 1;
            }
            if (i > i2) {
                return -1;
            }
            return kotlin.jvm.internal.i.h(cVar3.c, cVar4.c);
        }
    }

    public static final class b {

        @JvmField
        @NotNull
        public final DateFormat a;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final b a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1859896415")) {
                    return (b) iSurgeon.surgeon$dispatch("1859896415", new Object[]{this});
                }
                DateFormat dateInstance = DateFormat.getDateInstance(3, Locale.getDefault());
                kotlin.jvm.internal.i.e(dateInstance, "getDateInstance(DateForm…ORT, Locale.getDefault())");
                return new b(dateInstance);
            }
        }

        public b(@NotNull DateFormat dateFormat) {
            this.a = dateFormat;
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmField
        @NotNull
        public final Placeholder a;

        @JvmField
        public int b;

        @JvmField
        public int c;

        @JvmField
        public int d;

        public c(@NotNull Placeholder placeholder) {
            this.a = placeholder;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1265085748")) {
                return (String) iSurgeon.surgeon$dispatch("-1265085748", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ActionSpec(placeholder=");
            sb.append(this.a);
            sb.append(", start=");
            sb.append(this.b);
            sb.append(", end=");
            sb.append(this.c);
            sb.append(", flag=");
            return android.taobao.windvane.webview.c.a(sb, this.d, ')');
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final CharSequence a(@NotNull String str, @Nullable List<? extends Placeholder> list) {
        long j;
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637824019")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("637824019", new Object[]{str, list});
        }
        kotlin.jvm.internal.i.f(str, "text");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1651301261")) {
            return (CharSequence) iSurgeon2.surgeon$dispatch("1651301261", new Object[]{str, list, null});
        }
        try {
            List<? extends Placeholder> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList<c> arrayList = new ArrayList(list.size());
                for (Placeholder placeholder : list) {
                    String str2 = placeholder.placeholder;
                    String str3 = placeholder.actionName;
                    if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && (iC = kotlin.text.w.C(str, str2, 0, false, 6)) >= 0) {
                        c cVar = new c(placeholder);
                        cVar.b = iC;
                        cVar.c = iC + str2.length();
                        cVar.d = 33;
                        arrayList.add(cVar);
                    }
                }
                Collections.sort(arrayList, a);
                if (!arrayList.isEmpty()) {
                    if (IMLogKt.a()) {
                        arrayList.toString();
                    } else {
                        MessageLog.d("PlaceholderHelper", "replace: " + arrayList);
                    }
                    int length = str.length();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    b bVarA = new b.a().a();
                    for (c cVar2 : arrayList) {
                        Placeholder placeholder2 = cVar2.a;
                        int i = cVar2.c;
                        if (length > i) {
                            String strSubstring = str.substring(i, length);
                            kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            spannableStringBuilder.insert(0, (CharSequence) strSubstring);
                        }
                        String str4 = placeholder2.actionName;
                        if (placeholder2.isDateValue()) {
                            DateFormat dateFormat = bVarA.a;
                            kotlin.jvm.internal.i.e(str4, "actionName");
                            byte[] bArr = wy1.d.a;
                            try {
                                j = Long.parseLong(str4);
                            } catch (NumberFormatException unused) {
                                j = 0;
                            }
                            str4 = dateFormat.format(Long.valueOf(j));
                        }
                        spannableStringBuilder.insert(0, (CharSequence) str4);
                        Integer textColor = placeholder2.getTextColor();
                        if (placeholder2.isAction()) {
                            vp1.a aVar = new vp1.a(placeholder2);
                            if (textColor != null) {
                                aVar.a(textColor.intValue());
                            }
                            spannableStringBuilder.setSpan(aVar, 0, str4.length(), cVar2.d);
                        } else if (textColor != null) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(textColor.intValue()), 0, str4.length(), cVar2.d);
                        }
                        if (placeholder2.isBold) {
                            spannableStringBuilder.setSpan(new StyleSpan(1), 0, str4.length(), cVar2.d);
                        }
                        length = cVar2.b;
                    }
                    if (length > 0) {
                        spannableStringBuilder.insert(0, (CharSequence) kotlin.text.x.c0(length, str));
                    }
                    return spannableStringBuilder;
                }
                if (!IMLogKt.a()) {
                    MessageLog.w("PlaceholderHelper", "replace: placeholderSpecs is empty");
                    return str;
                }
            }
        } catch (Exception e) {
            if (!IMLogKt.a()) {
                MessageLog.e("PlaceholderHelper", e, new Object[]{""});
            }
        }
        return str;
    }
}
