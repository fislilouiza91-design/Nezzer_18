package dt;

import androidx.recyclerview.widget.DiffUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {

    @NotNull
    public static final C0102a d0 = C0102a.a;

    /* JADX INFO: renamed from: dt.a$a, reason: collision with other inner class name */
    public static final class C0102a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ C0102a a = new C0102a();

        @NotNull
        public static final C0103a b = new C0103a();

        /* JADX INFO: renamed from: dt.a$a$a, reason: collision with other inner class name */
        public static final class C0103a extends DiffUtil.ItemCallback<a> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final boolean areContentsTheSame(Object obj, Object obj2) {
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-330254759")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-330254759", new Object[]{this, aVar, aVar2})).booleanValue();
                }
                i.f(aVar, "oldItem");
                i.f(aVar2, "newItem");
                try {
                    return aVar.sameContent(aVar2);
                } catch (Throwable th) {
                    th.printStackTrace();
                    ke.i.u("anc_error", i0.k(new Pair[]{new Pair("type", "SameContentError"), new Pair("old_viewTypeId", aVar.getViewTypeId()), new Pair("new_viewTypeId", aVar2.getViewTypeId()), new Pair("errorMessage", th.getMessage())}));
                    return false;
                }
            }

            public final boolean areItemsTheSame(Object obj, Object obj2) {
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1864473315")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1864473315", new Object[]{this, aVar, aVar2})).booleanValue();
                }
                i.f(aVar, "oldItem");
                i.f(aVar2, "newItem");
                return aVar.sameItem(aVar2);
            }

            public final Object getChangePayload(Object obj, Object obj2) {
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1823198020")) {
                    return iSurgeon.surgeon$dispatch("-1823198020", new Object[]{this, aVar, aVar2});
                }
                i.f(aVar, "oldItem");
                i.f(aVar2, "newItem");
                return aVar.getChangePayload(aVar2);
            }
        }

        @NotNull
        public final DiffUtil.ItemCallback<a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1934635659") ? (DiffUtil.ItemCallback) iSurgeon.surgeon$dispatch("-1934635659", new Object[]{this}) : b;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static Object a(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1544159038")) {
                return iSurgeon.surgeon$dispatch("1544159038", new Object[]{iAncItemModel, aVar});
            }
            i.f(iAncItemModel, "this");
            i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            return null;
        }

        public static boolean b(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "188146671")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("188146671", new Object[]{iAncItemModel})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            d stickyInfo = iAncItemModel.getStickyInfo();
            return stickyInfo != null && stickyInfo.d();
        }

        public static boolean c(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1613007497")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1613007497", new Object[]{iAncItemModel, aVar})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            return false;
        }

        public static boolean d(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "649350727")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("649350727", new Object[]{iAncItemModel, aVar})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            return false;
        }

        public static int e(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-299530475")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-299530475", new Object[]{iAncItemModel})).intValue();
            }
            i.f(iAncItemModel, "this");
            d stickyInfo = iAncItemModel.getStickyInfo();
            if (stickyInfo == null) {
                return 0;
            }
            return stickyInfo.a();
        }

        public static int f(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014121628")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2014121628", new Object[]{iAncItemModel})).intValue();
            }
            i.f(iAncItemModel, "this");
            d stickyInfo = iAncItemModel.getStickyInfo();
            if (stickyInfo == null) {
                return 0;
            }
            return stickyInfo.b();
        }

        @NotNull
        public static String g(@NotNull IAncItemModel iAncItemModel) {
            String strC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1197938661")) {
                return (String) iSurgeon.surgeon$dispatch("1197938661", new Object[]{iAncItemModel});
            }
            i.f(iAncItemModel, "this");
            d stickyInfo = iAncItemModel.getStickyInfo();
            return (stickyInfo == null || (strC = stickyInfo.c()) == null) ? "top" : strC;
        }
    }

    @Nullable
    Object getChangePayload(@NotNull a aVar);

    @Nullable
    d getStickyInfo();

    @NotNull
    String getViewTypeId();

    boolean isSticky();

    boolean sameContent(@NotNull a aVar);

    boolean sameItem(@NotNull a aVar);
}
