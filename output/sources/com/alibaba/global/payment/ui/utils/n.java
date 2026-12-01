package com.alibaba.global.payment.ui.utils;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import com.alibaba.global.payment.ui.widgets.text.span.PaymentURLSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Comparator<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(b bVar, b bVar2) {
            b bVar3 = bVar;
            b bVar4 = bVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1273206579")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1273206579", new Object[]{this, bVar3, bVar4})).intValue();
            }
            bVar3.getClass();
            bVar4.getClass();
            return Integer.compare(0, 0);
        }
    }

    public static class b {
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f13474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13477d;
    }

    public static void a(Spannable spannable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319225667")) {
            Boolean bool = Boolean.FALSE;
            iSurgeon.surgeon$dispatch("319225667", new Object[]{spannable, bool, bool, bool, bool, Boolean.TRUE});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1537470184")) {
            Boolean bool2 = Boolean.FALSE;
            iSurgeon2.surgeon$dispatch("1537470184", new Object[]{spannable, bool2, bool2, bool2, bool2});
            return;
        }
        Object[] spans = spannable.getSpans(0, spannable.length(), Object.class);
        if (spans == null || spans.length == 0) {
            return;
        }
        for (Object obj : spans) {
            if (obj instanceof URLSpan) {
                boolean z12 = spannable instanceof SpannableStringBuilder;
                ArrayList<c> arrayList = new ArrayList(spans.length);
                for (Object obj2 : spans) {
                    c cVar = new c();
                    cVar.f13474a = obj2;
                    cVar.f13475b = spannable.getSpanStart(obj2);
                    cVar.f13476c = spannable.getSpanEnd(obj2);
                    cVar.f13477d = spannable.getSpanFlags(obj2);
                    arrayList.add(cVar);
                    if (!z12) {
                        spannable.removeSpan(obj2);
                    }
                }
                if (z12) {
                    ((SpannableStringBuilder) spannable).clearSpans();
                }
                for (c cVar2 : arrayList) {
                    Object paymentURLSpan = cVar2.f13474a;
                    if (paymentURLSpan instanceof URLSpan) {
                        paymentURLSpan = new PaymentURLSpan(((URLSpan) cVar2.f13474a).getURL(), false, false, false, false);
                    }
                    spannable.setSpan(paymentURLSpan, cVar2.f13475b, cVar2.f13476c, cVar2.f13477d);
                }
                return;
            }
        }
    }
}
