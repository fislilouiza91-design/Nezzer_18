package androidx.cardview.widget;

import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
public final class a {
    public static c a(b bVar) {
        return (c) ((CardView.a) bVar).f784a;
    }

    public final void b(b bVar, float f10) {
        c cVarA = a(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean preventCornerOverlap = CardView.this.getPreventCornerOverlap();
        if (f10 != cVarA.f790e || cVarA.f791f != useCompatPadding || cVarA.f792g != preventCornerOverlap) {
            cVarA.f790e = f10;
            cVarA.f791f = useCompatPadding;
            cVarA.f792g = preventCornerOverlap;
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
        float f10 = a(bVar).f790e;
        float f11 = a(bVar).f786a;
        CardView cardView = CardView.this;
        int iCeil = (int) Math.ceil(d.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(d.b(f10, f11, cardView.getPreventCornerOverlap()));
        aVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
