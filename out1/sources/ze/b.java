package ze;

import androidx.annotation.Nullable;
import androidx.fragment.app.g0;
import com.alibaba.aliexpress.painter.cache.preFetch.PainterUrl;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.engine.u;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements gf1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gf1.e f17444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f17445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f17446c;

    public static b c(c cVar, c cVar2, c cVar3, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151677086")) {
            return (b) iSurgeon.surgeon$dispatch("151677086", new Object[]{cVar, cVar2, cVar3, Boolean.valueOf(z10)});
        }
        b bVar = new b();
        bVar.f17444a = new gf1.e(cVar.a(), cVar.b());
        i iVarC = i.c(cVar2.a(), cVar2.b());
        bVar.f17445b = iVarC;
        if (sh0.h.i) {
            bVar.f17446c = i.c(cVar3.a(), cVar3.b());
        }
        bVar.e("mainDisCacheDIr =  " + cVar.a() + "  mainDisCacheSize = " + cVar.b(), null);
        bVar.e("subDisCacheDIr =  " + cVar2.a() + "  mainDisCacheSize = " + cVar2.b(), null);
        bVar.e("gifDisCacheDIr =  " + cVar3.a() + "  mainDisCacheSize = " + cVar3.b(), null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2077853959")) {
            iSurgeon2.surgeon$dispatch("-2077853959", new Object[]{bVar});
            return bVar;
        }
        if (ph0.c.h) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1873257850")) {
                iSurgeon3.surgeon$dispatch("-1873257850", new Object[]{bVar, iVarC, Boolean.TRUE});
                return bVar;
            }
            new Thread(new a(bVar, iVarC)).start();
        }
        return bVar;
    }

    @Nullable
    public final File a(ef1.c cVar) {
        PainterUrl painterUrlB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907780443")) {
            return (File) iSurgeon.surgeon$dispatch("907780443", new Object[]{this, cVar});
        }
        File fileD = d(cVar);
        if (fileD != null) {
            return fileD;
        }
        if (!(cVar instanceof u)) {
            return null;
        }
        u uVar = (u) cVar;
        PainterUrl painterUrl = uVar.d;
        if (!(painterUrl instanceof PainterUrl) || (painterUrlB = painterUrl.b()) == null) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-744736795")) {
            return (File) iSurgeon2.surgeon$dispatch("-744736795", new Object[]{this, uVar, painterUrlB});
        }
        int i10 = uVar.f;
        int i11 = uVar.g;
        ef1.c cVar2 = uVar.d;
        try {
            uVar.f = Integer.MIN_VALUE;
            uVar.g = Integer.MIN_VALUE;
            uVar.d = painterUrlB;
            return d(uVar);
        } finally {
            uVar.f = i10;
            uVar.g = i11;
            uVar.d = cVar2;
        }
    }

    public final void b(ef1.c cVar, com.bumptech.glide.load.engine.e eVar) {
        gf1.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464157940")) {
            iSurgeon.surgeon$dispatch("1464157940", new Object[]{this, cVar, eVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1946766384")) {
            aVar = (gf1.a) iSurgeon2.surgeon$dispatch("-1946766384", new Object[]{this, cVar});
        } else {
            boolean zB = g0.b(cVar);
            if (zB && (((ef1.a) cVar).b instanceof af.c)) {
                f(true, cVar);
                aVar = this.f17445b;
            } else {
                gf1.a aVar2 = this.f17446c;
                if (aVar2 != null && zB && (((ef1.a) cVar).b instanceof af.b)) {
                    f(true, cVar);
                    aVar = aVar2;
                } else {
                    f(false, cVar);
                    aVar = this.f17444a;
                }
            }
        }
        aVar.b(cVar, eVar);
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864154243")) {
            iSurgeon.surgeon$dispatch("864154243", new Object[]{this});
            return;
        }
        this.f17444a.clear();
        this.f17445b.clear();
        i iVar = this.f17446c;
        if (iVar != null) {
            iVar.clear();
        }
    }

    public final File d(ef1.c cVar) {
        File fileA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1882920633")) {
            return (File) iSurgeon.surgeon$dispatch("-1882920633", new Object[]{this, cVar});
        }
        boolean z10 = cVar instanceof ef1.a;
        if (z10 && (((ef1.a) cVar).b instanceof af.c) && (fileA = this.f17445b.a(cVar)) != null) {
            return fileA;
        }
        i iVar = this.f17446c;
        if (iVar != null && z10 && (((ef1.a) cVar).b instanceof af.b)) {
            f(true, cVar);
            File fileA2 = iVar.a(cVar);
            if (fileA2 != null) {
                return fileA2;
            }
        }
        return this.f17444a.a(cVar);
    }

    public final void e(String str, ef1.c cVar) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372436993")) {
            iSurgeon.surgeon$dispatch("-1372436993", new Object[]{this, str, cVar});
            return;
        }
        if (ph0.c.i) {
            if (cVar != null) {
                str2 = " | " + cVar.toString();
            } else {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            System.out.println("disk_opt_tag : " + str + str2);
        }
    }

    public final void f(boolean z10, ef1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068285328")) {
            iSurgeon.surgeon$dispatch("2068285328", new Object[]{this, Boolean.valueOf(z10), cVar});
            return;
        }
        e("--------> use ".concat(z10 ? "SubDisk" : "MainDisk"), cVar);
        if (ph0.a.b().a(z10).a() < 0) {
            ph0.a.b().a(z10).h(System.currentTimeMillis());
        }
    }
}
