package gw1;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final a H;
    public static final a I;
    public static final a J;
    public static final a K;
    public static final a L;
    public static final a M;
    public static final a N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f54026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f54027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f54028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0575b f54029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0575b f54030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0575b f54031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f54032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f54033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f54034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f54035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f54036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f54037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f54038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f54039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f54040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0575b f54041p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f54042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f54043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f54044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f54045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f54046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f54047v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f54048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f54049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f54050y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f54051z;

    public static class a extends c<Boolean> {
        @NotNull
        public final Boolean c(int i12) {
            return Boolean.valueOf((i12 & (1 << this.f54053a)) != 0);
        }
    }

    /* JADX INFO: renamed from: gw1.b$b, reason: collision with other inner class name */
    public static class C0575b<E extends kotlin.reflect.jvm.internal.impl.protobuf.g.a> extends c<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f54052c;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0575b(int i12, E[] eArr) {
            if (eArr == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            }
            int i13 = 1;
            int length = eArr.length - 1;
            if (length != 0) {
                for (int i14 = 31; i14 >= 0; i14--) {
                    if (((1 << i14) & length) != 0) {
                        i13 = 1 + i14;
                    }
                }
                throw new IllegalStateException("Empty enum: " + eArr.getClass());
            }
            super(i12, i13);
            this.f54052c = eArr;
        }

        @Nullable
        public final Object c(int i12) {
            int i13 = (1 << this.f54054b) - 1;
            int i14 = this.f54053a;
            int i15 = (i12 & (i13 << i14)) >> i14;
            for (E e12 : this.f54052c) {
                if (e12.getNumber() == i15) {
                    return e12;
                }
            }
            return null;
        }
    }

    public static abstract class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54054b;

        public c(int i12, int i13) {
            this.f54053a = i12;
            this.f54054b = i13;
        }

        public static a a(c<?> cVar) {
            return new a(cVar.f54053a + cVar.f54054b, 1);
        }

        public static a b() {
            return new a(0, 1);
        }
    }

    static {
        a aVarB = c.b();
        f54026a = aVarB;
        f54027b = c.a(aVarB);
        a aVarB2 = c.b();
        f54028c = aVarB2;
        ProtoBuf$Visibility[] protoBuf$VisibilityArrValues = ProtoBuf$Visibility.values();
        int i12 = aVarB2.f54053a + aVarB2.f54054b;
        C0575b c0575b = new C0575b(i12, protoBuf$VisibilityArrValues);
        f54029d = c0575b;
        ProtoBuf$Modality[] protoBuf$ModalityArrValues = ProtoBuf$Modality.values();
        int i13 = i12 + c0575b.f54054b;
        C0575b c0575b2 = new C0575b(i13, protoBuf$ModalityArrValues);
        f54030e = c0575b2;
        ProtoBuf$Class.Kind[] kindArrValues = ProtoBuf$Class.Kind.values();
        int i14 = c0575b2.f54054b;
        C0575b c0575b3 = new C0575b(i13 + i14, kindArrValues);
        f54031f = c0575b3;
        a aVarA = c.a(c0575b3);
        f54032g = aVarA;
        a aVarA2 = c.a(aVarA);
        f54033h = aVarA2;
        a aVarA3 = c.a(aVarA2);
        f54034i = aVarA3;
        a aVarA4 = c.a(aVarA3);
        f54035j = aVarA4;
        a aVarA5 = c.a(aVarA4);
        f54036k = aVarA5;
        a aVarA6 = c.a(aVarA5);
        f54037l = aVarA6;
        f54038m = c.a(aVarA6);
        a aVarA7 = c.a(c0575b);
        f54039n = aVarA7;
        f54040o = c.a(aVarA7);
        C0575b c0575b4 = new C0575b(i13 + i14, ProtoBuf$MemberKind.values());
        f54041p = c0575b4;
        a aVarA8 = c.a(c0575b4);
        f54042q = aVarA8;
        a aVarA9 = c.a(aVarA8);
        f54043r = aVarA9;
        a aVarA10 = c.a(aVarA9);
        f54044s = aVarA10;
        a aVarA11 = c.a(aVarA10);
        f54045t = aVarA11;
        a aVarA12 = c.a(aVarA11);
        f54046u = aVarA12;
        a aVarA13 = c.a(aVarA12);
        f54047v = aVarA13;
        a aVarA14 = c.a(aVarA13);
        f54048w = aVarA14;
        f54049x = c.a(aVarA14);
        a aVarA15 = c.a(c0575b4);
        f54050y = aVarA15;
        a aVarA16 = c.a(aVarA15);
        f54051z = aVarA16;
        a aVarA17 = c.a(aVarA16);
        A = aVarA17;
        a aVarA18 = c.a(aVarA17);
        B = aVarA18;
        a aVarA19 = c.a(aVarA18);
        C = aVarA19;
        a aVarA20 = c.a(aVarA19);
        D = aVarA20;
        a aVarA21 = c.a(aVarA20);
        E = aVarA21;
        a aVarA22 = c.a(aVarA21);
        F = aVarA22;
        G = c.a(aVarA22);
        a aVarA23 = c.a(aVarB2);
        H = aVarA23;
        a aVarA24 = c.a(aVarA23);
        I = aVarA24;
        J = c.a(aVarA24);
        a aVarA25 = c.a(c0575b2);
        K = aVarA25;
        a aVarA26 = c.a(aVarA25);
        L = aVarA26;
        M = c.a(aVarA26);
        N = c.b();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public static /* synthetic */ void a(int i12) {
        Object[] objArr = new Object[3];
        if (i12 == 1) {
            objArr[0] = "modality";
        } else if (i12 == 2) {
            objArr[0] = "kind";
        } else if (i12 == 5) {
            objArr[0] = "modality";
        } else if (i12 == 6) {
            objArr[0] = "memberKind";
        } else if (i12 == 8) {
            objArr[0] = "modality";
        } else if (i12 == 9) {
            objArr[0] = "memberKind";
        } else if (i12 != 11) {
            objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i12) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
