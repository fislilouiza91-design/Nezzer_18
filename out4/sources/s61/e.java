package s61;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e extends Fragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Handler a = new Handler();

    public final void E2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227726098")) {
            iSurgeon.surgeon$dispatch("1227726098", new Object[]{this, "", str});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = activity.getString(2131890950);
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("");
            builder.setMessage(str);
            builder.setCancelable(true);
            builder.setPositiveButton(string, new d());
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(true);
            try {
                alertDialogCreate.show();
            } catch (Exception e) {
                dm.j.a("SkyBaseFragment_showFailedDialog_error", e);
            }
        }
    }

    public final void F2(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855522432")) {
            iSurgeon.surgeon$dispatch("1855522432", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Toast.makeText(activity.getApplicationContext(), i, i2).show();
        }
    }

    public final void G2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930275417")) {
            iSurgeon.surgeon$dispatch("930275417", new Object[]{this, str, 0});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Toast.makeText(activity.getApplicationContext(), str, 0).show();
        }
    }

    public final boolean isAlive() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974690347")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("974690347", new Object[]{this})).booleanValue();
        }
        FragmentActivity activity = getActivity();
        return (activity == null || activity.isFinishing() || isRemoving() || isDetached()) ? false : true;
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326737796")) {
            iSurgeon.surgeon$dispatch("326737796", new Object[]{this, bundle});
            return;
        }
        com.aliexpress.service.utils.l.e("SkyBaseFragment", "onActivityCreated " + this, new Object[0]);
        super.onActivityCreated(bundle);
    }

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345008241")) {
            iSurgeon.surgeon$dispatch("-1345008241", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        com.aliexpress.service.utils.l.e("SkyBaseFragment", "onCreate " + this, new Object[0]);
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988388203")) {
            return (View) iSurgeon.surgeon$dispatch("-1988388203", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        com.aliexpress.service.utils.l.e("SkyBaseFragment", "onCreateView " + this, new Object[0]);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365077361")) {
            iSurgeon.surgeon$dispatch("-365077361", new Object[]{this});
            return;
        }
        super.onDestroy();
        com.aliexpress.service.utils.l.e("SkyBaseFragment", "onDestroy " + this, new Object[0]);
    }

    public final void postDelayed(Runnable runnable, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612966046")) {
            iSurgeon.surgeon$dispatch("612966046", new Object[]{this, runnable, 3000L});
        } else {
            this.a.postDelayed(runnable, 3000L);
        }
    }
}
