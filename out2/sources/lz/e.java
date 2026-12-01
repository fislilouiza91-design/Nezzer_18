package lz;

import aa0.z0;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface e {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HomeCategoryTabBarView a;
        public final int b;
        public final int c;
        public final boolean d;

        public a(@NotNull HomeCategoryTabBarView homeCategoryTabBarView, int i, int i2, boolean z) {
            i.f(homeCategoryTabBarView, "view");
            this.a = homeCategoryTabBarView;
            this.b = i;
            this.c = i2;
            this.d = z;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1760707759") ? ((Integer) iSurgeon.surgeon$dispatch("1760707759", new Object[]{this})).intValue() : this.c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "181351314") ? ((Integer) iSurgeon.surgeon$dispatch("181351314", new Object[]{this})).intValue() : this.b;
        }

        @NotNull
        public final View c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1852107140") ? (View) iSurgeon.surgeon$dispatch("1852107140", new Object[]{this}) : this.a;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-469117214") ? ((Boolean) iSurgeon.surgeon$dispatch("-469117214", new Object[]{this})).booleanValue() : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "815853422")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("815853422", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "715489061")) {
                return ((Integer) iSurgeon.surgeon$dispatch("715489061", new Object[]{this})).intValue();
            }
            int iHashCode = ((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31;
            boolean z = this.d;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "633328511")) {
                return (String) iSurgeon.surgeon$dispatch("633328511", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HomeCategoryTabResult(view=");
            sb.append(this.a);
            sb.append(", recommendTabHeightPx=");
            sb.append(this.b);
            sb.append(", homeCategoryTabHeightPx=");
            sb.append(this.c);
            sb.append(", isStickTop=");
            return androidx.recyclerview.widget.c.c(sb, this.d, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a;

        @NotNull
        public final Rect b;

        @Nullable
        public final String c;

        public b(@NotNull Rect rect, @NotNull Rect rect2, @Nullable String str) {
            this.a = rect;
            this.b = rect2;
            this.c = str;
        }

        @NotNull
        public final Rect a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-936574080") ? (Rect) iSurgeon.surgeon$dispatch("-936574080", new Object[]{this}) : this.a;
        }

        @NotNull
        public final Rect b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "567468457") ? (Rect) iSurgeon.surgeon$dispatch("567468457", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1372755535") ? (String) iSurgeon.surgeon$dispatch("1372755535", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "830809194")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("830809194", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1294674977")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1294674977", new Object[]{this})).intValue();
            }
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            String str = this.c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1096957443")) {
                return (String) iSurgeon.surgeon$dispatch("1096957443", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("WaterfallMotionTarget(cardRect=");
            sb.append(this.a);
            sb.append(", imageRect=");
            sb.append(this.b);
            sb.append(", matchKey=");
            return z0.b(sb, this.c, ')');
        }
    }

    @Nullable
    a a(@NotNull Context context);

    @Nullable
    b b(int i, int i2);

    void c(int i, @Nullable JSONObject jSONObject, @Nullable String str, boolean z);

    @NotNull
    List<IAncItemModel> d(@NotNull JSONArray jSONArray);

    @NotNull
    List<IAncItemModel> e();

    void f();

    void g(@Nullable nt.f fVar);
}
