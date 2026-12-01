package gw1;

import com.taobao.ju.track.impl.TrackImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.k;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n5343#2,7:102\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n*L\n73#1:102,7\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final int[] f54021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<Integer> f54025e;

    public a(@NotNull int... numbers) {
        List<Integer> listI0;
        kotlin.jvm.internal.i.f(numbers, "numbers");
        this.f54021a = numbers;
        Integer numO = o.o(numbers, 0);
        this.f54022b = numO != null ? numO.intValue() : -1;
        Integer numO2 = o.o(numbers, 1);
        this.f54023c = numO2 != null ? numO2.intValue() : -1;
        Integer numO3 = o.o(numbers, 2);
        this.f54024d = numO3 != null ? numO3.intValue() : -1;
        if (numbers.length <= 3) {
            listI0 = EmptyList.INSTANCE;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(android.taobao.windvane.webview.c.a(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            listI0 = y.i0(new k(numbers).subList(3, numbers.length));
        }
        this.f54025e = listI0;
    }

    public final boolean a(int i12, int i13, int i14) {
        int i15 = this.f54022b;
        if (i15 > i12) {
            return true;
        }
        if (i15 < i12) {
            return false;
        }
        int i16 = this.f54023c;
        if (i16 > i13) {
            return true;
        }
        return i16 >= i13 && this.f54024d >= i14;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f54022b == aVar.f54022b && this.f54023c == aVar.f54023c && this.f54024d == aVar.f54024d && kotlin.jvm.internal.i.a(this.f54025e, aVar.f54025e);
    }

    public final int hashCode() {
        int i12 = this.f54022b;
        int i13 = (i12 * 31) + this.f54023c + i12;
        int i14 = (i13 * 31) + this.f54024d + i13;
        return this.f54025e.hashCode() + (i14 * 31) + i14;
    }

    @NotNull
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i12 : this.f54021a) {
            if (i12 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i12));
        }
        return arrayList.isEmpty() ? "unknown" : y.N(arrayList, TrackImpl.PARAM_INTERNAL_SPM_SPLIT, null, null, null, 62);
    }
}
