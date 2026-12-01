package sp1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImOfficialMessageFragment;
import com.lazada.msg.ui.model.StateData;
import com.lazada.msg.ui.view.StateView;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<StateData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @NotNull
    public final StateView b;

    public interface a {
        void F0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public b(@NotNull ViewGroup viewGroup, @Nullable final ImOfficialMessageFragment imOfficialMessageFragment) {
        super(viewGroup, 2131560134);
        i.f(viewGroup, "parent");
        Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366528);
        i.e(objFindViewById, "itemView.findViewById(R.id.state_view)");
        StateView stateView = (StateView) objFindViewById;
        this.b = stateView;
        stateView.setOnStateClickListener(new StateView.a() { // from class: sp1.a
            @Override // com.lazada.msg.ui.view.StateView.a
            public final void onStateActionClick(View view, int i) {
                b.a0(this.a, imOfficialMessageFragment, view, i);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a0(b bVar, ImOfficialMessageFragment imOfficialMessageFragment, View view, int i) {
        kp1.b bVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085904628")) {
            iSurgeon.surgeon$dispatch("-1085904628", new Object[]{bVar, imOfficialMessageFragment, view, Integer.valueOf(i)});
            return;
        }
        i.f(bVar, "this$0");
        i.f(view, "<anonymous parameter 0>");
        StateData stateData = (StateData) bVar.a;
        if (stateData != null && (bVar2 = stateData.trackData) != null) {
            bVar2.a();
        }
        if (imOfficialMessageFragment != null) {
            imOfficialMessageFragment.F0();
            return;
        }
        a aVarV = bVar.V();
        a aVar = aVarV instanceof a ? aVarV : null;
        if (aVar != null) {
            aVar.F0();
        }
    }

    @Override // pp1.e
    public final void W(RecyclerView.Adapter adapter, StateData stateData, int i) {
        kp1.b bVar;
        StateData stateData2 = stateData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871086559")) {
            iSurgeon.surgeon$dispatch("-1871086559", new Object[]{this, adapter, stateData2, Integer.valueOf(i)});
            return;
        }
        if (stateData2 != null && (bVar = stateData2.trackData) != null) {
            bVar.b();
        }
        this.b.showState(stateData2);
    }
}
