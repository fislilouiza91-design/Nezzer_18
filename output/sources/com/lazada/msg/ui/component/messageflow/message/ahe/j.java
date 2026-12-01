package com.lazada.msg.ui.component.messageflow.message.ahe;

import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.a f47908a = new androidx.collection.a();

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591944173")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591944173", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        a aVar = (a) this.f47908a.get(aHETemplateItem.getIdentifier());
        if (aVar == null) {
            return true;
        }
        return aVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730130723")) {
            iSurgeon.surgeon$dispatch("-730130723", new Object[]{this, aHETemplateItem});
            return;
        }
        androidx.collection.a aVar = this.f47908a;
        a aVar2 = (a) aVar.get(aHETemplateItem.getIdentifier());
        if (aVar2 == null) {
            aVar.put(aHETemplateItem.getIdentifier(), new a(0));
        } else {
            aVar2.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935098526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("935098526", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        androidx.collection.a aVar = this.f47908a;
        a aVar2 = (a) aVar.get(aHETemplateItem.getIdentifier());
        if (aVar2 != null) {
            aVar2.b();
            boolean zA = aVar2.a();
            if (zA) {
                aVar2.c();
            }
            return zA;
        }
        a aVar3 = new a(0);
        boolean zA2 = aVar3.a();
        if (zA2) {
            aVar3.c();
        }
        aVar.put(aHETemplateItem.getIdentifier(), aVar3);
        return zA2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746981186")) {
            iSurgeon.surgeon$dispatch("-1746981186", new Object[]{this, aHETemplateItem});
            return;
        }
        androidx.collection.a aVar = this.f47908a;
        a aVar2 = (a) aVar.get(aHETemplateItem.getIdentifier());
        if (aVar2 == null) {
            aVar.put(aHETemplateItem.getIdentifier(), new a());
        } else {
            aVar2.c();
        }
    }

    public final void e(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059978429")) {
            iSurgeon.surgeon$dispatch("2059978429", new Object[]{this, aHETemplateItem});
        } else {
            this.f47908a.remove(aHETemplateItem.getIdentifier());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612134361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1612134361", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        androidx.collection.a aVar = this.f47908a;
        a aVar2 = (a) aVar.get(aHETemplateItem.getIdentifier());
        if (aVar2 == null) {
            aVar.put(aHETemplateItem.getIdentifier(), new a());
            return true;
        }
        boolean zA = aVar2.a();
        if (zA) {
            aVar2.c();
        }
        return zA;
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f47911c;

        public a() {
            this.f47910b = true;
            this.f47911c = System.currentTimeMillis();
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1541629213")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1541629213", new Object[]{this})).booleanValue();
            }
            if (this.f47910b && System.currentTimeMillis() - this.f47911c > WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                b();
            }
            return this.f47909a <= 3 && !this.f47910b;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2032651308")) {
                iSurgeon.surgeon$dispatch("-2032651308", new Object[]{this});
            } else if (this.f47910b) {
                this.f47910b = false;
                this.f47909a++;
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-596239801")) {
                iSurgeon.surgeon$dispatch("-596239801", new Object[]{this});
            } else {
                if (this.f47910b) {
                    return;
                }
                this.f47910b = true;
                this.f47911c = System.currentTimeMillis();
            }
        }

        public a(int i12) {
            this.f47909a = 1;
        }
    }
}
