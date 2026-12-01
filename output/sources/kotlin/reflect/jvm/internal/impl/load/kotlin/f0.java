package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.taobao.accs.data.Message;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final f0 f58663k = new f0(false, false, false, false, false, new f0(false, false, false, false, false, null, false, null, null, Message.EXT_HEADER_VALUE_MAX_LEN), false, null, null, 988);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f58667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final f0 f58669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final f0 f58671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final f0 f58672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f58673j;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58674a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f58674a = iArr;
        }
    }

    public f0(boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, f0 f0Var, boolean z17, f0 f0Var2, f0 f0Var3, int i12) {
        z12 = (i12 & 1) != 0 ? true : z12;
        z13 = (i12 & 2) != 0 ? true : z13;
        z14 = (i12 & 4) != 0 ? false : z14;
        z15 = (i12 & 8) != 0 ? false : z15;
        z16 = (i12 & 16) != 0 ? false : z16;
        f0Var = (i12 & 32) != 0 ? null : f0Var;
        z17 = (i12 & 64) != 0 ? true : z17;
        f0Var2 = (i12 & 128) != 0 ? f0Var : f0Var2;
        f0Var3 = (i12 & 256) != 0 ? f0Var : f0Var3;
        boolean z18 = (i12 & 512) == 0;
        this.f58664a = z12;
        this.f58665b = z13;
        this.f58666c = z14;
        this.f58667d = z15;
        this.f58668e = z16;
        this.f58669f = f0Var;
        this.f58670g = z17;
        this.f58671h = f0Var2;
        this.f58672i = f0Var3;
        this.f58673j = z18;
    }
}
