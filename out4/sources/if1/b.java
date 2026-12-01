package if1;

import com.bumptech.glide.load.DecodeFormat;
import gf1.i;
import java.util.HashMap;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public final i a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.d b;
    public a c;

    public b(i iVar, com.bumptech.glide.load.engine.bitmap_recycle.d dVar, DecodeFormat decodeFormat) {
        this.a = iVar;
        this.b = dVar;
    }

    public final void a(d.a... aVarArr) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.h = true;
        }
        int length = aVarArr.length;
        d[] dVarArr = new d[length];
        if (aVarArr.length > 0) {
            d.a aVar2 = aVarArr[0];
            throw null;
        }
        i iVar = this.a;
        long maxSize = iVar.getMaxSize() - iVar.getCurrentSize();
        com.bumptech.glide.load.engine.bitmap_recycle.d dVar = this.b;
        long maxSize2 = dVar.getMaxSize() + maxSize;
        for (int i = 0; i < length; i++) {
            dVarArr[i].getClass();
        }
        float f = 0;
        float f2 = maxSize2 / f;
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < length; i2++) {
            d dVar2 = dVarArr[i2];
            dVar2.getClass();
            int iRound = Math.round(f2 * f);
            m.d(null);
            map.put(dVar2, Integer.valueOf(iRound / 0));
        }
        a aVar3 = new a(dVar, iVar, new c(map));
        this.c = aVar3;
        m.j(aVar3);
    }
}
