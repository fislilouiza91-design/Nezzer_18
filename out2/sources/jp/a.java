package jp;

import android.text.TextUtils;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.entity.j;
import anetwork.channel.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.common.io.net.akita.net.NetType;
import ir.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import or.d;
import or.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: jp.a$a, reason: collision with other inner class name */
    public static final class C0149a implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final l a;

        public C0149a(@NotNull l lVar) {
            this.a = lVar;
        }

        @Override // or.e
        @Nullable
        public final byte[] a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "817114396") ? (byte[]) iSurgeon.surgeon$dispatch("817114396", new Object[]{this}) : this.a.getBytedata();
        }

        @Override // or.e
        @Nullable
        public final Map<String, List<String>> getHeaders() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "433129574") ? (Map) iSurgeon.surgeon$dispatch("433129574", new Object[]{this}) : this.a.getConnHeadFields();
        }

        @Override // or.e
        public final int getStatusCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2088110841") ? ((Integer) iSurgeon.surgeon$dispatch("-2088110841", new Object[]{this})).intValue() : this.a.getStatusCode();
        }
    }

    public static final class b implements anetwork.channel.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ Map<String, String> b;

        public b(String str, Map<String, String> map) {
            this.a = str;
            this.b = map;
        }

        @NotNull
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1432309108") ? (String) iSurgeon.surgeon$dispatch("-1432309108", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1328995782")) {
                return (String) iSurgeon.surgeon$dispatch("1328995782", new Object[]{this});
            }
            String str = this.b.get(this.a);
            i.c(str);
            return str;
        }
    }

    @Override // or.d
    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905818821")) {
            return (String) iSurgeon.surgeon$dispatch("1905818821", new Object[]{this, str, null});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        e eVarB = b(str, NetType.GET, null);
        if (eVarB == null || eVarB.getStatusCode() != 200) {
            return null;
        }
        byte[] bArrA = eVarB.a();
        i.e(bArrA, "response.byteData");
        return new String(bArrA, kotlin.text.d.b);
    }

    @Override // or.d
    @Nullable
    public final e b(@NotNull String str, @Nullable String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98849680")) {
            return (e) iSurgeon.surgeon$dispatch("98849680", new Object[]{this, str, str2, map});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        y3.a aVar = new y3.a(c.b(), 1);
        j jVar = new j(str);
        if (!NetType.GET.equals(str2) && !TextUtils.isEmpty(str2)) {
            jVar.d = str2;
        }
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(new b(it.next(), map));
            }
            jVar.c = arrayList;
        }
        NetworkResponse networkResponseF = aVar.f(jVar);
        if (networkResponseF != null) {
            return new C0149a(networkResponseF);
        }
        return null;
    }
}
