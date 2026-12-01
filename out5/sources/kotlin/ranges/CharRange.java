package kotlin.ranges;

import com.taobao.tao.log.TLogConstant;
import kotlin.Deprecated;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00038VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018¨\u0006 "}, d2 = {"Lkotlin/ranges/CharRange;", "Lkotlin/ranges/a;", "", "", "start", "endInclusive", "<init>", "(CC)V", "value", "", "contains", "(C)Z", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "getEndExclusive", "()Ljava/lang/Character;", "getEndExclusive$annotations", "()V", "endExclusive", "getStart", "getEndInclusive", "Companion", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CharRange extends a {

    @NotNull
    private static final CharRange EMPTY = new CharRange(1, 0);

    public CharRange(char c, char c2) {
        super(c, c2, 1);
    }

    @Deprecated(message = "Can throw an exception when it's impossible to represent the value with Char type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static /* synthetic */ void getEndExclusive$annotations() {
    }

    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Character) comparable).charValue());
    }

    @Override // kotlin.ranges.a
    public boolean equals(@Nullable Object other) {
        if (!(other instanceof CharRange)) {
            return false;
        }
        if (isEmpty() && ((CharRange) other).isEmpty()) {
            return true;
        }
        CharRange charRange = (CharRange) other;
        return getFirst() == charRange.getFirst() && getLast() == charRange.getLast();
    }

    @Override // kotlin.ranges.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return getLast() + (getFirst() * TLogConstant.CONTENT_FIELD_SEPARATOR);
    }

    @Override // kotlin.ranges.a
    public boolean isEmpty() {
        return i.h(getFirst(), getLast()) > 0;
    }

    @Override // kotlin.ranges.a
    @NotNull
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    public boolean contains(char value) {
        return i.h(getFirst(), value) <= 0 && i.h(value, getLast()) <= 0;
    }

    @NotNull
    /* JADX INFO: renamed from: getEndExclusive, reason: merged with bridge method [inline-methods] */
    public Character m53getEndExclusive() {
        if (getLast() != 65535) {
            return Character.valueOf((char) (getLast() + 1));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @NotNull
    /* JADX INFO: renamed from: getEndInclusive, reason: merged with bridge method [inline-methods] */
    public Character m54getEndInclusive() {
        return Character.valueOf(getLast());
    }

    @NotNull
    /* JADX INFO: renamed from: getStart, reason: merged with bridge method [inline-methods] */
    public Character m55getStart() {
        return Character.valueOf(getFirst());
    }
}
