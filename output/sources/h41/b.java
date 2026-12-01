package h41;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.model.MergeAccountModel;
import com.aliexpress.module.view.im.z;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.model.TrackPayload;
import com.lazada.msg.ui.model.TypeData;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import pp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends qp1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final z f54386a;

    public interface a {
    }

    /* JADX INFO: renamed from: h41.b$b, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nMergeAccountDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeAccountDelegate.kt\ncom/aliexpress/module/view/im/adapter/viewholder/delegate/MergeAccountDelegate$ViewHolder\n+ 2 RecyclerView.kt\ncom/lazada/msg/ui/util/RecyclerViewKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,64:1\n44#2:65\n262#3,2:66\n*S KotlinDebug\n*F\n+ 1 MergeAccountDelegate.kt\ncom/aliexpress/module/view/im/adapter/viewholder/delegate/MergeAccountDelegate$ViewHolder\n*L\n38#1:65\n44#1:66,2\n*E\n"})
    public static final class C0583b extends e<MergeAccountModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final z f54387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final RecyclerView f54388c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0583b(@NotNull ViewGroup parent, @NotNull z mListener) {
            super(parent, 2131559839);
            i.f(parent, "parent");
            i.f(mListener, "mListener");
            this.f54387b = mListener;
            View viewFindViewById = this.itemView.findViewById(2131365750);
            i.e(viewFindViewById, "itemView.findViewById(R.id.recycler_view)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.f54388c = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            recyclerView.setAdapter(new f41.e(mListener));
        }

        @Override // pp1.e
        public final void J() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-513294600")) {
                iSurgeon.surgeon$dispatch("-513294600", new Object[]{this});
                return;
            }
            super.J();
            View itemView = this.itemView;
            i.e(itemView, "itemView");
            this.f54387b.Z2(itemView);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pp1.e
        public final void W(RecyclerView.Adapter adapter, MergeAccountModel mergeAccountModel, int i12) {
            MergeAccountModel mergeAccountModel2 = mergeAccountModel;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-320148388")) {
                iSurgeon.surgeon$dispatch("-320148388", new Object[]{this, adapter, mergeAccountModel2, Integer.valueOf(i12)});
                return;
            }
            if (mergeAccountModel2 == null) {
                return;
            }
            boolean zA = i.a((MergeAccountModel) this.f65943a, mergeAccountModel2);
            RecyclerView recyclerView = this.f54388c;
            if (zA) {
                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, adapter2.getItemCount(), new TrackPayload());
                }
            } else {
                RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
                if (!(adapter3 instanceof f41.e)) {
                    adapter3 = null;
                }
                f41.e eVar = (f41.e) adapter3;
                if (eVar != null) {
                    eVar.p(mergeAccountModel2.mergeAccounts);
                }
            }
            View itemView = this.itemView;
            i.e(itemView, "itemView");
            k<ConversationViewModel> kVar = mergeAccountModel2.mergeAccounts;
            itemView.setVisibility((kVar == null || kVar.isEmpty()) ? 8 : 0);
        }

        @Override // pp1.e
        public final void z() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1783650581")) {
                iSurgeon.surgeon$dispatch("1783650581", new Object[]{this});
                return;
            }
            super.z();
            View itemView = this.itemView;
            i.e(itemView, "itemView");
            this.f54387b.Y2(itemView);
        }
    }

    public b(@NotNull z zVar) {
        this.f54386a = zVar;
    }

    @Override // qp1.a
    @NotNull
    public final e<? extends TypeData> a(@NotNull ViewGroup parent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528882216")) {
            return (e) iSurgeon.surgeon$dispatch("-528882216", new Object[]{this, parent, Integer.valueOf(i12)});
        }
        i.f(parent, "parent");
        return new C0583b(parent, this.f54386a);
    }
}
