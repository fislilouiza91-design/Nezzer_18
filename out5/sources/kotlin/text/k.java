package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.y;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements j {

    @NotNull
    public final Matcher a;

    @NotNull
    public final CharSequence b;

    @NotNull
    public final b c = new b();

    @Nullable
    public a d;

    public static final class a extends kotlin.collections.d<String> {
        public a() {
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // kotlin.collections.d, java.util.List
        public final Object get(int i) {
            String strGroup = k.this.a.group(i);
            return strGroup == null ? "" : strGroup;
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public final int getSize() {
            return k.this.a.groupCount() + 1;
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    public static final class b extends kotlin.collections.b<i> {
        public b() {
        }

        public final i c(int i) {
            k kVar = k.this;
            Matcher matcher = kVar.a;
            IntRange intRangeE = kotlin.ranges.h.e(matcher.start(i), matcher.end(i));
            if (intRangeE.getStart().intValue() < 0) {
                return null;
            }
            String strGroup = kVar.a.group(i);
            kotlin.jvm.internal.i.e(strGroup, "group(...)");
            return new i(strGroup, intRangeE);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof i) {
                return super.contains((i) obj);
            }
            return false;
        }

        @Override // kotlin.collections.b
        public final int getSize() {
            return k.this.a.groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable
        public final Iterator<i> iterator() {
            return new kotlin.sequences.x.a(kotlin.sequences.v.j(y.y(kotlin.collections.r.e(this)), new kv1.l() { // from class: kotlin.text.l
                @Override // kv1.l
                public final Object invoke(Object obj) {
                    return this.a.c(((Integer) obj).intValue());
                }
            }));
        }
    }

    public k(@NotNull Matcher matcher, @NotNull CharSequence charSequence) {
        this.a = matcher;
        this.b = charSequence;
    }

    @Override // kotlin.text.j
    @NotNull
    public final j.a a() {
        return new j.a(this);
    }

    @Override // kotlin.text.j
    @NotNull
    public final List<String> b() {
        if (this.d == null) {
            this.d = new a();
        }
        a aVar = this.d;
        kotlin.jvm.internal.i.c(aVar);
        return aVar;
    }

    @Override // kotlin.text.j
    @NotNull
    public final IntRange c() {
        Matcher matcher = this.a;
        return kotlin.ranges.h.e(matcher.start(), matcher.end());
    }

    @Override // kotlin.text.j
    @NotNull
    public final b d() {
        return this.c;
    }

    @Override // kotlin.text.j
    @NotNull
    public final String getValue() {
        String strGroup = this.a.group();
        kotlin.jvm.internal.i.e(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.j
    @Nullable
    public final k next() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.i.e(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new k(matcher2, charSequence);
        }
        return null;
    }
}
