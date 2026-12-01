package com.aliexpress.service.task.task.async;

import b61.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f39265a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<d> f39266b = new ArrayList<>();

    public final void a(hc.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216311633")) {
            iSurgeon.surgeon$dispatch("-1216311633", new Object[]{this, dVar});
            return;
        }
        synchronized (this.f39266b) {
            try {
                if (!this.f39266b.contains(dVar)) {
                    this.f39266b.add(dVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225836047")) {
            iSurgeon.surgeon$dispatch("-1225836047", new Object[]{this});
            return;
        }
        for (PriorityAsyncTask priorityAsyncTask : this.f39265a) {
            if (priorityAsyncTask != null && priorityAsyncTask.c() && priorityAsyncTask.b() != PriorityAsyncTask.Status.FINISHED) {
                priorityAsyncTask.a();
            }
        }
        this.f39265a.clear();
        synchronized (this.f39266b) {
            try {
                for (d dVar : this.f39266b) {
                    if (dVar != null) {
                        dVar.c();
                    }
                }
                this.f39266b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(hc.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960006449")) {
            iSurgeon.surgeon$dispatch("-960006449", new Object[]{this, dVar});
            return;
        }
        synchronized (this.f39266b) {
            this.f39266b.remove(dVar);
        }
    }
}
