package nm1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResponseListener;
import com.taobao.message.kit.network.JsonObjectConvert2;
import com.taobao.message.kit.network.Request;
import com.taobao.message.kit.result.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d<T> extends c<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final Request b;

    @NonNull
    public final JsonObjectConvert2<T> c;

    public static class a<T> implements IResponseListener<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        public final nm1.a a;

        public a(nm1.a aVar) {
            this.a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onResponse(Result<T> result) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1590807595")) {
                iSurgeon.surgeon$dispatch("1590807595", new Object[]{this, result});
                return;
            }
            boolean zIsSuccess = result.isSuccess();
            nm1.a aVar = this.a;
            if (zIsSuccess) {
                aVar.onSuccess(result.getData());
            } else {
                aVar.onError(result.getCode(), result.getMessage(), result.getExtra());
            }
        }
    }

    public d(@NonNull Request request, @NonNull JsonObjectConvert2<T> jsonObjectConvert2) {
        this.b = request;
        this.c = jsonObjectConvert2;
    }

    @Override // nm1.c
    public final void a(@NotNull nm1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057915565")) {
            iSurgeon.surgeon$dispatch("-1057915565", new Object[]{this, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1018227673")) {
            iSurgeon2.surgeon$dispatch("1018227673", new Object[]{this, aVar});
            return;
        }
        Cancelable cancelableAsyncRequest = ConnectionAdapterManager.instance().getConnection(1).asyncRequest(this.b, this.c, new a(aVar));
        if (cancelableAsyncRequest != null) {
            aVar.f(cancelableAsyncRequest);
        }
    }

    @Override // nm1.c
    @NotNull
    public final e b(@NotNull nm1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283717974")) {
            return (e) iSurgeon.surgeon$dispatch("1283717974", new Object[]{this, aVar});
        }
        a(aVar);
        return aVar;
    }
}
