package okio;

import androidx.appcompat.view.menu.c;
import androidx.room.j;
import com.ahe.jscore.sdk.render.common.Constants;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import gz1.a;
import gz1.g;
import hz1.b;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 r2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001sB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\tJ\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\u0000H\u0016¢\u0006\u0004\b#\u0010\u0010J#\u0010'\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$H\u0017¢\u0006\u0004\b'\u0010(J\u0017\u0010-\u001a\u00020*2\u0006\u0010)\u001a\u00020$H\u0010¢\u0006\u0004\b+\u0010,J\u0018\u00100\u001a\u00020*2\u0006\u0010.\u001a\u00020$H\u0087\u0002¢\u0006\u0004\b/\u0010,J\u000f\u00103\u001a\u00020$H\u0010¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u00020\u0003H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u00020\u0003H\u0010¢\u0006\u0004\b6\u00105J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010?J'\u0010>\u001a\u00020=2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0010¢\u0006\u0004\bD\u0010EJ/\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0016¢\u0006\u0004\bI\u0010JJ/\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0016¢\u0006\u0004\bI\u0010KJ\u0015\u0010M\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0000¢\u0006\u0004\bM\u0010NJ\u0015\u0010M\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0003¢\u0006\u0004\bM\u0010OJ\u0015\u0010Q\u001a\u00020H2\u0006\u0010P\u001a\u00020\u0000¢\u0006\u0004\bQ\u0010NJ\u0015\u0010Q\u001a\u00020H2\u0006\u0010P\u001a\u00020\u0003¢\u0006\u0004\bQ\u0010OJ!\u0010S\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00002\b\b\u0002\u0010R\u001a\u00020$H\u0007¢\u0006\u0004\bS\u0010TJ!\u0010S\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00032\b\b\u0002\u0010R\u001a\u00020$H\u0017¢\u0006\u0004\bS\u0010UJ!\u0010V\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00002\b\b\u0002\u0010R\u001a\u00020$H\u0007¢\u0006\u0004\bV\u0010TJ!\u0010V\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00032\b\b\u0002\u0010R\u001a\u00020$H\u0017¢\u0006\u0004\bV\u0010UJ\u001a\u0010X\u001a\u00020H2\b\u0010F\u001a\u0004\u0018\u00010WH\u0096\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020$H\u0016¢\u0006\u0004\bZ\u00102J\u0018\u0010[\u001a\u00020$2\u0006\u0010F\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u0010\tJ\u0017\u0010/\u001a\u00020*2\u0006\u0010.\u001a\u00020$H\u0007¢\u0006\u0004\b^\u0010,J\u000f\u0010`\u001a\u00020$H\u0007¢\u0006\u0004\b_\u00102J\u0017\u0010c\u001a\u00020=2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020=2\u0006\u0010<\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gR\"\u0010Z\u001a\u00020$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010h\u001a\u0004\bi\u00102\"\u0004\bj\u0010kR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010l\u001a\u0004\bm\u0010\t\"\u0004\bn\u0010oR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010p\u001a\u0004\bq\u00105R\u0011\u0010`\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b`\u00102¨\u0006t"}, d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "utf8", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", Constants.DefType.DEF_TYPE_STRING, "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "base64", "md5", "()Lokio/ByteString;", "sha1", "sha256", "sha512", "algorithm", "digest$okio", "(Ljava/lang/String;)Lokio/ByteString;", "digest", "key", "hmacSha1", "(Lokio/ByteString;)Lokio/ByteString;", "hmacSha256", "hmacSha512", "hmac$okio", "(Ljava/lang/String;Lokio/ByteString;)Lokio/ByteString;", "hmac", "base64Url", "hex", "toAsciiLowercase", "toAsciiUppercase", "", "beginIndex", "endIndex", "substring", "(II)Lokio/ByteString;", com.taobao.ju.track.constants.Constants.PARAM_POS, "", "internalGet$okio", "(I)B", "internalGet", "index", "getByte", "get", "getSize$okio", "()I", "getSize", "toByteArray", "()[B", "internalArray$okio", "internalArray", "Ljava/nio/ByteBuffer;", "asByteBuffer", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "out", "Lkotlin/l;", MonitorCacheEvent.OPERATION_WRITE, "(Ljava/io/OutputStream;)V", "Lgz1/g;", "buffer", "offset", "byteCount", "write$okio", "(Lgz1/g;II)V", CyPrCtPickerV2ResultParams.TYPE_OTHER, "otherOffset", "", "rangeEquals", "(ILokio/ByteString;II)Z", "(I[BII)Z", "prefix", "startsWith", "(Lokio/ByteString;)Z", "([B)Z", "suffix", "endsWith", "fromIndex", "indexOf", "(Lokio/ByteString;I)I", "([BI)I", "lastIndexOf", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "compareTo", "(Lokio/ByteString;)I", "toString", "-deprecated_getByte", "-deprecated_size", "size", "Ljava/io/ObjectInputStream;", "in", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "I", "getHashCode$okio", "setHashCode$okio", "(I)V", "Ljava/lang/String;", "getUtf8$okio", "setUtf8$okio", "(Ljava/lang/String;)V", "[B", "getData$okio", "Companion", "a", "okio"}, k = 1, mv = {1, 4, 0})
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;

    @NotNull
    private final byte[] data;
    private transient int hashCode;

    @Nullable
    private transient String utf8;

    /* JADX INFO: renamed from: okio.ByteString$a, reason: from kotlin metadata */
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:71:0x00eb A[RETURN] */
        @JvmStatic
        @Nullable
        public static ByteString a(@NotNull String decodeBase64) {
            char c12;
            int i12;
            char cCharAt;
            char c13 = 'A';
            i.f(decodeBase64, "$this$decodeBase64");
            byte[] bArr = a.f54199a;
            int length = decodeBase64.length();
            while (true) {
                c12 = '\t';
                if (length <= 0 || !((cCharAt = decodeBase64.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
                    break;
                }
                length--;
            }
            int i13 = (int) ((((long) length) * 6) / 8);
            byte[] bArrCopyOf = new byte[i13];
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= length) {
                    int i18 = i15 % 4;
                    if (i18 != 1) {
                        if (i18 == 2) {
                            bArrCopyOf[i17] = (byte) ((i16 << 12) >> 16);
                            i17 = 1 + i17;
                        } else if (i18 == 3) {
                            int i19 = i16 << 6;
                            int i22 = 1 + i17;
                            bArrCopyOf[i17] = (byte) (i19 >> 16);
                            i17 += 2;
                            bArrCopyOf[i22] = (byte) (i19 >> 8);
                        }
                        if (i17 != i13) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i17);
                            i.e(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
                        }
                    }
                    if (bArrCopyOf != null) {
                        return new ByteString(bArrCopyOf);
                    }
                    return null;
                }
                char cCharAt2 = decodeBase64.charAt(i14);
                if (c13 <= cCharAt2 && 'Z' >= cCharAt2) {
                    i12 = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && 'z' >= cCharAt2) {
                    i12 = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && '9' >= cCharAt2) {
                    i12 = cCharAt2 + 4;
                } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                    i12 = 62;
                } else {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != c12) {
                            break;
                        }
                    } else {
                        i12 = 63;
                    }
                    i14++;
                    c13 = 'A';
                    c12 = '\t';
                }
                int i23 = i12 | (i16 << 6);
                i15++;
                if (i15 % 4 == 0) {
                    bArrCopyOf[i17] = (byte) (i23 >> 16);
                    int i24 = i17 + 2;
                    bArrCopyOf[i17 + 1] = (byte) (i23 >> 8);
                    i17 += 3;
                    bArrCopyOf[i24] = (byte) i23;
                }
                i16 = i23;
                i14++;
                c13 = 'A';
                c12 = '\t';
            }
            bArrCopyOf = null;
            if (bArrCopyOf != null) {
                return new ByteString(bArrCopyOf);
            }
            return null;
        }

        @JvmStatic
        @NotNull
        public static ByteString b(@NotNull String decodeHex) {
            i.f(decodeHex, "$this$decodeHex");
            if (decodeHex.length() % 2 != 0) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(decodeHex).toString());
            }
            int length = decodeHex.length() / 2;
            byte[] bArr = new byte[length];
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = i12 * 2;
                bArr[i12] = (byte) (b.a(decodeHex.charAt(i13 + 1)) + (b.a(decodeHex.charAt(i13)) << 4));
            }
            return new ByteString(bArr);
        }

        @JvmStatic
        @NotNull
        public static ByteString c(@NotNull String encodeUtf8) {
            i.f(encodeUtf8, "$this$encodeUtf8");
            byte[] bytes = encodeUtf8.getBytes(d.f59761b);
            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            ByteString byteString = new ByteString(bytes);
            byteString.setUtf8$okio(encodeUtf8);
            return byteString;
        }

        @JvmStatic
        @JvmName(name = MonitorCacheEvent.OPERATION_READ)
        @NotNull
        public static ByteString d(@NotNull InputStream readByteString, int i12) throws IOException {
            i.f(readByteString, "$this$readByteString");
            if (i12 < 0) {
                throw new IllegalArgumentException(c.a(i12, "byteCount < 0: ").toString());
            }
            byte[] bArr = new byte[i12];
            int i13 = 0;
            while (i13 < i12) {
                int i14 = readByteString.read(bArr, i13, i12 - i13);
                if (i14 == -1) {
                    throw new EOFException();
                }
                i13 += i14;
            }
            return new ByteString(bArr);
        }
    }

    public ByteString(@NotNull byte[] data) {
        i.f(data, "data");
        this.data = data;
    }

    @JvmStatic
    @Nullable
    public static final ByteString decodeBase64(@NotNull String str) {
        INSTANCE.getClass();
        return Companion.a(str);
    }

    @JvmStatic
    @NotNull
    public static final ByteString decodeHex(@NotNull String str) {
        INSTANCE.getClass();
        return Companion.b(str);
    }

    @JvmStatic
    @JvmName(name = "encodeString")
    @NotNull
    public static final ByteString encodeString(@NotNull String encode, @NotNull Charset charset) {
        INSTANCE.getClass();
        i.f(encode, "$this$encode");
        i.f(charset, "charset");
        byte[] bytes = encode.getBytes(charset);
        i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return new ByteString(bytes);
    }

    @JvmStatic
    @NotNull
    public static final ByteString encodeUtf8(@NotNull String str) {
        INSTANCE.getClass();
        return Companion.c(str);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return byteString.indexOf(byteString2, i12);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i13 & 2) != 0) {
            i12 = byteString.size();
        }
        return byteString.lastIndexOf(byteString2, i12);
    }

    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final ByteString of(@NotNull ByteBuffer toByteString) {
        INSTANCE.getClass();
        i.f(toByteString, "$this$toByteString");
        byte[] bArr = new byte[toByteString.remaining()];
        toByteString.get(bArr);
        return new ByteString(bArr);
    }

    @JvmStatic
    @JvmName(name = MonitorCacheEvent.OPERATION_READ)
    @NotNull
    public static final ByteString read(@NotNull InputStream inputStream, int i12) throws IOException {
        INSTANCE.getClass();
        return Companion.d(inputStream, i12);
    }

    private final void readObject(ObjectInputStream in) throws IllegalAccessException, NoSuchFieldException, IOException {
        int i12 = in.readInt();
        INSTANCE.getClass();
        ByteString byteStringD = Companion.d(in, i12);
        Field field = ByteString.class.getDeclaredField("data");
        i.e(field, "field");
        field.setAccessible(true);
        field.set(this, byteStringD.data);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i12, int i13, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i14 & 1) != 0) {
            i12 = 0;
        }
        if ((i14 & 2) != 0) {
            i13 = byteString.size();
        }
        return byteString.substring(i12, i13);
    }

    private final void writeObject(ObjectOutputStream out) throws IOException {
        out.writeInt(this.data.length);
        out.write(this.data);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}))
    @JvmName(name = "-deprecated_getByte")
    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m229deprecated_getByte(int index) {
        return getByte(index);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m230deprecated_size() {
        return size();
    }

    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        i.e(byteBufferAsReadOnlyBuffer, "ByteBuffer.wrap(data).asReadOnlyBuffer()");
        return byteBufferAsReadOnlyBuffer;
    }

    @NotNull
    public String base64() {
        return a.a(getData(), a.f54199a);
    }

    @NotNull
    public String base64Url() {
        return a.a(getData(), a.f54200b);
    }

    @NotNull
    public ByteString digest$okio(@NotNull String algorithm) {
        i.f(algorithm, "algorithm");
        byte[] bArrDigest = MessageDigest.getInstance(algorithm).digest(this.data);
        i.e(bArrDigest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new ByteString(bArrDigest);
    }

    public final boolean endsWith(@NotNull ByteString suffix) {
        i.f(suffix, "suffix");
        return rangeEquals(size() - suffix.size(), suffix, 0, suffix.size());
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString) {
            ByteString byteString = (ByteString) other;
            if (byteString.size() == getData().length && byteString.rangeEquals(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    @JvmName(name = "getByte")
    public final byte getByte(int index) {
        return internalGet$okio(index);
    }

    @NotNull
    /* JADX INFO: renamed from: getData$okio, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: getHashCode$okio, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return getData().length;
    }

    @Nullable
    /* JADX INFO: renamed from: getUtf8$okio, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        setHashCode$okio(iHashCode);
        return iHashCode;
    }

    @NotNull
    public String hex() {
        char[] cArr = new char[getData().length * 2];
        int i12 = 0;
        for (byte b12 : getData()) {
            int i13 = i12 + 1;
            char[] cArr2 = b.f55493a;
            cArr[i12] = cArr2[(b12 >> 4) & 15];
            i12 += 2;
            cArr[i13] = cArr2[b12 & 15];
        }
        return new String(cArr);
    }

    @NotNull
    public ByteString hmac$okio(@NotNull String algorithm, @NotNull ByteString key) throws NoSuchAlgorithmException {
        i.f(algorithm, "algorithm");
        i.f(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            byte[] bArrDoFinal = mac.doFinal(this.data);
            i.e(bArrDoFinal, "mac.doFinal(data)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e12) {
            throw new IllegalArgumentException(e12);
        }
    }

    @NotNull
    public ByteString hmacSha1(@NotNull ByteString key) {
        i.f(key, "key");
        return hmac$okio("HmacSHA1", key);
    }

    @NotNull
    public ByteString hmacSha256(@NotNull ByteString key) {
        i.f(key, "key");
        return hmac$okio("HmacSHA256", key);
    }

    @NotNull
    public ByteString hmacSha512(@NotNull ByteString key) {
        i.f(key, "key");
        return hmac$okio("HmacSHA512", key);
    }

    @JvmOverloads
    public final int indexOf(@NotNull ByteString byteString) {
        return indexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @NotNull
    public byte[] internalArray$okio() {
        return getData();
    }

    public byte internalGet$okio(int pos) {
        return getData()[pos];
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull ByteString byteString) {
        return lastIndexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @NotNull
    public ByteString md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int offset, @NotNull ByteString other, int otherOffset, int byteCount) {
        i.f(other, "other");
        return other.rangeEquals(otherOffset, getData(), offset, byteCount);
    }

    public final void setHashCode$okio(int i12) {
        this.hashCode = i12;
    }

    public final void setUtf8$okio(@Nullable String str) {
        this.utf8 = str;
    }

    @NotNull
    public ByteString sha1() {
        return digest$okio("SHA-1");
    }

    @NotNull
    public ByteString sha256() {
        return digest$okio("SHA-256");
    }

    @NotNull
    public ByteString sha512() {
        return digest$okio("SHA-512");
    }

    @JvmName(name = "size")
    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(@NotNull ByteString prefix) {
        i.f(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.size());
    }

    @NotNull
    public String string(@NotNull Charset charset) {
        i.f(charset, "charset");
        return new String(this.data, charset);
    }

    @JvmOverloads
    @NotNull
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    @NotNull
    public ByteString toAsciiLowercase() {
        byte b12;
        for (int i12 = 0; i12 < getData().length; i12++) {
            byte b13 = getData()[i12];
            byte b14 = (byte) 65;
            if (b13 >= b14 && b13 <= (b12 = (byte) 90)) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                i.e(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i12] = (byte) (b13 + 32);
                for (int i13 = i12 + 1; i13 < bArrCopyOf.length; i13++) {
                    byte b15 = bArrCopyOf[i13];
                    if (b15 >= b14 && b15 <= b12) {
                        bArrCopyOf[i13] = (byte) (b15 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    @NotNull
    public ByteString toAsciiUppercase() {
        byte b12;
        for (int i12 = 0; i12 < getData().length; i12++) {
            byte b13 = getData()[i12];
            byte b14 = (byte) 97;
            if (b13 >= b14 && b13 <= (b12 = (byte) 122)) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                i.e(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i12] = (byte) (b13 - 32);
                for (int i13 = i12 + 1; i13 < bArrCopyOf.length; i13++) {
                    byte b15 = bArrCopyOf[i13];
                    if (b15 >= b14 && b15 <= b12) {
                        bArrCopyOf[i13] = (byte) (b15 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    @NotNull
    public byte[] toByteArray() {
        byte[] data = getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        i.e(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x01b4 A[EDGE_INSN: B:180:0x01b4->B:181:0x01b5 BREAK  A[LOOP:0: B:7:0x0012->B:248:0x0012]] */
    @NotNull
    public String toString() {
        byte b12;
        int i12;
        if (getData().length == 0) {
            return "[size=0]";
        }
        byte[] data = getData();
        int length = data.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        loop0: while (i13 < length) {
            byte b13 = data[i13];
            if (b13 < 0) {
                if ((b13 >> 5) != -2) {
                    if ((b13 >> 4) != -2) {
                        if ((b13 >> 3) != -2) {
                            if (i15 == 64) {
                                break;
                            }
                            i14 = -1;
                            break;
                        }
                        int i16 = i13 + 3;
                        if (length > i16) {
                            byte b14 = data[i13 + 1];
                            if ((b14 & 192) != 128) {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                            byte b15 = data[i13 + 2];
                            if ((b15 & 192) != 128) {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                            byte b16 = data[i16];
                            if ((b16 & 192) != 128) {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                            int i17 = (((3678080 ^ b16) ^ (b15 << 6)) ^ (b14 << 12)) ^ (b13 << 18);
                            if (i17 <= 1114111) {
                                if (55296 > i17 || 57343 < i17) {
                                    if (i17 >= 65536) {
                                        i12 = i15 + 1;
                                        if (i15 == 64) {
                                            break;
                                        }
                                        if ((i17 != 10 && i17 != 13 && ((i17 >= 0 && 31 >= i17) || (127 <= i17 && 159 >= i17))) || i17 == 65533) {
                                            i14 = -1;
                                            break;
                                        }
                                        i14 += i17 < 65536 ? 1 : 2;
                                        l lVar = l.f58020a;
                                        i13 += 4;
                                        i15 = i12;
                                    } else {
                                        if (i15 == 64) {
                                            break;
                                        }
                                        i14 = -1;
                                        break;
                                    }
                                } else {
                                    if (i15 == 64) {
                                        break;
                                    }
                                    i14 = -1;
                                    break;
                                }
                            } else {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                        } else {
                            if (i15 == 64) {
                                break;
                            }
                            i14 = -1;
                            break;
                        }
                    } else {
                        int i18 = i13 + 2;
                        if (length > i18) {
                            byte b17 = data[i13 + 1];
                            if ((b17 & 192) != 128) {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                            byte b18 = data[i18];
                            if ((b18 & 192) != 128) {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                            int i19 = (((-123008) ^ b18) ^ (b17 << 6)) ^ (b13 << 12);
                            if (i19 >= 2048) {
                                if (55296 > i19 || 57343 < i19) {
                                    i12 = i15 + 1;
                                    if (i15 == 64) {
                                        break;
                                    }
                                    if ((i19 != 10 && i19 != 13 && ((i19 >= 0 && 31 >= i19) || (127 <= i19 && 159 >= i19))) || i19 == 65533) {
                                        i14 = -1;
                                        break;
                                    }
                                    i14 += i19 < 65536 ? 1 : 2;
                                    l lVar2 = l.f58020a;
                                    i13 += 3;
                                    i15 = i12;
                                } else {
                                    if (i15 == 64) {
                                        break;
                                    }
                                    i14 = -1;
                                    break;
                                }
                            } else {
                                if (i15 == 64) {
                                    break;
                                }
                                i14 = -1;
                                break;
                            }
                        } else {
                            if (i15 == 64) {
                                break;
                            }
                            i14 = -1;
                            break;
                        }
                    }
                } else {
                    int i22 = i13 + 1;
                    if (length > i22) {
                        byte b19 = data[i22];
                        if ((b19 & 192) != 128) {
                            if (i15 == 64) {
                                break;
                            }
                            i14 = -1;
                            break;
                        }
                        int i23 = (b19 ^ 3968) ^ (b13 << 6);
                        if (i23 >= 128) {
                            int i24 = i15 + 1;
                            if (i15 == 64) {
                                break;
                            }
                            if ((i23 != 10 && i23 != 13 && ((i23 >= 0 && 31 >= i23) || (127 <= i23 && 159 >= i23))) || i23 == 65533) {
                                i14 = -1;
                                break;
                            }
                            i14 += i23 < 65536 ? 1 : 2;
                            l lVar3 = l.f58020a;
                            i13 += 2;
                            i15 = i24;
                        } else {
                            if (i15 == 64) {
                                break;
                            }
                            i14 = -1;
                            break;
                        }
                    } else {
                        if (i15 == 64) {
                            break;
                        }
                        i14 = -1;
                        break;
                    }
                }
            } else {
                int i25 = i15 + 1;
                if (i15 == 64) {
                    break;
                }
                if ((b13 == 10 || b13 == 13 || ((b13 < 0 || 31 < b13) && (127 > b13 || 159 < b13))) && b13 != 65533) {
                    i14 += b13 < 65536 ? 1 : 2;
                    i13++;
                    while (true) {
                        i15 = i25;
                        if (i13 < length && (b12 = data[i13]) >= 0) {
                            i13++;
                            i25 = i15 + 1;
                            if (i15 == 64) {
                                break loop0;
                            }
                            if ((b12 == 10 || b12 == 13 || ((b12 < 0 || 31 < b12) && (127 > b12 || 159 < b12))) && b12 != 65533) {
                                i14 += b12 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i14 = -1;
                break;
            }
        }
        if (i14 == -1) {
            if (getData().length <= 64) {
                return "[hex=" + hex() + ']';
            }
            StringBuilder sb2 = new StringBuilder("[size=");
            sb2.append(getData().length);
            sb2.append(" hex=");
            if (64 > getData().length) {
                throw new IllegalArgumentException(android.taobao.windvane.webview.c.a(new StringBuilder("endIndex > length("), getData().length, ')').toString());
            }
            sb2.append((64 == getData().length ? this : new ByteString(kotlin.collections.l.d(0, 64, getData()))).hex());
            sb2.append("…]");
            return sb2.toString();
        }
        String strUtf8 = utf8();
        if (strUtf8 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = strUtf8.substring(0, i14);
        i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String strP = t.p(t.p(t.p(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (i14 >= strUtf8.length()) {
            return j.c(']', "[text=", strP);
        }
        return "[size=" + getData().length + " text=" + strP + "…]";
    }

    @NotNull
    public String utf8() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        byte[] toUtf8String = internalArray$okio();
        i.f(toUtf8String, "$this$toUtf8String");
        String str = new String(toUtf8String, d.f59761b);
        setUtf8$okio(str);
        return str;
    }

    public void write(@NotNull OutputStream out) throws IOException {
        i.f(out, "out");
        out.write(this.data);
    }

    public void write$okio(@NotNull g buffer, int offset, int byteCount) {
        i.f(buffer, "buffer");
        buffer.p0(getData(), offset, byteCount);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return byteString.indexOf(bArr, i12);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i13 & 2) != 0) {
            i12 = byteString.size();
        }
        return byteString.lastIndexOf(bArr, i12);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ByteString other) {
        i.f(other, "other");
        int size = size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i12 = 0; i12 < iMin; i12++) {
            int i13 = getByte(i12) & Draft_75.END_OF_FRAME;
            int i14 = other.getByte(i12) & Draft_75.END_OF_FRAME;
            if (i13 != i14) {
                return i13 < i14 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public final boolean endsWith(@NotNull byte[] suffix) {
        i.f(suffix, "suffix");
        return rangeEquals(size() - suffix.length, suffix, 0, suffix.length);
    }

    @JvmOverloads
    public final int indexOf(@NotNull byte[] bArr) {
        return indexOf$default(this, bArr, 0, 2, (Object) null);
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull byte[] bArr) {
        return lastIndexOf$default(this, bArr, 0, 2, (Object) null);
    }

    public boolean rangeEquals(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        i.f(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && gz1.b.a(getData(), offset, other, otherOffset, byteCount);
    }

    public final boolean startsWith(@NotNull byte[] prefix) {
        i.f(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.length);
    }

    @JvmOverloads
    @NotNull
    public final ByteString substring(int i12) {
        return substring$default(this, i12, 0, 2, null);
    }

    @JvmOverloads
    public final int indexOf(@NotNull ByteString other, int fromIndex) {
        i.f(other, "other");
        return indexOf(other.internalArray$okio(), fromIndex);
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull ByteString other, int fromIndex) {
        i.f(other, "other");
        return lastIndexOf(other.internalArray$okio(), fromIndex);
    }

    @JvmOverloads
    @NotNull
    public ByteString substring(int beginIndex, int endIndex) {
        if (beginIndex >= 0) {
            if (!(endIndex <= getData().length)) {
                throw new IllegalArgumentException(android.taobao.windvane.webview.c.a(new StringBuilder("endIndex > length("), getData().length, ')').toString());
            }
            if (endIndex - beginIndex >= 0) {
                return (beginIndex == 0 && endIndex == getData().length) ? this : new ByteString(kotlin.collections.l.d(beginIndex, endIndex, getData()));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    @JvmOverloads
    public int indexOf(@NotNull byte[] other, int fromIndex) {
        i.f(other, "other");
        int length = getData().length - other.length;
        int iMax = Math.max(fromIndex, 0);
        if (iMax > length) {
            return -1;
        }
        while (!gz1.b.a(getData(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @JvmOverloads
    public int lastIndexOf(@NotNull byte[] other, int fromIndex) {
        i.f(other, "other");
        for (int iMin = Math.min(fromIndex, getData().length - other.length); iMin >= 0; iMin--) {
            if (gz1.b.a(getData(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @JvmStatic
    @NotNull
    public static final ByteString of(@NotNull byte... data) {
        INSTANCE.getClass();
        i.f(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        i.e(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new ByteString(bArrCopyOf);
    }

    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final ByteString of(@NotNull byte[] toByteString, int i12, int i13) {
        INSTANCE.getClass();
        i.f(toByteString, "$this$toByteString");
        gz1.b.b(toByteString.length, i12, i13);
        return new ByteString(kotlin.collections.l.d(i12, i13 + i12, toByteString));
    }
}
