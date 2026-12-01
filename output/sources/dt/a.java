package dt;

import androidx.recyclerview.widget.DiffUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @NotNull
    public static final C0498a f51585d0 = C0498a.f51586a;

    /* JADX INFO: renamed from: dt.a$a, reason: collision with other inner class name */
    public static final class C0498a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ C0498a f51586a = new C0498a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0499a f51587b = new C0499a();

        /* JADX INFO: renamed from: dt.a$a$a, reason: collision with other inner class name */
        public static final class C0499a extends DiffUtil.ItemCallback<a> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(a aVar, a aVar2) {
                a oldItem = aVar;
                a newItem = aVar2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-330254759")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-330254759", new Object[]{this, oldItem, newItem})).booleanValue();
                }
                i.f(oldItem, "oldItem");
                i.f(newItem, "newItem");
                try {
                    return oldItem.sameContent(newItem);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    ke.i.u("anc_error", i0.k(new Pair("type", "SameContentError"), new Pair("old_viewTypeId", oldItem.getViewTypeId()), new Pair("new_viewTypeId", newItem.getViewTypeId()), new Pair("errorMessage", th2.getMessage())));
                    return false;
                }
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(a aVar, a aVar2) {
                a oldItem = aVar;
                a newItem = aVar2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1864473315")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1864473315", new Object[]{this, oldItem, newItem})).booleanValue();
                }
                i.f(oldItem, "oldItem");
                i.f(newItem, "newItem");
                return oldItem.sameItem(newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(a aVar, a aVar2) {
                a oldItem = aVar;
                a newItem = aVar2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1823198020")) {
                    return iSurgeon.surgeon$dispatch("-1823198020", new Object[]{this, oldItem, newItem});
                }
                i.f(oldItem, "oldItem");
                i.f(newItem, "newItem");
                return oldItem.getChangePayload(newItem);
            }
        }

        @NotNull
        public final DiffUtil.ItemCallback<a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1934635659") ? (DiffUtil.ItemCallback) iSurgeon.surgeon$dispatch("-1934635659", new Object[]{this}) : f51587b;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static Object a(@NotNull IAncItemModel iAncItemModel, @NotNull a other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1544159038")) {
                return iSurgeon.surgeon$dispatch("1544159038", new Object[]{iAncItemModel, other});
            }
            i.f(iAncItemModel, "this");
            i.f(other, "other");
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
            return (stickyInfo == null || (strC = stickyInfo.c()) == null) ? ProtocolConst.VAL_CORNER_TYPE_TOP : strC;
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
