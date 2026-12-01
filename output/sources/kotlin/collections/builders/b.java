package kotlin.collections.builders;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.collections.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
public final class b {
    public static final boolean a(Object[] objArr, int i12, int i13, List list) {
        if (i13 == list.size()) {
            for (int i14 = 0; i14 < i13; i14++) {
                if (i.a(objArr[i12 + i14], list.get(i14))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final String b(Object[] objArr, int i12, int i13, f fVar) {
        StringBuilder sb2 = new StringBuilder((i13 * 3) + 2);
        sb2.append("[");
        for (int i14 = 0; i14 < i13; i14++) {
            if (i14 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            Object obj = objArr[i12 + i14];
            if (obj == fVar) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        return gk.b.a(sb2, "]", "toString(...)");
    }

    public static final void c(int i12, int i13, @NotNull Object[] objArr) {
        i.f(objArr, "<this>");
        while (i12 < i13) {
            objArr[i12] = null;
            i12++;
        }
    }
}
