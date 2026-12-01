package com.lazada.msg.ui.fragment;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public boolean b;

    public final void a(b bVar, boolean z) {
        FragmentActivity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433982966")) {
            iSurgeon.surgeon$dispatch("-433982966", new Object[]{this, bVar, Boolean.valueOf(z)});
            return;
        }
        try {
            boolean zIsHidden = bVar.isHidden();
            StringBuilder sb = new StringBuilder();
            sb.append(bVar.getClass().getSimpleName());
            sb.append(" changeHidden, ");
            sb.append(zIsHidden);
            sb.append(" --> ");
            sb.append(!z);
            MessageLog.d("pageTrack", sb.toString());
            if (!km1.a.b().e() || (activity = bVar.getActivity()) == null || activity.getSupportFragmentManager() == null) {
                return;
            }
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
            if (z) {
                bVar2.m(bVar);
            } else {
                bVar2.h(bVar);
            }
            bVar2.o(true);
        } catch (Exception e) {
            MessageLog.e("pageTrack", e, new Object[0]);
        }
    }

    public final void b(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226557142")) {
            iSurgeon.surgeon$dispatch("226557142", new Object[]{this, bVar});
        } else {
            if (!this.a || this.b) {
                return;
            }
            this.b = true;
            a(bVar, bVar.getUserVisibleHint());
        }
    }

    public final void c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609397205")) {
            iSurgeon.surgeon$dispatch("1609397205", new Object[]{this, bVar});
            return;
        }
        this.a = true;
        if (bVar.isResumed()) {
            a(bVar, bVar.getUserVisibleHint());
        }
    }
}
