package an1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResponseListener;
import com.taobao.message.kit.result.Result;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e<T> implements IResponseListener<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final b.a<T> a;

    @Nullable
    public final WeakReference<f> b;

    @Nullable
    public final oo1.b c;
    public final boolean d;

    public e(@Nullable b.a aVar, @Nullable f fVar, @Nullable oo1.b bVar, boolean z) {
        this.a = aVar;
        this.b = fVar == null ? null : new WeakReference<>(fVar);
        this.c = bVar;
        this.d = z;
    }

    public void a(@NonNull Exception exc, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820112145")) {
            iSurgeon.surgeon$dispatch("-820112145", new Object[]{this, exc, bVar});
        }
    }

    public void b(@Nullable Object obj, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837319152")) {
            iSurgeon.surgeon$dispatch("1837319152", new Object[]{this, obj, bVar});
        }
    }

    public final void onResponse(Result<Object> result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876127070")) {
            iSurgeon.surgeon$dispatch("-1876127070", new Object[]{this, result});
            return;
        }
        if (this.d) {
            WeakReference<f> weakReference = this.b;
            f fVar = weakReference == null ? null : weakReference.get();
            if (fVar == null || fVar.e()) {
                return;
            }
        }
        boolean zIsSuccess = result.isSuccess();
        b.a<T> aVar = this.a;
        oo1.b bVar = this.c;
        if (zIsSuccess) {
            Object data = result.getData();
            b(data, bVar);
            if (aVar != null) {
                aVar.b(data, bVar);
                return;
            }
            return;
        }
        Exception exc = result.getException() == null ? new Exception(result.getMessage()) : result.getException();
        a(exc, bVar);
        if (aVar != null) {
            aVar.a(exc, bVar);
        }
    }
}
