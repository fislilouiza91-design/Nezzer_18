package s61;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c extends androidx.fragment.app.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145739804")) {
            iSurgeon.surgeon$dispatch("1145739804", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
        }
    }

    public final void onAttach(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005533068")) {
            iSurgeon.surgeon$dispatch("-2005533068", new Object[]{this, context});
        } else {
            super.onAttach(context);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-751106057")) {
            iSurgeon.surgeon$dispatch("-751106057", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
        }
    }

    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734226640") ? (Dialog) iSurgeon.surgeon$dispatch("1734226640", new Object[]{this, bundle}) : super.onCreateDialog(bundle);
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1274573011") ? (View) iSurgeon.surgeon$dispatch("-1274573011", new Object[]{this, layoutInflater, viewGroup, bundle}) : super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641408777")) {
            iSurgeon.surgeon$dispatch("-641408777", new Object[]{this});
        } else {
            super/*androidx.fragment.app.Fragment*/.onDestroy();
        }
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450414318")) {
            iSurgeon.surgeon$dispatch("-1450414318", new Object[]{this});
        } else {
            super.onDestroyView();
        }
    }

    public final void onDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245469242")) {
            iSurgeon.surgeon$dispatch("-245469242", new Object[]{this});
        } else {
            super.onDetach();
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745193083")) {
            iSurgeon.surgeon$dispatch("1745193083", new Object[]{this});
        } else {
            super/*androidx.fragment.app.Fragment*/.onPause();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85802772")) {
            iSurgeon.surgeon$dispatch("-85802772", new Object[]{this});
        } else {
            super/*androidx.fragment.app.Fragment*/.onResume();
        }
    }

    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788297871")) {
            iSurgeon.surgeon$dispatch("1788297871", new Object[]{this});
        } else {
            super.onStart();
        }
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871599095")) {
            iSurgeon.surgeon$dispatch("1871599095", new Object[]{this});
        } else {
            super.onStop();
        }
    }
}
