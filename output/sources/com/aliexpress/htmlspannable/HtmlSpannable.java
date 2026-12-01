package com.aliexpress.htmlspannable;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.TabBeanV2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.htmlspannable.parser.href.HRefTagHandler;
import com.aliexpress.htmlspannable.parser.img.BetterImageSpan;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.mohamedrejeb.ksoup.html.parser.KsoupHtmlParser;
import com.mohamedrejeb.ksoup.html.tokenizer.KsoupTokenizer;
import ih0.c;
import ih0.e;
import ih0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.collections.i0;
import kotlin.collections.m0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import kv1.q;
import nq1.b;
import nq1.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class HtmlSpannable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HtmlSpannable f27827a = new HtmlSpannable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f27828b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, CharSequence> f27829c = new ConcurrentHashMap<>();

    public static final Map a(HtmlSpannable htmlSpannable, Map map) {
        Object objM197constructorimpl;
        htmlSpannable.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106818945")) {
            return (Map) iSurgeon.surgeon$dispatch("2106818945", new Object[]{htmlSpannable, map});
        }
        String str = (String) map.get("style");
        if (str == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = f27828b;
        Map linkedHashMap2 = (Map) linkedHashMap.get(str);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            try {
                for (String str2 : w.N(str, new char[]{';'})) {
                    int iB = w.B(str2, ':', 0, 6);
                    if (iB > 0 && iB < str2.length() - 1) {
                        String strSubstring = str2.substring(0, iB);
                        i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        String string = w.X(strSubstring).toString();
                        String strSubstring2 = str2.substring(iB + 1);
                        i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                        String string2 = w.X(strSubstring2).toString();
                        if (string.length() > 0 && string2.length() > 0) {
                            linkedHashMap2.put(string, string2);
                        }
                    }
                }
                if (linkedHashMap.size() >= 50) {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    for (int i12 = 0; i12 < 25; i12++) {
                        if (it.hasNext()) {
                            it.next();
                            it.remove();
                        }
                    }
                }
                linkedHashMap.put(str, linkedHashMap2);
                objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            Result.m200exceptionOrNullimpl(objM197constructorimpl);
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Code duplicated, block: B:222:0x053c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0544 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0546  */
    /* JADX WARN: Code duplicated, block: B:226:0x054c  */
    /* JADX WARN: Code duplicated, block: B:231:0x055c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0568  */
    /* JADX WARN: Code duplicated, block: B:234:0x056c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0574  */
    /* JADX WARN: Code duplicated, block: B:237:0x0576  */
    /* JADX WARN: Code duplicated, block: B:32:0x0135  */
    /* JADX WARN: Code duplicated, block: B:405:0x05b8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$1] */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$2] */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$3] */
    public final void b(final SpannableStringBuilder spannableStringBuilder, final Map map, String chunk) {
        boolean z12;
        KsoupHtmlParser ksoupHtmlParser;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427001491")) {
            iSurgeon.surgeon$dispatch("-427001491", new Object[]{this, map, spannableStringBuilder, chunk});
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        d.a aVar = new d.a();
        aVar.f63241a = d.b.f63242a;
        aVar.f63241a = new b(aVar, new q<String, Map<String, ? extends String>, Boolean, l>() { // from class: com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kv1.q
            public /* bridge */ /* synthetic */ l invoke(String str, Map<String, ? extends String> map2, Boolean bool) {
                invoke(str, (Map<String, String>) map2, bool.booleanValue());
                return l.f58020a;
            }

            public final void invoke(@NotNull String name, @NotNull Map<String, String> attributes, boolean z14) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1729390771")) {
                    iSurgeon2.surgeon$dispatch("1729390771", new Object[]{this, name, attributes, Boolean.valueOf(z14)});
                    return;
                }
                i.f(name, "name");
                i.f(attributes, "attributes");
                Map<String, String> mapA = attributes.containsKey("style") ? HtmlSpannable.a(HtmlSpannable.f27827a, attributes) : i0.e();
                c cVar = map.get(name);
                List<e> listA = cVar == null ? null : cVar.a(attributes, mapA, spannableStringBuilder);
                if (listA == null) {
                    listA = EmptyList.INSTANCE;
                }
                arrayList.add(new f(name, spannableStringBuilder.length(), listA));
            }
        });
        aVar.f63241a = new nq1.a(aVar, new p<String, Boolean, l>() { // from class: com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ l mo0invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return l.f58020a;
            }

            public final void invoke(@NotNull String name, boolean z14) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2113770799")) {
                    iSurgeon2.surgeon$dispatch("-2113770799", new Object[]{this, name, Boolean.valueOf(z14)});
                    return;
                }
                i.f(name, "name");
                if (arrayList.isEmpty()) {
                    i.l(name, "onCloseTag: No matching open tag for ");
                    return;
                }
                List<f> list = arrayList;
                f fVarRemove = list.remove(list.size() - 1);
                if (!i.a(fVarRemove.c(), name)) {
                    fVarRemove.c();
                    return;
                }
                if (i.a(fVarRemove.c(), TabBeanV2.TYPE_IMAGE)) {
                    spannableStringBuilder.append((CharSequence) "￼");
                }
                arrayList2.add(new ih0.d(fVarRemove.b(), spannableStringBuilder.length(), fVarRemove.c(), fVarRemove.a()));
            }
        });
        nq1.c cVar = new nq1.c(aVar, new kv1.l<String, l>() { // from class: com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(String str) {
                invoke2(str);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1580892158")) {
                    iSurgeon2.surgeon$dispatch("-1580892158", new Object[]{this, text});
                } else {
                    i.f(text, "text");
                    spannableStringBuilder.append((CharSequence) text);
                }
            }
        });
        aVar.f63241a = cVar;
        i.l(Integer.valueOf(arrayList.size()), "onEndDocument: stack size is ");
        KsoupHtmlParser ksoupHtmlParser2 = new KsoupHtmlParser(cVar);
        i.f(chunk, "chunk");
        boolean z14 = ksoupHtmlParser2.f48622m;
        byte[] bArr = KsoupTokenizer.b.f48639b;
        KsoupTokenizer ksoupTokenizer = ksoupHtmlParser2.f48623n;
        if (z14) {
            cVar.onError(new Exception(".write() after done!"));
        } else {
            ksoupHtmlParser2.f48620k.add(chunk);
            if (ksoupTokenizer.f48634j) {
                ksoupTokenizer.f48635k = ksoupTokenizer.f48628d.length() + ksoupTokenizer.f48635k;
                ksoupTokenizer.f48628d = chunk;
                while (true) {
                    int i18 = ksoupTokenizer.f48630f;
                    int length = ksoupTokenizer.f48628d.length();
                    int i19 = ksoupTokenizer.f48635k;
                    int i22 = length + i19;
                    z12 = ksoupTokenizer.f48634j;
                    ksoupHtmlParser = ksoupTokenizer.f48625a;
                    if (i18 < i22 && z12) {
                        char cCharAt = ksoupTokenizer.f48628d.charAt(ksoupTokenizer.f48630f - i19);
                        int i23 = KsoupTokenizer.c.f48644a[ksoupTokenizer.f48627c.ordinal()];
                        byte[] bArr2 = KsoupTokenizer.b.f48643f;
                        byte[] bArr3 = KsoupTokenizer.b.f48641d;
                        nq1.e eVar = ksoupHtmlParser.f48611b;
                        d dVar = ksoupHtmlParser.f48610a;
                        switch (i23) {
                            case 1:
                                ksoupTokenizer.k(cCharAt);
                                break;
                            case 2:
                                byte[] bArr4 = ksoupTokenizer.f48636l;
                                if (bArr4 != null) {
                                    int i24 = ksoupTokenizer.f48637m;
                                    boolean z15 = i24 == bArr4.length;
                                    if (z15 ? KsoupTokenizer.a.b(cCharAt) : (cCharAt | ' ') == (bArr4[i24] & Draft_75.END_OF_FRAME)) {
                                        i14 = 0;
                                        if (!z15) {
                                            ksoupTokenizer.f48637m++;
                                        }
                                    } else {
                                        i14 = 0;
                                        ksoupTokenizer.f48633i = false;
                                    }
                                    ksoupTokenizer.f48637m = i14;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InTagName;
                                    ksoupTokenizer.j(cCharAt);
                                    break;
                                }
                                break;
                            case 3:
                                byte[] bArr5 = ksoupTokenizer.f48636l;
                                if (bArr5 != null) {
                                    if (ksoupTokenizer.f48637m != bArr5.length) {
                                        i15 = cCharAt | ' ';
                                        i16 = ksoupTokenizer.f48637m;
                                        if (i15 == (bArr5[i16] & Draft_75.END_OF_FRAME)) {
                                            ksoupTokenizer.f48637m = i16 + 1;
                                        } else if (i16 == 0) {
                                            if (cCharAt == KsoupTokenizer.CharCodes.Lt.getCode()) {
                                                i17 = 1;
                                            } else {
                                                i17 = 0;
                                            }
                                            ksoupTokenizer.f48637m = i17;
                                        } else if (bArr5.equals(bArr2)) {
                                            if (ksoupTokenizer.a(KsoupTokenizer.CharCodes.Lt.getCode())) {
                                                ksoupTokenizer.f48637m = 1;
                                            }
                                        } else if (ksoupTokenizer.f48626b && cCharAt == KsoupTokenizer.CharCodes.Amp.getCode()) {
                                            ksoupTokenizer.c();
                                        }
                                    } else if (cCharAt == KsoupTokenizer.CharCodes.Gt.getCode() || KsoupTokenizer.a.c(cCharAt)) {
                                        int i25 = ksoupTokenizer.f48630f;
                                        int length2 = i25 - bArr5.length;
                                        int i26 = ksoupTokenizer.f48629e;
                                        if (i26 < length2) {
                                            ksoupTokenizer.f48630f = length2;
                                            ksoupHtmlParser.m(i26, length2);
                                            ksoupTokenizer.f48630f = i25;
                                        }
                                        ksoupTokenizer.f48633i = false;
                                        ksoupTokenizer.f48629e = length2 + 2;
                                        ksoupTokenizer.h(cCharAt);
                                    } else {
                                        ksoupTokenizer.f48637m = 0;
                                        i15 = cCharAt | ' ';
                                        i16 = ksoupTokenizer.f48637m;
                                        if (i15 == (bArr5[i16] & Draft_75.END_OF_FRAME)) {
                                            ksoupTokenizer.f48637m = i16 + 1;
                                        } else if (i16 == 0) {
                                            if (cCharAt == KsoupTokenizer.CharCodes.Lt.getCode()) {
                                                i17 = 1;
                                            } else {
                                                i17 = 0;
                                            }
                                            ksoupTokenizer.f48637m = i17;
                                        } else if (bArr5.equals(bArr2)) {
                                            if (ksoupTokenizer.a(KsoupTokenizer.CharCodes.Lt.getCode())) {
                                                ksoupTokenizer.f48637m = 1;
                                            }
                                        } else if (ksoupTokenizer.f48626b) {
                                        }
                                    }
                                }
                                break;
                            case 4:
                                byte[] bArr6 = KsoupTokenizer.b.f48638a;
                                int i27 = ksoupTokenizer.f48637m;
                                if (cCharAt != (bArr6[i27] & Draft_75.END_OF_FRAME)) {
                                    ksoupTokenizer.f48637m = 0;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InDeclaration;
                                    ksoupTokenizer.i(cCharAt);
                                } else {
                                    int i28 = i27 + 1;
                                    ksoupTokenizer.f48637m = i28;
                                    if (i28 == 6) {
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.InCommentLike;
                                        ksoupTokenizer.f48636l = bArr;
                                        ksoupTokenizer.f48637m = 0;
                                        ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                    }
                                }
                                break;
                            case 5:
                                ksoupTokenizer.b(cCharAt, KsoupTokenizer.CharCodes.DoubleQuote.getCode());
                                break;
                            case 6:
                                if (cCharAt == KsoupTokenizer.CharCodes.Eq.getCode() || KsoupTokenizer.a.b(cCharAt)) {
                                    int i29 = ksoupTokenizer.f48629e;
                                    int i32 = ksoupTokenizer.f48630f;
                                    ksoupHtmlParser.f48612c = i29;
                                    String strE = ksoupHtmlParser.e(i29, i32);
                                    if (eVar.f63246c) {
                                        if (strE == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                        }
                                        strE = strE.toLowerCase(Locale.ROOT);
                                        i.e(strE, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                                    }
                                    ksoupHtmlParser.f48615f = strE;
                                    ksoupTokenizer.f48629e = -1;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.AfterAttributeName;
                                    ksoupTokenizer.d(cCharAt);
                                }
                                break;
                            case 7:
                                byte[] bArr7 = ksoupTokenizer.f48636l;
                                if (bArr7 != null) {
                                    int i33 = ksoupTokenizer.f48637m;
                                    if (cCharAt == (bArr7[i33] & Draft_75.END_OF_FRAME)) {
                                        int i34 = i33 + 1;
                                        ksoupTokenizer.f48637m = i34;
                                        if (i34 == bArr7.length) {
                                            if (bArr7.equals(bArr)) {
                                                ksoupHtmlParser.j(ksoupTokenizer.f48629e, ksoupTokenizer.f48630f, 2);
                                            } else {
                                                ksoupHtmlParser.k(ksoupTokenizer.f48629e, ksoupTokenizer.f48630f, 2);
                                            }
                                            ksoupTokenizer.f48637m = 0;
                                            ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                            ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                        }
                                    } else if (i33 != 0) {
                                        if (cCharAt != (bArr7[i33 - 1] & Draft_75.END_OF_FRAME)) {
                                            ksoupTokenizer.f48637m = 0;
                                        }
                                    } else if (ksoupTokenizer.a(bArr7[0] & Draft_75.END_OF_FRAME)) {
                                        ksoupTokenizer.f48637m = 1;
                                    }
                                }
                                break;
                            case 8:
                                byte[] bArr8 = ksoupTokenizer.f48636l;
                                if (bArr8 != null) {
                                    if (cCharAt != KsoupTokenizer.CharCodes.Gt.getCode()) {
                                        if (cCharAt != (bArr8[ksoupTokenizer.f48637m] & Draft_75.END_OF_FRAME)) {
                                            ksoupTokenizer.f48627c = KsoupTokenizer.State.InTagName;
                                            ksoupTokenizer.j(cCharAt);
                                        }
                                    } else if (ksoupTokenizer.f48637m == bArr8.length - 1) {
                                        ksoupHtmlParser.k(ksoupTokenizer.f48629e, (ksoupTokenizer.f48630f - bArr8.length) + 1, 3);
                                        ksoupTokenizer.f48629e = -1;
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                    }
                                }
                                break;
                            case 9:
                                ksoupTokenizer.f(cCharAt);
                                break;
                            case 10:
                                ksoupTokenizer.j(cCharAt);
                                break;
                            case 11:
                                ksoupTokenizer.h(cCharAt);
                                break;
                            case 12:
                                if (cCharAt == KsoupTokenizer.CharCodes.ExclamationMark.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.BeforeDeclaration;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                } else if (cCharAt == KsoupTokenizer.CharCodes.QuestionMark.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InProcessingInstruction;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                } else if (KsoupTokenizer.a.a(cCharAt)) {
                                    int i35 = cCharAt | ' ';
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f;
                                    if (i35 != (bArr2[2] & Draft_75.END_OF_FRAME)) {
                                        ksoupTokenizer.f48627c = i35 == (bArr3[2] & Draft_75.END_OF_FRAME) ? KsoupTokenizer.State.BeforeSpecialS : KsoupTokenizer.State.InTagName;
                                    } else {
                                        ksoupTokenizer.f48633i = true;
                                        ksoupTokenizer.f48636l = bArr2;
                                        ksoupTokenizer.f48637m = 3;
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.SpecialStartSequence;
                                    }
                                } else if (cCharAt != KsoupTokenizer.CharCodes.Slash.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                    ksoupTokenizer.k(cCharAt);
                                } else {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.BeforeClosingTagName;
                                }
                                break;
                            case 13:
                                ksoupTokenizer.d(cCharAt);
                                break;
                            case 14:
                                ksoupTokenizer.b(cCharAt, KsoupTokenizer.CharCodes.SingleQuote.getCode());
                                break;
                            case 15:
                                if (cCharAt == KsoupTokenizer.CharCodes.DoubleQuote.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InAttributeValueDq;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                } else if (cCharAt == KsoupTokenizer.CharCodes.SingleQuote.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InAttributeValueSq;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                } else if (!KsoupTokenizer.a.c(cCharAt)) {
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InAttributeValueNq;
                                    ksoupTokenizer.g(cCharAt);
                                }
                                break;
                            case 16:
                                if (!KsoupTokenizer.a.c(cCharAt)) {
                                    if (cCharAt != KsoupTokenizer.CharCodes.Gt.getCode()) {
                                        ksoupTokenizer.f48627c = KsoupTokenizer.a.a(cCharAt) ? KsoupTokenizer.State.InClosingTagName : KsoupTokenizer.State.InSpecialComment;
                                        ksoupTokenizer.f48629e = ksoupTokenizer.f48630f;
                                    } else {
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                    }
                                }
                                break;
                            case 17:
                                ksoupTokenizer.e(cCharAt);
                                break;
                            case 18:
                                int i36 = cCharAt | ' ';
                                if (i36 != (bArr3[3] & Draft_75.END_OF_FRAME)) {
                                    byte[] bArr9 = KsoupTokenizer.b.f48642e;
                                    if (i36 != (bArr9[3] & Draft_75.END_OF_FRAME)) {
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.InTagName;
                                        ksoupTokenizer.j(cCharAt);
                                    } else {
                                        ksoupTokenizer.f48633i = true;
                                        ksoupTokenizer.f48636l = bArr9;
                                        ksoupTokenizer.f48637m = 4;
                                        ksoupTokenizer.f48627c = KsoupTokenizer.State.SpecialStartSequence;
                                    }
                                } else {
                                    ksoupTokenizer.f48633i = true;
                                    ksoupTokenizer.f48636l = bArr3;
                                    ksoupTokenizer.f48637m = 4;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.SpecialStartSequence;
                                }
                                break;
                            case 19:
                                ksoupTokenizer.g(cCharAt);
                                break;
                            case 20:
                                if (cCharAt == KsoupTokenizer.CharCodes.Gt.getCode()) {
                                    int i37 = ksoupTokenizer.f48630f;
                                    eVar.getClass();
                                    if (i.a(y.Q(ksoupHtmlParser.f48619j), Boolean.TRUE)) {
                                        z13 = false;
                                        ksoupHtmlParser.a(false);
                                        ksoupHtmlParser.f48612c = i37 + 1;
                                    } else {
                                        z13 = false;
                                        ksoupHtmlParser.l(i37);
                                    }
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                    ksoupTokenizer.f48633i = z13;
                                } else if (!KsoupTokenizer.a.c(cCharAt)) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.BeforeAttributeName;
                                    ksoupTokenizer.f(cCharAt);
                                }
                                break;
                            case 21:
                                ksoupTokenizer.i(cCharAt);
                                break;
                            case 22:
                                if (cCharAt != KsoupTokenizer.CharCodes.OpeningSquareBracket.getCode()) {
                                    ksoupTokenizer.f48627c = cCharAt == KsoupTokenizer.CharCodes.Dash.getCode() ? KsoupTokenizer.State.BeforeComment : KsoupTokenizer.State.InDeclaration;
                                } else {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.CDATASequence;
                                    ksoupTokenizer.f48637m = 0;
                                }
                                break;
                            case 23:
                                if (cCharAt != KsoupTokenizer.CharCodes.Dash.getCode()) {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InDeclaration;
                                } else {
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.InCommentLike;
                                    ksoupTokenizer.f48636l = KsoupTokenizer.b.f48640c;
                                    ksoupTokenizer.f48637m = 2;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                }
                                break;
                            case 24:
                                KsoupTokenizer.CharCodes charCodes = KsoupTokenizer.CharCodes.Gt;
                                if (cCharAt == charCodes.getCode() || ksoupTokenizer.a(charCodes.getCode())) {
                                    int i38 = ksoupTokenizer.f48629e;
                                    int i39 = ksoupTokenizer.f48630f;
                                    String strE2 = ksoupHtmlParser.e(i38, i39);
                                    dVar.f(ksoupHtmlParser.d(strE2), strE2);
                                    ksoupHtmlParser.f48612c = i39 + 1;
                                    ksoupTokenizer.f48627c = KsoupTokenizer.State.Text;
                                    ksoupTokenizer.f48629e = ksoupTokenizer.f48630f + 1;
                                }
                                break;
                            case 25:
                                if (cCharAt == KsoupTokenizer.CharCodes.Semi.getCode()) {
                                    lq1.a aVar2 = lq1.c.f61349a;
                                    String str = ksoupTokenizer.f48628d;
                                    int i42 = ksoupTokenizer.f48631g;
                                    int i43 = ksoupTokenizer.f48630f + 1;
                                    if (str == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                    }
                                    String strSubstring = str.substring(i42, i43);
                                    i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    lq1.a aVar3 = lq1.c.f61349a;
                                    aVar3.getClass();
                                    StringBuilder sb2 = new StringBuilder(strSubstring.length() * 2);
                                    int length3 = strSubstring.length();
                                    int i44 = 0;
                                    while (i44 < length3) {
                                        int iA = aVar3.a(i44, strSubstring, sb2);
                                        if (iA == 0) {
                                            char cCharAt2 = strSubstring.charAt(i44);
                                            sb2.append(cCharAt2);
                                            int i45 = i44 + 1;
                                            if (!Character.isHighSurrogate(cCharAt2) || i45 >= length3) {
                                                i44 = i45;
                                            } else {
                                                char cCharAt3 = strSubstring.charAt(i45);
                                                if (Character.isLowSurrogate(cCharAt3)) {
                                                    sb2.append(cCharAt3);
                                                    i44 += 2;
                                                } else {
                                                    i44 = i45;
                                                }
                                            }
                                        } else if (iA > 0) {
                                            int i46 = 0;
                                            do {
                                                i46++;
                                                i44++;
                                            } while (i46 < iA);
                                        }
                                    }
                                    String string = sb2.toString();
                                    i.e(string, "stringBuilder.toString()");
                                    ksoupTokenizer.f48627c = ksoupTokenizer.f48632h;
                                    if (string.length() == 0) {
                                        ksoupTokenizer.f48630f = ksoupTokenizer.f48631g;
                                    } else {
                                        if (string.length() == 0) {
                                            throw new NoSuchElementException("Char sequence is empty.");
                                        }
                                        char cCharAt4 = string.charAt(0);
                                        int i47 = ksoupTokenizer.f48630f + 1;
                                        int i48 = ksoupTokenizer.f48631g;
                                        int i49 = i47 - i48;
                                        KsoupTokenizer.State state = ksoupTokenizer.f48632h;
                                        if (state == KsoupTokenizer.State.Text || state == KsoupTokenizer.State.InSpecialTag) {
                                            int i51 = ksoupTokenizer.f48629e;
                                            if (i51 < i48) {
                                                ksoupHtmlParser.m(i51, i48);
                                            }
                                            int i52 = ksoupTokenizer.f48631g + i49;
                                            ksoupTokenizer.f48629e = i52;
                                            ksoupTokenizer.f48630f = i52 - 1;
                                            dVar.c(String.valueOf(cCharAt4));
                                            ksoupHtmlParser.f48612c = i52;
                                        } else {
                                            int i53 = ksoupTokenizer.f48629e;
                                            if (i53 < i48) {
                                                ksoupHtmlParser.g(i53, i48);
                                            }
                                            int i54 = ksoupTokenizer.f48631g + i49;
                                            ksoupTokenizer.f48629e = i54;
                                            ksoupTokenizer.f48630f = i54 - 1;
                                            ksoupHtmlParser.i(cCharAt4);
                                        }
                                    }
                                }
                                if ((ksoupTokenizer.f48630f + 1) - ksoupTokenizer.f48631g > 33 || (!KsoupTokenizer.a.a(cCharAt) && ((cCharAt < KsoupTokenizer.CharCodes.Zero.getCode() || cCharAt > KsoupTokenizer.CharCodes.Nine.getCode()) && cCharAt != KsoupTokenizer.CharCodes.Semi.getCode()))) {
                                    ksoupTokenizer.f48627c = ksoupTokenizer.f48632h;
                                    ksoupTokenizer.f48630f = ksoupTokenizer.f48631g;
                                }
                                break;
                        }
                        ksoupTokenizer.f48630f++;
                    }
                }
                if (z12 && (i12 = ksoupTokenizer.f48629e) != (i13 = ksoupTokenizer.f48630f)) {
                    KsoupTokenizer.State state2 = ksoupTokenizer.f48627c;
                    if (state2 == KsoupTokenizer.State.Text || (state2 == KsoupTokenizer.State.InSpecialTag && ksoupTokenizer.f48637m == 0)) {
                        ksoupHtmlParser.m(i12, i13);
                        ksoupTokenizer.f48629e = ksoupTokenizer.f48630f;
                    } else if (state2 == KsoupTokenizer.State.InAttributeValueDq || state2 == KsoupTokenizer.State.InAttributeValueSq || state2 == KsoupTokenizer.State.InAttributeValueNq) {
                        ksoupHtmlParser.g(i12, i13);
                        ksoupTokenizer.f48629e = ksoupTokenizer.f48630f;
                    }
                }
            }
        }
        if (ksoupHtmlParser2.f48622m) {
            ksoupHtmlParser2.f48610a.onError(new Exception(".end() after done!"));
        } else {
            ksoupHtmlParser2.f48622m = true;
            if (ksoupTokenizer.f48634j) {
                if (ksoupTokenizer.f48627c == KsoupTokenizer.State.InEntity) {
                    ksoupTokenizer.f48627c = ksoupTokenizer.f48632h;
                }
                int length4 = ksoupTokenizer.f48628d.length() + ksoupTokenizer.f48635k;
                int i55 = ksoupTokenizer.f48629e;
                KsoupHtmlParser ksoupHtmlParser3 = ksoupTokenizer.f48625a;
                if (i55 < length4) {
                    KsoupTokenizer.State state3 = ksoupTokenizer.f48627c;
                    if (state3 == KsoupTokenizer.State.InCommentLike) {
                        byte[] bArr10 = ksoupTokenizer.f48636l;
                        if (bArr10 == null ? false : bArr10.equals(bArr)) {
                            ksoupHtmlParser3.j(ksoupTokenizer.f48629e, length4, 0);
                        } else {
                            ksoupHtmlParser3.k(ksoupTokenizer.f48629e, length4, 0);
                        }
                    } else if (state3 != KsoupTokenizer.State.InTagName && state3 != KsoupTokenizer.State.BeforeAttributeName && state3 != KsoupTokenizer.State.BeforeAttributeValue && state3 != KsoupTokenizer.State.AfterAttributeName && state3 != KsoupTokenizer.State.InAttributeName && state3 != KsoupTokenizer.State.InAttributeValueSq && state3 != KsoupTokenizer.State.InAttributeValueDq && state3 != KsoupTokenizer.State.InAttributeValueNq && state3 != KsoupTokenizer.State.InClosingTagName && state3 != KsoupTokenizer.State.InSelfClosingTag) {
                        ksoupHtmlParser3.m(i55, length4);
                    }
                }
                ArrayList arrayList3 = ksoupHtmlParser3.f48618i;
                Iterator<Integer> it = r.e(arrayList3).iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    d dVar2 = ksoupHtmlParser3.f48610a;
                    if (zHasNext) {
                        dVar2.g((String) arrayList3.get(r.f(arrayList3) - ((d0) it).c()), true);
                    } else {
                        dVar2.onEnd();
                    }
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1856430625")) {
            iSurgeon2.surgeon$dispatch("-1856430625", new Object[]{this, map, spannableStringBuilder, arrayList2});
            return;
        }
        Iterator it2 = new m0(arrayList2).iterator();
        while (true) {
            ListIterator<T> listIterator = ((m0.a) it2).f57939a;
            if (!listIterator.hasPrevious()) {
                return;
            }
            ih0.d dVar3 = (ih0.d) listIterator.previous();
            c cVar2 = (c) map.get(dVar3.d());
            if (cVar2 != null) {
                cVar2.b(spannableStringBuilder, dVar3.b(), dVar3.c(), dVar3.a());
            } else {
                i.l(dVar3.d(), "No handler found for tag: ");
            }
        }
    }

    public final Map<String, c> c(TextView textView, Context context, mh0.c cVar, mh0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293102155")) {
            return (Map) iSurgeon.surgeon$dispatch("-1293102155", new Object[]{this, textView, context, cVar, dVar});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("br", new jh0.a());
        linkedHashMap.put("font", new kh0.a());
        linkedHashMap.put("a", new HRefTagHandler());
        linkedHashMap.put("span", new nh0.d());
        linkedHashMap.put("strong", new oh0.c(context));
        if (textView != null) {
            linkedHashMap.put(TabBeanV2.TYPE_IMAGE, new mh0.f(textView, cVar, dVar));
        }
        return linkedHashMap;
    }

    @NotNull
    public final CharSequence d(@Nullable TextView textView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989316599")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("989316599", new Object[]{this, str, textView});
        }
        Context context = textView == null ? null : textView.getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1515336875") ? (CharSequence) iSurgeon2.surgeon$dispatch("-1515336875", new Object[]{this, str, textView, context}) : f(str, textView, context, null, null);
    }

    @NotNull
    public final CharSequence e(@Nullable String str, @Nullable TextView textView, @Nullable Context context, @Nullable mh0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1833388626") ? (CharSequence) iSurgeon.surgeon$dispatch("1833388626", new Object[]{this, str, textView, context, cVar}) : f(str, textView, context, cVar, null);
    }

    @NotNull
    public final CharSequence f(@Nullable String str, @Nullable TextView textView, @Nullable Context context, @Nullable mh0.c cVar, @Nullable mh0.d dVar) {
        Object objM197constructorimpl;
        CharSequence charSequenceFromHtml;
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378586625")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1378586625", new Object[]{this, str, textView, context, cVar, dVar});
        }
        if (str == null || w.E(str)) {
            return "";
        }
        ConcurrentHashMap<String, CharSequence> concurrentHashMap = f27829c;
        CharSequence charSequence = concurrentHashMap.get(str);
        if (charSequence != null) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            b(spannableStringBuilder, c(textView, context, cVar, dVar), str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1728319389")) {
                length = ((Integer) iSurgeon2.surgeon$dispatch("1728319389", new Object[]{this, spannableStringBuilder})).intValue();
            } else {
                length = spannableStringBuilder.length() == 0 ? 0 : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), BetterImageSpan.class).length;
            }
            if (length == 0) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "328077491")) {
                    iSurgeon3.surgeon$dispatch("328077491", new Object[]{this, str, spannableStringBuilder});
                } else {
                    concurrentHashMap.put(str, spannableStringBuilder);
                    while (concurrentHashMap.size() > 50) {
                        Set<String> setKeySet = concurrentHashMap.keySet();
                        i.e(setKeySet, "htmlParseCache.keys");
                        concurrentHashMap.remove(y.F(setKeySet));
                    }
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        if (Result.m200exceptionOrNullimpl(objM197constructorimpl) == null) {
            return new SpannableStringBuilder(spannableStringBuilder);
        }
        HtmlSpannable htmlSpannable = f27827a;
        htmlSpannable.getClass();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "7020837")) {
            charSequenceFromHtml = (CharSequence) iSurgeon4.surgeon$dispatch("7020837", new Object[]{htmlSpannable, textView, str});
        } else {
            i.l(str, "html parse fallback: ");
            charSequenceFromHtml = textView == null ? Html.fromHtml(str) : Html.fromHtml(str, new mh0.a(textView), null);
        }
        return charSequenceFromHtml == null ? "" : charSequenceFromHtml;
    }
}
