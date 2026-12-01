package an1;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d<T> implements b.a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final WeakReference<DialogInterface> a;

    public d(@NonNull DialogInterface dialogInterface) {
        this.a = new WeakReference<>(dialogInterface);
    }

    @Override // an1.b.a
    public final void a(@NonNull Exception exc, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268812482")) {
            iSurgeon.surgeon$dispatch("-268812482", new Object[]{this, exc, bVar});
        }
    }

    @Override // an1.b.a
    public final void b(@Nullable Object obj, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23171760")) {
            iSurgeon.surgeon$dispatch("-23171760", new Object[]{this, obj, bVar});
            return;
        }
        DialogInterface dialogInterface = this.a.get();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
