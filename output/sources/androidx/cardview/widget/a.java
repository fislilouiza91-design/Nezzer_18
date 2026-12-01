package androidx.cardview.widget;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public final class a {
    public static c a(b bVar) {
        return (c) ((CardView.a) bVar).f1312a;
    }

    public final void b(b bVar, float f12) {
        c cVarA = a(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean preventCornerOverlap = CardView.this.getPreventCornerOverlap();
        if (f12 != cVarA.f1318e || cVarA.f1319f != useCompatPadding || cVarA.f1320g != preventCornerOverlap) {
            cVarA.f1318e = f12;
            cVarA.f1319f = useCompatPadding;
            cVarA.f1320g = preventCornerOverlap;
            cVarA.b(null);
            cVarA.invalidateSelf();
        }
        c(bVar);
    }

    public final void c(b bVar) {
        CardView.a aVar = (CardView.a) bVar;
        if (!CardView.this.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f12 = a(bVar).f1318e;
        float f13 = a(bVar).f1314a;
        CardView cardView = CardView.this;
        int iCeil = (int) Math.ceil(d.a(f12, f13, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(d.b(f12, f13, cardView.getPreventCornerOverlap()));
        aVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
