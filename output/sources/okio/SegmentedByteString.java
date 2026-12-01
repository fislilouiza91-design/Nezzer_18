package okio;

import androidx.core.app.q;
import androidx.core.os.l;
import androidx.emoji2.text.flatbuffer.d;
import com.ahe.jscore.sdk.render.common.Constants;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import gz1.b;
import gz1.g;
import gz1.z;
import hz1.c;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0014J\u001f\u0010$\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010*\u001a\u00020'2\u0006\u0010&\u001a\u00020!H\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010-\u001a\u00020!H\u0010¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b6\u00107J'\u00106\u001a\u0002052\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!H\u0010¢\u0006\u0004\b<\u0010=J/\u0010A\u001a\u00020@2\u0006\u0010:\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020!2\u0006\u0010;\u001a\u00020!H\u0016¢\u0006\u0004\bA\u0010BJ/\u0010A\u001a\u00020@2\u0006\u0010:\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020!2\u0006\u0010;\u001a\u00020!H\u0016¢\u0006\u0004\bA\u0010CJ\u001f\u0010E\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010D\u001a\u00020!H\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010I\u001a\u00020\u0003H\u0010¢\u0006\u0004\bH\u0010/J\u001a\u0010K\u001a\u00020@2\b\u0010>\u001a\u0004\u0018\u00010JH\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010,J\u000f\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010R\u001a\u0004\bS\u0010T¨\u0006U"}, d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "toByteString", "()Lokio/ByteString;", "Ljava/lang/Object;", "writeReplace", "()Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "charset", "", Constants.DefType.DEF_TYPE_STRING, "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "base64", "()Ljava/lang/String;", "hex", "toAsciiLowercase", "toAsciiUppercase", "algorithm", "digest$okio", "(Ljava/lang/String;)Lokio/ByteString;", "digest", "key", "hmac$okio", "(Ljava/lang/String;Lokio/ByteString;)Lokio/ByteString;", "hmac", "base64Url", "", "beginIndex", "endIndex", "substring", "(II)Lokio/ByteString;", com.taobao.ju.track.constants.Constants.PARAM_POS, "", "internalGet$okio", "(I)B", "internalGet", "getSize$okio", "()I", "getSize", "toByteArray", "()[B", "Ljava/nio/ByteBuffer;", "asByteBuffer", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "out", "Lkotlin/l;", MonitorCacheEvent.OPERATION_WRITE, "(Ljava/io/OutputStream;)V", "Lgz1/g;", "buffer", "offset", "byteCount", "write$okio", "(Lgz1/g;II)V", CyPrCtPickerV2ResultParams.TYPE_OTHER, "otherOffset", "", "rangeEquals", "(ILokio/ByteString;II)Z", "(I[BII)Z", "fromIndex", "indexOf", "([BI)I", "lastIndexOf", "internalArray$okio", "internalArray", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "[[B", "getSegments$okio", "()[[B", "[I", "getDirectory$okio", "()[I", "okio"}, k = 1, mv = {1, 4, 0})
public final class SegmentedByteString extends ByteString {

    @NotNull
    private final transient int[] directory;

    @NotNull
    private final transient byte[][] segments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(@NotNull byte[][] segments, @NotNull int[] directory) {
        super(ByteString.EMPTY.getData());
        i.f(segments, "segments");
        i.f(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        if (byteString != null) {
            return byteString;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
    }

    @Override // okio.ByteString
    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        i.e(byteBufferAsReadOnlyBuffer, "ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer()");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    @NotNull
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    @NotNull
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString digest$okio(@NotNull String algorithm) throws NoSuchAlgorithmException {
        i.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int i14 = getDirectory()[length + i12];
            int i15 = getDirectory()[i12];
            messageDigest.update(getSegments()[i12], i14, i15 - i13);
            i12++;
            i13 = i15;
        }
        byte[] bArrDigest = messageDigest.digest();
        i.e(bArrDigest, "digest.digest()");
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString) {
            ByteString byteString = (ByteString) other;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: getDirectory$okio, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    @NotNull
    /* JADX INFO: renamed from: getSegments$okio, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i12 < length) {
            int i15 = getDirectory()[length + i12];
            int i16 = getDirectory()[i12];
            byte[] bArr = getSegments()[i12];
            int i17 = (i16 - i13) + i15;
            while (i15 < i17) {
                i14 = (i14 * 31) + bArr[i15];
                i15++;
            }
            i12++;
            i13 = i16;
        }
        setHashCode$okio(i14);
        return i14;
    }

    @Override // okio.ByteString
    @NotNull
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString hmac$okio(@NotNull String algorithm, @NotNull ByteString key) throws NoSuchAlgorithmException {
        i.f(algorithm, "algorithm");
        i.f(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments().length;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                int i14 = getDirectory()[length + i12];
                int i15 = getDirectory()[i12];
                mac.update(getSegments()[i12], i14, i15 - i13);
                i12++;
                i13 = i15;
            }
            byte[] bArrDoFinal = mac.doFinal();
            i.e(bArrDoFinal, "mac.doFinal()");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e12) {
            throw new IllegalArgumentException(e12);
        }
    }

    @Override // okio.ByteString
    public int indexOf(@NotNull byte[] other, int fromIndex) {
        i.f(other, "other");
        return toByteString().indexOf(other, fromIndex);
    }

    @Override // okio.ByteString
    @NotNull
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int pos) {
        b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iA = c.a(this, pos);
        return getSegments()[iA][(pos - (iA == 0 ? 0 : getDirectory()[iA - 1])) + getDirectory()[getSegments().length + iA]];
    }

    @Override // okio.ByteString
    public int lastIndexOf(@NotNull byte[] other, int fromIndex) {
        i.f(other, "other");
        return toByteString().lastIndexOf(other, fromIndex);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int offset, @NotNull ByteString other, int otherOffset, int byteCount) {
        i.f(other, "other");
        if (offset < 0 || offset > size() - byteCount) {
            return false;
        }
        int i12 = byteCount + offset;
        int iA = c.a(this, offset);
        while (offset < i12) {
            int i13 = iA == 0 ? 0 : getDirectory()[iA - 1];
            int i14 = getDirectory()[iA] - i13;
            int i15 = getDirectory()[getSegments().length + iA];
            int iMin = Math.min(i12, i14 + i13) - offset;
            if (!other.rangeEquals(otherOffset, getSegments()[iA], (offset - i13) + i15, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.ByteString
    @NotNull
    public String string(@NotNull Charset charset) {
        i.f(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString substring(int beginIndex, int endIndex) {
        if (!(beginIndex >= 0)) {
            throw new IllegalArgumentException(l.c(beginIndex, "beginIndex=", " < 0").toString());
        }
        if (!(endIndex <= size())) {
            StringBuilder sbA = q.a(endIndex, "endIndex=", " > length(");
            sbA.append(size());
            sbA.append(')');
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        int i12 = endIndex - beginIndex;
        if (!(i12 >= 0)) {
            throw new IllegalArgumentException(d.a(endIndex, beginIndex, "endIndex=", " < beginIndex=").toString());
        }
        if (beginIndex == 0 && endIndex == size()) {
            return this;
        }
        if (beginIndex == endIndex) {
            return ByteString.EMPTY;
        }
        int iA = c.a(this, beginIndex);
        int iA2 = c.a(this, endIndex - 1);
        byte[][] bArr = (byte[][]) kotlin.collections.l.e(iA, iA2 + 1, getSegments());
        int[] iArr = new int[bArr.length * 2];
        if (iA <= iA2) {
            int i13 = iA;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(getDirectory()[i13] - beginIndex, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = getDirectory()[getSegments().length + i13];
                if (i13 == iA2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iA != 0 ? getDirectory()[iA - 1] : 0;
        int length = bArr.length;
        iArr[length] = (beginIndex - i16) + iArr[length];
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    @NotNull
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments().length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < length) {
            int i15 = getDirectory()[length + i12];
            int i16 = getDirectory()[i12];
            int i17 = i16 - i13;
            kotlin.collections.l.b(getSegments()[i12], i14, bArr, i15, i15 + i17);
            i14 += i17;
            i12++;
            i13 = i16;
        }
        return bArr;
    }

    @Override // okio.ByteString
    @NotNull
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public void write(@NotNull OutputStream out) throws IOException {
        i.f(out, "out");
        int length = getSegments().length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int i14 = getDirectory()[length + i12];
            int i15 = getDirectory()[i12];
            out.write(getSegments()[i12], i14, i15 - i13);
            i12++;
            i13 = i15;
        }
    }

    @Override // okio.ByteString
    public void write$okio(@NotNull g buffer, int offset, int byteCount) {
        i.f(buffer, "buffer");
        int i12 = byteCount + offset;
        int iA = c.a(this, offset);
        while (offset < i12) {
            int i13 = iA == 0 ? 0 : getDirectory()[iA - 1];
            int i14 = getDirectory()[iA] - i13;
            int i15 = getDirectory()[getSegments().length + iA];
            int iMin = Math.min(i12, i14 + i13) - offset;
            int i16 = (offset - i13) + i15;
            z zVar = new z(true, getSegments()[iA], i16, i16 + iMin);
            z zVar2 = buffer.f54219a;
            if (zVar2 == null) {
                zVar.f54270g = zVar;
                zVar.f54269f = zVar;
                buffer.f54219a = zVar;
            } else {
                z zVar3 = zVar2.f54270g;
                i.c(zVar3);
                zVar3.b(zVar);
            }
            offset += iMin;
            iA++;
        }
        buffer.f54220b += (long) size();
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        i.f(other, "other");
        if (offset < 0 || offset > size() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i12 = byteCount + offset;
        int iA = c.a(this, offset);
        while (offset < i12) {
            int i13 = iA == 0 ? 0 : getDirectory()[iA - 1];
            int i14 = getDirectory()[iA] - i13;
            int i15 = getDirectory()[getSegments().length + iA];
            int iMin = Math.min(i12, i14 + i13) - offset;
            if (!b.a(getSegments()[iA], (offset - i13) + i15, other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iA++;
        }
        return true;
    }
}
