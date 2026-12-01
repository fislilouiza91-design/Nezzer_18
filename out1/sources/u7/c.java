package u7;

import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import dh0.p;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f16438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f16439b;

    public c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h());
        arrayList.add(new a());
        this.f16438a = arrayList;
    }

    public final void a(@Nullable Context context) {
        for (b bVar : this.f16438a) {
            if (bVar.r()) {
                if (bVar instanceof h) {
                    bVar.c(context);
                    return;
                } else {
                    bVar.c(context);
                    return;
                }
            }
        }
    }

    @Nullable
    public final Typeface b(@Nullable Context context) {
        b bVar = this.f16439b;
        if (bVar != null) {
            return bVar.o(context, 0, AEFontType.FONT_FAMILY_REGULAR);
        }
        for (b bVar2 : this.f16438a) {
            if (bVar2.r()) {
                return bVar2.o(context, 0, AEFontType.FONT_FAMILY_REGULAR);
            }
        }
        return null;
    }

    @Nullable
    public final Typeface c(@NotNull Context context, int i10, @NotNull String str) {
        i.g(context, "context");
        i.g(str, "type");
        b bVar = this.f16439b;
        if (bVar != null) {
            return bVar.o(context, i10, str);
        }
        for (b bVar2 : this.f16438a) {
            if (bVar2.r()) {
                return bVar2.o(context, i10, str);
            }
        }
        return null;
    }

    @Nullable
    public final void d() {
        if (p.g()) {
            this.f16439b = null;
            for (b bVar : this.f16438a) {
                if (bVar.r()) {
                    this.f16439b = bVar;
                    return;
                }
            }
        }
    }
}
