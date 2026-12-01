package com.aliexpress.framework.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.service.utils.l;
import dh0.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AEBasicDialogFragment extends BaseBusinessDialogFragment implements c61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.aliexpress.service.task.task.async.a f27413e = new com.aliexpress.service.task.task.async.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f27414f = new Handler(new a());

    public class a implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            AEBasicDialogFragment aEBasicDialogFragment = AEBasicDialogFragment.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1454595601")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1454595601", new Object[]{this, message})).booleanValue();
            }
            try {
                if (y51.c.b().a().isDebug() && s.b()) {
                    s.a(aEBasicDialogFragment.getView(), s.f51351b);
                    aEBasicDialogFragment.f27414f.sendEmptyMessageDelayed(1, 5000L);
                }
            } catch (Exception unused) {
            }
            return true;
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "466318541")) {
                iSurgeon.surgeon$dispatch("466318541", new Object[]{this});
            } else {
                s.a(AEBasicDialogFragment.this.getView(), s.f51351b);
            }
        }
    }

    public interface c {
        void onDialogFragmentClose();
    }

    @Override // c61.a
    public final com.aliexpress.service.task.task.async.a getTaskManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-285699817") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("-285699817", new Object[]{this}) : this.f27413e;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325799204")) {
            iSurgeon.surgeon$dispatch("325799204", new Object[]{this, bundle});
            return;
        }
        try {
            super.onActivityCreated(bundle);
            if (y51.c.b().a().isDebug() && s.b()) {
                this.f27414f.postDelayed(new b(), AEDetailVideoControllerView.ControllAutoHideDuration);
            }
        } catch (Exception e12) {
            l.d("AEBasicDialogFragment", e12, new Object[0]);
        }
    }

    @Override // tf0.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035422993")) {
            iSurgeon.surgeon$dispatch("-1035422993", new Object[]{this});
            return;
        }
        super.onDestroy();
        this.f27413e.b();
        try {
            if (y51.c.b().a().isDebug() && s.b()) {
                this.f27414f.removeMessages(1);
            }
        } catch (Exception e12) {
            l.d("AEBasicDialogFragment", e12, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259304985")) {
            iSurgeon.surgeon$dispatch("-1259304985", new Object[]{this, dialogInterface});
            return;
        }
        super.onDismiss(dialogInterface);
        try {
            LayoutInflater.Factory activity = getActivity();
            if (activity instanceof c) {
                ((c) activity).onDialogFragmentClose();
            }
        } catch (Exception e12) {
            l.d("AEBasicDialogFragment", e12, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.n
    public void show(FragmentManager fragmentManager, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909638290")) {
            iSurgeon.surgeon$dispatch("909638290", new Object[]{this, fragmentManager, str});
            return;
        }
        try {
            super.show(fragmentManager, str);
        } catch (Exception e12) {
            l.d("AEBasicDialogFragment", e12, new Object[0]);
        }
    }
}
