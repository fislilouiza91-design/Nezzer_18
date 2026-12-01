package nm1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IMResultJsonConvert;
import com.taobao.message.kit.network.JsonObjectConvert2;
import com.taobao.message.kit.network.Request;
import com.taobao.message.ripple.network.fetchofficialtab.FetchOfficialTabRequest;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final c a(@NotNull FetchOfficialTabRequest fetchOfficialTabRequest, @NotNull Type type) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-750462157")) {
                return (c) iSurgeon.surgeon$dispatch("-750462157", new Object[]{this, fetchOfficialTabRequest, type});
            }
            IMResultJsonConvert iMResultJsonConvert = new IMResultJsonConvert(type);
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1566307434") ? (c) iSurgeon2.surgeon$dispatch("1566307434", new Object[]{this, fetchOfficialTabRequest, iMResultJsonConvert}) : new d(fetchOfficialTabRequest.toRequest(), iMResultJsonConvert);
        }

        @JvmStatic
        @NotNull
        public final <T> c<T> b(@NotNull String str, @Nullable Map<String, String> map, @NotNull JsonObjectConvert2<T> jsonObjectConvert2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1515651592")) {
                return (c) iSurgeon.surgeon$dispatch("-1515651592", new Object[]{this, str, map, jsonObjectConvert2});
            }
            Request request = new Request(str);
            if (map != null) {
                request.addParams(map);
            }
            return new d(request, jsonObjectConvert2);
        }
    }

    public abstract void a(@NotNull nm1.a aVar);

    @NotNull
    public abstract e b(@NotNull nm1.a aVar);
}
