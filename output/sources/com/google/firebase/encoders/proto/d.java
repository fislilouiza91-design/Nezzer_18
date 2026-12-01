package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements pk1.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f46465f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final pk1.b f46466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final pk1.b f46467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f46468i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f46469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f46470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f46471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f46472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f46473e = new g(this);

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46474a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f46474a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46474a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46474a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.f46462a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        f46466g = new pk1.b("key", com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.f46462a = 2;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        f46467h = new pk1.b("value", com.aliexpress.android.aehome.page.f.c(map2));
        f46468i = new c();
    }

    public d(OutputStream outputStream, HashMap map, HashMap map2, e eVar) {
        this.f46469a = outputStream;
        this.f46470b = map;
        this.f46471c = map2;
        this.f46472d = eVar;
    }

    public static int h(pk1.b bVar) {
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f65786b.get(Protobuf.class));
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void a(@NonNull pk1.b bVar, int i12, boolean z12) throws IOException {
        if (z12 && i12 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f65786b.get(Protobuf.class));
        if (protobuf == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i13 = a.f46474a[protobuf.intEncoding().ordinal()];
        if (i13 == 1) {
            i(protobuf.tag() << 3);
            i(i12);
        } else if (i13 == 2) {
            i(protobuf.tag() << 3);
            i((i12 << 1) ^ (i12 >> 31));
        } else {
            if (i13 != 3) {
                return;
            }
            i((protobuf.tag() << 3) | 5);
            this.f46469a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i12).array());
        }
    }

    @Override // pk1.d
    @NonNull
    public final pk1.d b(@NonNull pk1.b bVar, @Nullable Object obj) throws IOException {
        f(bVar, obj, true);
        return this;
    }

    @Override // pk1.d
    @NonNull
    public final pk1.d c(@NonNull pk1.b bVar, int i12) throws IOException {
        a(bVar, i12, true);
        return this;
    }

    @Override // pk1.d
    @NonNull
    public final pk1.d d(@NonNull pk1.b bVar, long j12) throws IOException {
        e(bVar, j12, true);
        return this;
    }

    public final void e(@NonNull pk1.b bVar, long j12, boolean z12) throws IOException {
        if (z12 && j12 == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) ((Annotation) bVar.f65786b.get(Protobuf.class));
        if (protobuf == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i12 = a.f46474a[protobuf.intEncoding().ordinal()];
        if (i12 == 1) {
            i(protobuf.tag() << 3);
            j(j12);
        } else if (i12 == 2) {
            i(protobuf.tag() << 3);
            j((j12 >> 63) ^ (j12 << 1));
        } else {
            if (i12 != 3) {
                return;
            }
            i((protobuf.tag() << 3) | 1);
            this.f46469a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j12).array());
        }
    }

    public final void f(@NonNull pk1.b bVar, @Nullable Object obj, boolean z12) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z12 && charSequence.length() == 0) {
                return;
            }
            i((h(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f46465f);
            i(bytes.length);
            this.f46469a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                f(bVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                g(f46468i, bVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z12 && dDoubleValue == 0.0d) {
                return;
            }
            i((h(bVar) << 3) | 1);
            this.f46469a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z12 && fFloatValue == 0.0f) {
                return;
            }
            i((h(bVar) << 3) | 5);
            this.f46469a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            e(bVar, ((Number) obj).longValue(), z12);
            return;
        }
        if (obj instanceof Boolean) {
            a(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z12);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z12 && bArr.length == 0) {
                return;
            }
            i((h(bVar) << 3) | 2);
            i(bArr.length);
            this.f46469a.write(bArr);
            return;
        }
        pk1.c cVar = (pk1.c) this.f46470b.get(obj.getClass());
        if (cVar != null) {
            g(cVar, bVar, obj, z12);
            return;
        }
        pk1.e eVar = (pk1.e) this.f46471c.get(obj.getClass());
        if (eVar != null) {
            g gVar = this.f46473e;
            gVar.f46482a = false;
            gVar.f46484c = bVar;
            gVar.f46483b = z12;
            eVar.encode(obj, gVar);
            return;
        }
        if (obj instanceof b) {
            a(bVar, ((b) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            a(bVar, ((Enum) obj).ordinal(), true);
        } else {
            g(this.f46472d, bVar, obj, z12);
        }
    }

    public final void g(pk1.c cVar, pk1.b bVar, Object obj, boolean z12) throws IOException {
        com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
        aVar.f46464a = 0L;
        try {
            OutputStream outputStream = this.f46469a;
            this.f46469a = aVar;
            try {
                cVar.encode(obj, this);
                this.f46469a = outputStream;
                long j12 = aVar.f46464a;
                aVar.close();
                if (z12 && j12 == 0) {
                    return;
                }
                i((h(bVar) << 3) | 2);
                j(j12);
                cVar.encode(obj, this);
            } catch (Throwable th2) {
                this.f46469a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                aVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void i(int i12) throws IOException {
        while ((i12 & (-128)) != 0) {
            this.f46469a.write((i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            i12 >>>= 7;
        }
        this.f46469a.write(i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
    }

    public final void j(long j12) throws IOException {
        while (((-128) & j12) != 0) {
            this.f46469a.write((((int) j12) & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            j12 >>>= 7;
        }
        this.f46469a.write(((int) j12) & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
    }
}
