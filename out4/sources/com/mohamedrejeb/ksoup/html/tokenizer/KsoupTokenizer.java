package com.mohamedrejeb.ksoup.html.tokenizer;

import com.mohamedrejeb.ksoup.html.parser.KsoupHtmlParser;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import nq1.d;
import nq1.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class KsoupTokenizer {

    @NotNull
    public final KsoupHtmlParser a;
    public final boolean b;

    @NotNull
    public State c;

    @NotNull
    public String d;
    public int e;
    public int f;
    public int g;

    @NotNull
    public State h;
    public boolean i;
    public final boolean j;
    public int k;

    @Nullable
    public byte[] l;
    public int m;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/mohamedrejeb/ksoup/html/tokenizer/KsoupTokenizer$CharCodes;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "Tab", "NewLine", "FormFeed", "CarriageReturn", "Space", "ExclamationMark", "Number", "Amp", "SingleQuote", "DoubleQuote", "Dash", "Slash", "Zero", "Nine", "Semi", "Lt", "Eq", "Gt", "QuestionMark", "UpperA", "LowerA", "UpperF", "LowerF", "UpperZ", "LowerZ", "LowerX", "OpeningSquareBracket", "htmlspannable_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum CharCodes {
        Tab(9),
        NewLine(10),
        FormFeed(12),
        CarriageReturn(13),
        Space(32),
        ExclamationMark(33),
        Number(35),
        Amp(38),
        SingleQuote(39),
        DoubleQuote(34),
        Dash(45),
        Slash(47),
        Zero(48),
        Nine(57),
        Semi(59),
        Lt(60),
        Eq(61),
        Gt(62),
        QuestionMark(63),
        UpperA(65),
        LowerA(97),
        UpperF(70),
        LowerF(102),
        UpperZ(90),
        LowerZ(122),
        LowerX(120),
        OpeningSquareBracket(91);

        private final int code;

        CharCodes(int i) {
            this.code = i;
        }

        public final int getCode() {
            return this.code;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/mohamedrejeb/ksoup/html/tokenizer/KsoupTokenizer$State;", "", "(Ljava/lang/String;I)V", "Text", "BeforeTagName", "InTagName", "InSelfClosingTag", "BeforeClosingTagName", "InClosingTagName", "AfterClosingTagName", "BeforeAttributeName", "InAttributeName", "AfterAttributeName", "BeforeAttributeValue", "InAttributeValueDq", "InAttributeValueSq", "InAttributeValueNq", "BeforeDeclaration", "InDeclaration", "InProcessingInstruction", "BeforeComment", "CDATASequence", "InSpecialComment", "InCommentLike", "BeforeSpecialS", "SpecialStartSequence", "InSpecialTag", "InEntity", "htmlspannable_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum State {
        Text,
        BeforeTagName,
        InTagName,
        InSelfClosingTag,
        BeforeClosingTagName,
        InClosingTagName,
        AfterClosingTagName,
        BeforeAttributeName,
        InAttributeName,
        AfterAttributeName,
        BeforeAttributeValue,
        InAttributeValueDq,
        InAttributeValueSq,
        InAttributeValueNq,
        BeforeDeclaration,
        InDeclaration,
        InProcessingInstruction,
        BeforeComment,
        CDATASequence,
        InSpecialComment,
        InCommentLike,
        BeforeSpecialS,
        SpecialStartSequence,
        InSpecialTag,
        InEntity
    }

    public static final class a {
        public static boolean a(int i) {
            if (i < CharCodes.LowerA.getCode() || i > CharCodes.LowerZ.getCode()) {
                return i >= CharCodes.UpperA.getCode() && i <= CharCodes.UpperZ.getCode();
            }
            return true;
        }

        public static boolean b(int i) {
            return i == CharCodes.Slash.getCode() || i == CharCodes.Gt.getCode() || c(i);
        }

        public static boolean c(int i) {
            return i == CharCodes.Space.getCode() || i == CharCodes.NewLine.getCode() || i == CharCodes.Tab.getCode() || i == CharCodes.FormFeed.getCode() || i == CharCodes.CarriageReturn.getCode();
        }
    }

    public static final class b {

        @NotNull
        public static final byte[] a = {67, 68, 65, 84, 65, 91};

        @NotNull
        public static final byte[] b = {93, 93, 62};

        @NotNull
        public static final byte[] c = {45, 45, 62};

        @NotNull
        public static final byte[] d = {60, 47, 115, 99, 114, 105, 112, 116};

        @NotNull
        public static final byte[] e = {60, 47, 115, 116, 121, 108, 101};

        @NotNull
        public static final byte[] f = {60, 47, 116, 105, 116, 108, 101};
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            iArr[State.Text.ordinal()] = 1;
            iArr[State.SpecialStartSequence.ordinal()] = 2;
            iArr[State.InSpecialTag.ordinal()] = 3;
            iArr[State.CDATASequence.ordinal()] = 4;
            iArr[State.InAttributeValueDq.ordinal()] = 5;
            iArr[State.InAttributeName.ordinal()] = 6;
            iArr[State.InCommentLike.ordinal()] = 7;
            iArr[State.InSpecialComment.ordinal()] = 8;
            iArr[State.BeforeAttributeName.ordinal()] = 9;
            iArr[State.InTagName.ordinal()] = 10;
            iArr[State.InClosingTagName.ordinal()] = 11;
            iArr[State.BeforeTagName.ordinal()] = 12;
            iArr[State.AfterAttributeName.ordinal()] = 13;
            iArr[State.InAttributeValueSq.ordinal()] = 14;
            iArr[State.BeforeAttributeValue.ordinal()] = 15;
            iArr[State.BeforeClosingTagName.ordinal()] = 16;
            iArr[State.AfterClosingTagName.ordinal()] = 17;
            iArr[State.BeforeSpecialS.ordinal()] = 18;
            iArr[State.InAttributeValueNq.ordinal()] = 19;
            iArr[State.InSelfClosingTag.ordinal()] = 20;
            iArr[State.InDeclaration.ordinal()] = 21;
            iArr[State.BeforeDeclaration.ordinal()] = 22;
            iArr[State.BeforeComment.ordinal()] = 23;
            iArr[State.InProcessingInstruction.ordinal()] = 24;
            iArr[State.InEntity.ordinal()] = 25;
            a = iArr;
        }
    }

    public KsoupTokenizer(@NotNull e eVar, @NotNull KsoupHtmlParser ksoupHtmlParser) {
        this.a = ksoupHtmlParser;
        this.b = eVar.a;
        State state = State.Text;
        this.c = state;
        this.d = "";
        this.h = state;
        this.j = true;
    }

    public final boolean a(int i) {
        while (true) {
            int i2 = this.f;
            int length = this.d.length();
            int i3 = this.k;
            if (i2 >= length + i3) {
                this.f = (this.d.length() + this.k) - 1;
                return false;
            }
            if (this.d.charAt(this.f - i3) == i) {
                return true;
            }
            this.f++;
        }
    }

    public final void b(int i, int i2) {
        boolean z;
        if (i != i2 && ((z = this.b) || !a(i2))) {
            if (z && i == CharCodes.Amp.getCode()) {
                c();
                return;
            }
            return;
        }
        int i3 = this.e;
        int i4 = this.f;
        KsoupHtmlParser ksoupHtmlParser = this.a;
        ksoupHtmlParser.g(i3, i4);
        this.e = -1;
        ksoupHtmlParser.h(i2 == CharCodes.DoubleQuote.getCode() ? KsoupHtmlParser.QuoteType.Double : KsoupHtmlParser.QuoteType.Single);
        this.c = State.BeforeAttributeName;
    }

    public final void c() {
        this.h = this.c;
        this.c = State.InEntity;
        this.g = this.f;
    }

    public final void d(int i) {
        if (i == CharCodes.Eq.getCode()) {
            this.c = State.BeforeAttributeValue;
            return;
        }
        int code = CharCodes.Slash.getCode();
        KsoupHtmlParser ksoupHtmlParser = this.a;
        if (i == code || i == CharCodes.Gt.getCode()) {
            ksoupHtmlParser.h(KsoupHtmlParser.QuoteType.NoValue);
            this.c = State.BeforeAttributeName;
            f(i);
        } else {
            if (a.c(i)) {
                return;
            }
            ksoupHtmlParser.h(KsoupHtmlParser.QuoteType.NoValue);
            this.c = State.InAttributeName;
            this.e = this.f;
        }
    }

    public final void e(int i) {
        CharCodes charCodes = CharCodes.Gt;
        if (i == charCodes.getCode() || a(charCodes.getCode())) {
            this.c = State.Text;
            this.e = this.f + 1;
        }
    }

    public final void f(int i) {
        if (i == CharCodes.Gt.getCode()) {
            this.a.l(this.f);
            if (this.i) {
                this.c = State.InSpecialTag;
                this.m = 0;
            } else {
                this.c = State.Text;
            }
            this.e = this.f + 1;
            return;
        }
        if (i == CharCodes.Slash.getCode()) {
            this.c = State.InSelfClosingTag;
        } else {
            if (a.c(i)) {
                return;
            }
            this.c = State.InAttributeName;
            this.e = this.f;
        }
    }

    public final void g(int i) {
        if (!a.c(i) && i != CharCodes.Gt.getCode()) {
            if (this.b && i == CharCodes.Amp.getCode()) {
                c();
                return;
            }
            return;
        }
        int i2 = this.e;
        int i3 = this.f;
        KsoupHtmlParser ksoupHtmlParser = this.a;
        ksoupHtmlParser.g(i2, i3);
        this.e = -1;
        ksoupHtmlParser.h(KsoupHtmlParser.QuoteType.Unquoted);
        this.c = State.BeforeAttributeName;
        f(i);
    }

    public final void h(int i) {
        if (i == CharCodes.Gt.getCode() || a.c(i)) {
            int i2 = this.e;
            int i3 = this.f;
            KsoupHtmlParser ksoupHtmlParser = this.a;
            String strE = ksoupHtmlParser.e(i2, i3);
            if (ksoupHtmlParser.b.b) {
                if (strE == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                strE = strE.toLowerCase(Locale.ROOT);
                i.e(strE, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
            }
            if (KsoupHtmlParser.q.contains(strE) && KsoupHtmlParser.r.contains(strE)) {
                ArrayList arrayList = ksoupHtmlParser.j;
                arrayList.remove(r.f(arrayList));
            }
            boolean zF = ksoupHtmlParser.f(strE);
            d dVar = ksoupHtmlParser.a;
            if (!zF) {
                ArrayList arrayList2 = ksoupHtmlParser.i;
                int iLastIndexOf = arrayList2.lastIndexOf(strE);
                if (iLastIndexOf != -1) {
                    int size = arrayList2.size() - iLastIndexOf;
                    while (true) {
                        int i4 = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        dVar.g((String) arrayList2.remove(r.f(arrayList2)), i4 != 0);
                        size = i4;
                    }
                } else if (i.a(strE, "p")) {
                    ksoupHtmlParser.b("p");
                    ksoupHtmlParser.a(true);
                }
            } else if (i.a(strE, "br")) {
                dVar.d("br");
                dVar.e("br", i0.e(), true);
                dVar.g("br", false);
            }
            ksoupHtmlParser.c = i3 + 1;
            this.e = -1;
            this.c = State.AfterClosingTagName;
            e(i);
        }
    }

    public final void i(int i) {
        CharCodes charCodes = CharCodes.Gt;
        if (i == charCodes.getCode() || a(charCodes.getCode())) {
            int i2 = this.e;
            int i3 = this.f;
            KsoupHtmlParser ksoupHtmlParser = this.a;
            String strE = ksoupHtmlParser.e(i2, i3);
            ksoupHtmlParser.a.f(ksoupHtmlParser.d(strE), strE);
            ksoupHtmlParser.c = i3 + 1;
            this.c = State.Text;
            this.e = this.f + 1;
        }
    }

    public final void j(int i) {
        if (a.b(i)) {
            int i2 = this.e;
            int i3 = this.f;
            KsoupHtmlParser ksoupHtmlParser = this.a;
            String strE = ksoupHtmlParser.e(i2, i3);
            if (ksoupHtmlParser.b.b) {
                if (strE == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                strE = strE.toLowerCase(Locale.ROOT);
                i.e(strE, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
            }
            ksoupHtmlParser.b(strE);
            this.e = -1;
            this.c = State.BeforeAttributeName;
            f(i);
        }
    }

    public final void k(int i) {
        boolean z;
        CharCodes charCodes = CharCodes.Lt;
        if (i != charCodes.getCode() && ((z = this.b) || !a(charCodes.getCode()))) {
            if (z && i == CharCodes.Amp.getCode()) {
                c();
                return;
            }
            return;
        }
        int i2 = this.f;
        int i3 = this.e;
        if (i2 > i3) {
            this.a.m(i3, i2);
        }
        this.c = State.BeforeTagName;
        this.e = this.f;
    }
}
