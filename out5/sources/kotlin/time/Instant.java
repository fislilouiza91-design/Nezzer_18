package kotlin.time;

import com.taobao.powermsg.common.protocol.MsgSubType;
import com.uc.webview.base.cyclone.Errno;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "2.1")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001(B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u001f¨\u0006)"}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "", "writeReplace", "()Ljava/lang/Object;", "toEpochMilliseconds", "()J", "Lkotlin/time/b;", "duration", "plus-LRDsOJo", "(J)Lkotlin/time/Instant;", "plus", "minus-LRDsOJo", "minus", "other", "minus-UwyO8pc", "(Lkotlin/time/Instant;)J", "compareTo", "(Lkotlin/time/Instant;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "getEpochSeconds", "I", "getNanosecondsOfSecond", "Companion", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/InstantKt\n+ 4 Duration.kt\nkotlin/time/Duration\n*L\n1#1,799:1\n1#2:800\n738#3,14:801\n721#3,6:815\n738#3,14:821\n721#3,6:835\n721#3,6:842\n549#4:841\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n*L\n148#1:801,14\n151#1:815,6\n159#1:821,14\n162#1:835,6\n186#1:842,6\n182#1:841\n*E\n"})
@ExperimentalTime
public final class Instant implements Comparable<Instant>, Serializable {
    private final long epochSeconds;
    private final int nanosecondsOfSecond;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final Instant MIN = new Instant(-31557014167219200L, 0);

    @NotNull
    private static final Instant MAX = new Instant(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: kotlin.time.Instant$a, reason: from kotlin metadata */
    @SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n+ 2 Instant.kt\nkotlin/time/InstantKt\n*L\n1#1,799:1\n721#2,6:800\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n*L\n308#1:800,6\n*E\n"})
    public static final class Companion {
        @NotNull
        public static Instant a(int i, long j) {
            long j2 = i;
            long j3 = j2 / 1000000000;
            if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
                j3--;
            }
            long j4 = j + j3;
            if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
                if (j > 0) {
                    Instant.INSTANCE.getClass();
                    return Instant.MAX;
                }
                Instant.INSTANCE.getClass();
                return Instant.MIN;
            }
            if (j4 < -31557014167219200L) {
                return Instant.MIN;
            }
            if (j4 > 31556889864403199L) {
                return Instant.MAX;
            }
            long j5 = j2 % 1000000000;
            return new Instant(j4, (int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)));
        }
    }

    public Instant(long j, int i) {
        this.epochSeconds = j;
        this.nanosecondsOfSecond = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    private final Object writeReplace() {
        int i = f.a;
        return new InstantSerialized(getEpochSeconds(), getNanosecondsOfSecond());
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) other;
        return this.epochSeconds == instant.epochSeconds && this.nanosecondsOfSecond == instant.nanosecondsOfSecond;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public int hashCode() {
        long j = this.epochSeconds;
        return (this.nanosecondsOfSecond * 51) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public final Instant m66minusLRDsOJo(long duration) {
        int i = b.c;
        long j = ((-(duration >> 1)) << 1) + ((long) (((int) duration) & 1));
        int i2 = c.a;
        return m68plusLRDsOJo(j);
    }

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    public final long m67minusUwyO8pc(@NotNull Instant other) {
        long jB;
        i.f(other, "other");
        int i = b.c;
        long j = this.epochSeconds - other.epochSeconds;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        long jB2 = d.b(j, durationUnit);
        int i2 = this.nanosecondsOfSecond - other.nanosecondsOfSecond;
        DurationUnit unit = DurationUnit.NANOSECONDS;
        i.f(unit, "unit");
        if (unit.compareTo(durationUnit) <= 0) {
            jB = e.a(i2, unit, unit) << 1;
            int i3 = c.a;
        } else {
            jB = d.b(i2, unit);
        }
        if (b.i(jB2)) {
            if (!b.i(jB) || (jB ^ jB2) >= 0) {
                return jB2;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (b.i(jB)) {
            return jB;
        }
        int i4 = ((int) jB2) & 1;
        if (i4 != (((int) jB) & 1)) {
            return i4 == 1 ? b.a(jB2 >> 1, jB >> 1) : b.a(jB >> 1, jB2 >> 1);
        }
        long j2 = (jB2 >> 1) + (jB >> 1);
        if (i4 == 0) {
            if (-4611686018426999999L > j2 || j2 >= 4611686018427000000L) {
                return d.a(j2 / ((long) 1000000));
            }
            long j3 = j2 << 1;
            int i5 = c.a;
            return j3;
        }
        if (-4611686018426L > j2 || j2 >= 4611686018427L) {
            return d.a(kotlin.ranges.h.c(j2));
        }
        long j4 = (j2 * ((long) 1000000)) << 1;
        int i6 = c.a;
        return j4;
    }

    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m68plusLRDsOJo(long duration) {
        int i = b.c;
        long j = b.j(duration, DurationUnit.SECONDS);
        int iH = b.h(duration);
        if (j == 0 && iH == 0) {
            return this;
        }
        long j2 = this.epochSeconds;
        long j3 = j2 + j;
        if ((j2 ^ j3) < 0 && (j ^ j2) >= 0) {
            return duration > 0 ? MAX : MIN;
        }
        int i2 = this.nanosecondsOfSecond + iH;
        INSTANCE.getClass();
        return Companion.a(i2, j3);
    }

    public final long toEpochMilliseconds() {
        long j = this.epochSeconds;
        long j2 = 1000;
        if (j >= 0) {
            if (j != 1) {
                if (j != 0) {
                    long j3 = j * 1000;
                    if (j3 / 1000 != j) {
                        return Long.MAX_VALUE;
                    }
                    j2 = j3;
                } else {
                    j2 = 0;
                }
            }
            long j4 = this.nanosecondsOfSecond / 1000000;
            long j5 = j2 + j4;
            if ((j2 ^ j5) >= 0 || (j4 ^ j2) < 0) {
                return j5;
            }
            return Long.MAX_VALUE;
        }
        long j6 = j + 1;
        if (j6 != 1) {
            if (j6 != 0) {
                long j7 = j6 * 1000;
                if (j7 / 1000 != j6) {
                    return Long.MIN_VALUE;
                }
                j2 = j7;
            } else {
                j2 = 0;
            }
        }
        long j8 = (this.nanosecondsOfSecond / 1000000) + Errno.LoadLibrary_OK;
        long j9 = j2 + j8;
        if ((j2 ^ j9) >= 0 || (j8 ^ j2) < 0) {
            return j9;
        }
        return Long.MIN_VALUE;
    }

    @NotNull
    public String toString() {
        long j;
        int[] iArr;
        int i;
        StringBuilder sb = new StringBuilder();
        h.h.getClass();
        long epochSeconds = getEpochSeconds();
        long j2 = epochSeconds / 86400;
        if ((epochSeconds ^ 86400) < 0 && j2 * 86400 != epochSeconds) {
            j2--;
        }
        long j3 = epochSeconds % 86400;
        int i2 = (int) (j3 + (86400 & (((j3 ^ 86400) & ((-j3) | j3)) >> 63)));
        long j4 = (j2 + ((long) 719528)) - ((long) 60);
        if (j4 < 0) {
            long j5 = 146097;
            long j6 = ((j4 + 1) / j5) - 1;
            j = ((long) 400) * j6;
            j4 += (-j6) * j5;
        } else {
            j = 0;
        }
        long j7 = 400;
        long j8 = ((j7 * j4) + ((long) 591)) / ((long) 146097);
        long j9 = 365;
        long j10 = j9 * j8;
        long j11 = 4;
        long j12 = (j8 / j11) + j10;
        long j13 = 100;
        long j14 = j4 - ((j8 / j7) + (j12 - (j8 / j13)));
        if (j14 < 0) {
            j8--;
            j14 = j4 - ((j8 / j7) + (((j8 / j11) + (j9 * j8)) - (j8 / j13)));
        }
        int i3 = (int) j14;
        int i4 = ((i3 * 5) + 2) / 153;
        int i5 = ((i4 + 2) % 12) + 1;
        int i6 = (i3 - (((i4 * MsgSubType.connectState) + 5) / 10)) + 1;
        int i7 = (int) (j8 + j + ((long) (i4 / 10)));
        int i8 = i2 / 3600;
        int i9 = i2 - (i8 * 3600);
        int i10 = i9 / 60;
        int i11 = i9 - (i10 * 60);
        int nanosecondsOfSecond = getNanosecondsOfSecond();
        h hVar = new h(i7, i5, i6, i8, i10, i11, nanosecondsOfSecond);
        int i12 = 0;
        if (Math.abs(i7) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i7 >= 0) {
                sb2.append(i7 + 10000);
                i.e(sb2.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb2.append(i7 - 10000);
                i.e(sb2.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i7 >= 10000) {
                sb.append('+');
            }
            sb.append(i7);
        }
        sb.append('-');
        g.a(sb, sb, i5);
        sb.append('-');
        g.a(sb, sb, i6);
        sb.append('T');
        g.a(sb, sb, i8);
        sb.append(':');
        g.a(sb, sb, i10);
        sb.append(':');
        g.a(sb, sb, i11);
        if (nanosecondsOfSecond != 0) {
            sb.append('.');
            while (true) {
                iArr = g.a;
                int i13 = i12 + 1;
                int i14 = iArr[i13];
                i = hVar.g;
                if (i % i14 != 0) {
                    break;
                }
                i12 = i13;
            }
            int i15 = i12 - (i12 % 3);
            String strValueOf = String.valueOf((i / iArr[i15]) + iArr[9 - i15]);
            i.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            i.e(strSubstring, "substring(...)");
            sb.append(strSubstring);
        }
        sb.append('Z');
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Instant other) {
        i.f(other, "other");
        int i = i.i(this.epochSeconds, other.epochSeconds);
        return i != 0 ? i : i.h(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }
}
