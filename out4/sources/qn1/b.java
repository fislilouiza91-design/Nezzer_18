package qn1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.request.SingleRequest;
import rf1.i;
import rf1.j;
import sf1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements j<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public com.bumptech.glide.request.d a;

    @Override // rf1.j
    public final void c(@NonNull SingleRequest singleRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511944066")) {
            iSurgeon.surgeon$dispatch("-511944066", new Object[]{this, singleRequest});
        }
    }

    @Override // rf1.j
    public final void d(@NonNull Object obj, @Nullable f<? super Object> fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129790647")) {
            iSurgeon.surgeon$dispatch("2129790647", new Object[]{this, obj, fVar});
        }
    }

    @Override // rf1.j
    public final void e(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817400074")) {
            iSurgeon.surgeon$dispatch("817400074", new Object[]{this, iVar});
        }
    }

    @Override // rf1.j
    public final void f(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042340390")) {
            iSurgeon.surgeon$dispatch("-1042340390", new Object[]{this, drawable});
        }
    }

    @Override // rf1.j
    @Nullable
    public final com.bumptech.glide.request.d g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "21009878") ? (com.bumptech.glide.request.d) iSurgeon.surgeon$dispatch("21009878", new Object[]{this}) : this.a;
    }

    @Override // rf1.j
    public final void h(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418322511")) {
            iSurgeon.surgeon$dispatch("418322511", new Object[]{this, drawable});
        }
    }

    @Override // rf1.j
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329619350")) {
            iSurgeon.surgeon$dispatch("-1329619350", new Object[]{this, dVar});
        } else {
            this.a = dVar;
        }
    }

    @Override // rf1.j
    public final void j(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462088090")) {
            iSurgeon.surgeon$dispatch("462088090", new Object[]{this, drawable});
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45810665")) {
            iSurgeon.surgeon$dispatch("-45810665", new Object[]{this});
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616665169")) {
            iSurgeon.surgeon$dispatch("-1616665169", new Object[]{this});
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009185065")) {
            iSurgeon.surgeon$dispatch("-1009185065", new Object[]{this});
        }
    }
}
