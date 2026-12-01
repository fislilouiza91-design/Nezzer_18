package com.alibaba.aliexpress.gundam.ocean.netscene;

import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList<h> f7845a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f7846a = new i();
    }

    public static i b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423307773") ? (i) iSurgeon.surgeon$dispatch("-1423307773", new Object[0]) : a.f7846a;
    }

    public final void a(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921109056")) {
            iSurgeon.surgeon$dispatch("921109056", new Object[]{this, hVar});
            return;
        }
        if (this.f7845a == null) {
            this.f7845a = new CopyOnWriteArrayList<>();
        }
        this.f7845a.add(hVar);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    @Nullable
    public final g interceptRequest(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533678357")) {
            return (g) iSurgeon.surgeon$dispatch("1533678357", new Object[]{this, eVar});
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return null;
        }
        Iterator<h> it = this.f7845a.iterator();
        while (it.hasNext()) {
            try {
                g gVarInterceptRequest = it.next().interceptRequest(eVar);
                if (gVarInterceptRequest != null) {
                    return gVarInterceptRequest;
                }
            } catch (Throwable unused) {
                l.c("NetworkInterceptor", "interceptRequest error", new Object[0]);
            }
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean interceptStreamRequest(e eVar, nc.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291756063")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("291756063", new Object[]{this, eVar, aVar})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<h> it = this.f7845a.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().interceptStreamRequest(eVar, aVar)) {
                        return true;
                    }
                } catch (Throwable unused) {
                    l.c("NetworkInterceptor", "interceptStreamRequest error", new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean onPostExecute(e eVar, ec.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957489615")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1957489615", new Object[]{this, eVar, fVar})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null) {
            Iterator<h> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().onPostExecute(eVar, fVar)) {
                        return true;
                    }
                } catch (Exception unused) {
                    l.c("NetworkInterceptor", "onPostExecute error", new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean onPostExecuteForStream(e eVar, GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799292899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("799292899", new Object[]{this, eVar, gdmMtopStreamResponse})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null) {
            Iterator<h> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().onPostExecuteForStream(eVar, gdmMtopStreamResponse)) {
                        return true;
                    }
                } catch (Exception unused) {
                    l.c("NetworkInterceptor", "onPostExecute error", new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean onPreExecute(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285706621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1285706621", new Object[]{this, eVar})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null) {
            Iterator<h> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().onPreExecute(eVar)) {
                        return true;
                    }
                } catch (Exception unused) {
                    l.c("NetworkInterceptor", "onPreExecute error", new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean onPostExecute(e eVar, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605667870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1605667870", new Object[]{this, eVar, obj})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null) {
            Iterator<h> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().onPostExecute(eVar, obj)) {
                        return true;
                    }
                } catch (Exception unused) {
                    l.c("NetworkInterceptor", "after PostExecute error", new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.h
    public final boolean onPostExecuteForStream(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089892069")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2089892069", new Object[]{this, eVar})).booleanValue();
        }
        CopyOnWriteArrayList<h> copyOnWriteArrayList = this.f7845a;
        if (copyOnWriteArrayList != null) {
            Iterator<h> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().onPostExecuteForStream(eVar)) {
                        return true;
                    }
                } catch (Exception unused) {
                    l.c("NetworkInterceptor", "onPostExecute error", new Object[0]);
                }
            }
        }
        return false;
    }
}
