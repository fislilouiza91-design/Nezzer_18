package kotlin.ranges;

import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0016\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006!"}, d2 = {"Lkotlin/ranges/e;", "", "", "start", "endInclusive", "step", "<init>", "(JJJ)V", "Lkotlin/collections/e0;", "iterator", "()Lkotlin/collections/e0;", "", "isEmpty", "()Z", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "first", "J", "getFirst", "()J", "last", "getLast", "getStep", "Companion", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class e implements Iterable<Long>, lv1.a {
    private final long first;
    private final long last;
    private final long step;

    public e(long j12, long j13, long j14) {
        if (j14 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j14 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = j12;
        if (j14 > 0) {
            if (j12 < j13) {
                long j15 = j13 % j14;
                long j16 = j12 % j14;
                long j17 = ((j15 < 0 ? j15 + j14 : j15) - (j16 < 0 ? j16 + j14 : j16)) % j14;
                j13 -= j17 < 0 ? j17 + j14 : j17;
            }
        } else {
            if (j14 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (j12 > j13) {
                long j18 = -j14;
                long j19 = j12 % j18;
                long j22 = j13 % j18;
                long j23 = ((j19 < 0 ? j19 + j18 : j19) - (j22 < 0 ? j22 + j18 : j22)) % j18;
                j13 += j23 < 0 ? j23 + j18 : j23;
            }
        }
        this.last = j13;
        this.step = j14;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof e)) {
            return false;
        }
        if (isEmpty() && ((e) other).isEmpty()) {
            return true;
        }
        e eVar = (e) other;
        return this.first == eVar.first && this.last == eVar.last && this.step == eVar.step;
    }

    public final long getFirst() {
        return this.first;
    }

    public final long getLast() {
        return this.last;
    }

    public final long getStep() {
        return this.step;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j12 = 31;
        long j13 = this.first;
        long j14 = this.last;
        long j15 = (((j13 ^ (j13 >>> 32)) * j12) + (j14 ^ (j14 >>> 32))) * j12;
        long j16 = this.step;
        return (int) (j15 + (j16 ^ (j16 >>> 32)));
    }

    public boolean isEmpty() {
        long j12 = this.step;
        long j13 = this.first;
        long j14 = this.last;
        if (j12 > 0) {
            return j13 > j14;
        }
        return j13 < j14;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j12;
        if (this.step > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.first);
            sb2.append("..");
            sb2.append(this.last);
            sb2.append(" step ");
            j12 = this.step;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.first);
            sb2.append(" downTo ");
            sb2.append(this.last);
            sb2.append(" step ");
            j12 = -this.step;
        }
        sb2.append(j12);
        return sb2.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Long> iterator() {
        return new f(this.first, this.last, this.step);
    }
}
