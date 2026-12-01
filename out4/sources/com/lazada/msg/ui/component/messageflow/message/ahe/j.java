package com.lazada.msg.ui.component.messageflow.message.ahe;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final androidx.collection.a a = new androidx.collection.a();

    public final boolean a(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591944173")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591944173", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        a aVar = (a) this.a.get(aHETemplateItem.getIdentifier());
        if (aVar == null) {
            return true;
        }
        return aVar.a();
    }

    public final void b(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730130723")) {
            iSurgeon.surgeon$dispatch("-730130723", new Object[]{this, aHETemplateItem});
            return;
        }
        androidx.collection.a aVar = this.a;
        a aVar2 = (a) aVar.get(aHETemplateItem.getIdentifier());
        if (aVar2 == null) {
            aVar.put(aHETemplateItem.getIdentifier(), new a(0));
        } else {
            aVar2.b();
        }
    }

    public final boolean c(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935098526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("935098526", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        androidx.collection.a aVar = this.a;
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

    public final void d(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746981186")) {
            iSurgeon.surgeon$dispatch("-1746981186", new Object[]{this, aHETemplateItem});
            return;
        }
        androidx.collection.a aVar = this.a;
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
            this.a.remove(aHETemplateItem.getIdentifier());
        }
    }

    public final boolean f(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612134361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1612134361", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        androidx.collection.a aVar = this.a;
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
        public int a;
        public boolean b;
        public long c;

        public a() {
            this.b = true;
            this.c = System.currentTimeMillis();
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1541629213")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1541629213", new Object[]{this})).booleanValue();
            }
            if (this.b && System.currentTimeMillis() - this.c > 30000) {
                b();
            }
            return this.a <= 3 && !this.b;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2032651308")) {
                iSurgeon.surgeon$dispatch("-2032651308", new Object[]{this});
            } else if (this.b) {
                this.b = false;
                this.a++;
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-596239801")) {
                iSurgeon.surgeon$dispatch("-596239801", new Object[]{this});
            } else {
                if (this.b) {
                    return;
                }
                this.b = true;
                this.c = System.currentTimeMillis();
            }
        }

        public a(int i) {
            this.a = 1;
        }
    }
}
