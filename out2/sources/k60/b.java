package k60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.liftbar.AILiftBarView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.material.tabs.TabLayout;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements TabLayout.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AILiftBarView a;

    public b(AILiftBarView aILiftBarView) {
        this.a = aILiftBarView;
    }

    public final void onTabReselected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173373393")) {
            iSurgeon.surgeon$dispatch("-1173373393", new Object[]{this, hVar});
            return;
        }
        if (hVar == null) {
            return;
        }
        AILiftBarView aILiftBarView = this.a;
        AILiftBarView.access$applyTabStyle(aILiftBarView, hVar, true);
        if (aILiftBarView.x) {
            Object obj = hVar.a;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            l<String, kotlin.l> onTabClickListener = aILiftBarView.getOnTabClickListener();
            if (onTabClickListener != null) {
                onTabClickListener.invoke(str);
            }
            AILiftBarView.access$commitElevatorClick(aILiftBarView, str);
        }
    }

    public final void onTabSelected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438742082")) {
            iSurgeon.surgeon$dispatch("1438742082", new Object[]{this, hVar});
            return;
        }
        AILiftBarView aILiftBarView = this.a;
        AILiftBarView.access$applyTabStyle(aILiftBarView, hVar, true);
        if (aILiftBarView.x) {
            Object obj = hVar.a;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            l<String, kotlin.l> onTabClickListener = aILiftBarView.getOnTabClickListener();
            if (onTabClickListener != null) {
                onTabClickListener.invoke(str);
            }
            AILiftBarView.access$commitElevatorClick(aILiftBarView, str);
        }
    }

    public final void onTabUnselected(@Nullable TabLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529712649")) {
            iSurgeon.surgeon$dispatch("529712649", new Object[]{this, hVar});
        } else {
            if (hVar == null) {
                return;
            }
            AILiftBarView.access$applyTabStyle(this.a, hVar, false);
        }
    }
}
