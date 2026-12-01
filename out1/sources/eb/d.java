package eb;

import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRequester.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,150:1\n1#2:151\n766#3:152\n857#3,2:153\n1855#3,2:155\n215#4,2:157\n*S KotlinDebug\n*F\n+ 1 ImageSearchRequester.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchRequester\n*L\n121#1:152\n121#1:153,2\n139#1:155,2\n141#1:157,2\n*E\n"})
public final class d extends u9.a<com.alibaba.aliexpress.android.search.image.presenter.b, cb.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f13100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l8.b f13101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f13102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f13103e;

    public d(@NotNull f fVar, @NotNull l8.b bVar) {
        i.f(fVar, "pageTrack");
        this.f13100b = fVar;
        this.f13101c = bVar;
        this.f13103e = new LinkedHashSet();
        j(new com.alibaba.aliexpress.android.search.image.presenter.b(bVar));
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE = e();
        if (bVarE != null) {
            bVarE.c0(fVar.getSPM_B());
        }
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE2 = e();
        if (bVarE2 != null) {
            bVarE2.b0(fVar.getPage());
        }
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE3 = e();
        if (bVarE3 == null) {
            return;
        }
        bVarE3.G(fVar);
    }

    @Override // u9.a
    @NotNull
    public final ga.a<cb.a> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533727716")) {
            return (ga.a) iSurgeon.surgeon$dispatch("533727716", new Object[]{this});
        }
        b bVar = this.f13102d;
        if (bVar != null) {
            return bVar;
        }
        l8.b bVar2 = this.f13101c;
        i.f(bVar2, "searchViewAdapter");
        b bVar3 = new b(new c(bVar2), this.f13100b.getPage(), e(), bVar2);
        this.f13102d = bVar3;
        return bVar3;
    }

    @Override // u9.a
    public final void g(@Nullable JSONObject jSONObject, @NotNull u9.b<cb.a> bVar, boolean z10, boolean z11) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184796581")) {
            iSurgeon.surgeon$dispatch("184796581", new Object[]{this, jSONObject, bVar, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        i.f(bVar, "callBack");
        cb.a aVar = (cb.a) f().i(jSONObject);
        if (aVar != null) {
            com.alibaba.aliexpress.android.search.image.presenter.b bVarE = e();
            i.c(bVarE);
            bVarE.W(aVar);
            com.alibaba.aliexpress.android.search.image.presenter.b bVarE2 = e();
            i.c(bVarE2);
            bVarE2.V(aVar);
            if (aVar.isSuccess()) {
                com.alibaba.aliexpress.android.search.image.presenter.b bVarE3 = e();
                i.c(bVarE3);
                bVarE3.F();
            }
            com.alibaba.aliexpress.android.search.image.presenter.b bVarE4 = e();
            i.c(bVarE4);
            bVarE4.X();
            bVar.c(aVar);
            lVar = l.a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            bVar.c(null);
        }
        kv1.l<rb.d, l> lVarF = this.f13101c.f();
        if (lVarF != null) {
            lVarF.invoke(new rb.d(SearchEventType.BUS_IMAGE_SEARCH_AFTER_REQUEST, aVar, null, new Object[0], 4));
        }
    }

    @Override // u9.a
    public final void i(@Nullable w9.b bVar, @NotNull u9.b<cb.a> bVar2, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955983310")) {
            iSurgeon.surgeon$dispatch("1955983310", new Object[]{this, bVar, bVar2, str});
        } else {
            i.f(bVar2, "callBack");
        }
    }

    public final void k(@Nullable String str, @Nullable String str2, boolean z10, @Nullable JSONObject jSONObject, @NotNull u9.b<cb.a> bVar) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203710013")) {
            iSurgeon.surgeon$dispatch("1203710013", new Object[]{this, str, str2, Boolean.valueOf(z10), jSONObject, bVar});
            return;
        }
        i.f(bVar, "callback");
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE = e();
        if (bVarE == null || bVarE.w() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str == null || str2 == null) {
            return;
        }
        String strS = bVarE.S(str);
        if (!TextUtils.isEmpty(strS)) {
            if (strS != null) {
                List listM = w.M(strS, new String[]{","}, 0, 6);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM) {
                    String str3 = (String) obj;
                    if (str3.length() > 0 && !str3.equals(str2)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = y.j0(arrayList2);
            } else {
                arrayList = new ArrayList();
            }
            ArrayList arrayList3 = arrayList;
            if (!z10) {
                arrayList3.add(str2);
            }
            String strN = y.N(arrayList3, ",", (String) null, (String) null, (kv1.l) null, 62);
            if (TextUtils.isEmpty(strN)) {
                bVarE.Z(str);
            } else {
                bVarE.Q(str, strN);
            }
        } else if (z10) {
            bVarE.Z(str);
        } else {
            bVarE.Q(str, str2);
        }
        LinkedHashSet linkedHashSet = this.f13103e;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            bVarE.Z((String) it.next());
        }
        linkedHashSet.clear();
        if (jSONObject != null) {
            for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                Object value = entry.getValue();
                String string = value != null ? value.toString() : null;
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(string)) {
                    String key = entry.getKey();
                    i.e(key, "entry.key");
                    i.c(string);
                    bVarE.Q(key, string);
                    String key2 = entry.getKey();
                    i.e(key2, "entry.key");
                    linkedHashSet.add(key2);
                }
            }
        }
        c(bVar, true, true, (12 & 8) == 0);
    }

    public final void l(@NotNull db.c cVar, @NotNull u9.b<cb.a> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529817449")) {
            iSurgeon.surgeon$dispatch("-1529817449", new Object[]{this, cVar, bVar});
            return;
        }
        i.f(bVar, "callback");
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE = e();
        if (bVarE == null || bVarE.w()) {
            return;
        }
        String strB = cVar.b();
        String strA = cVar.a();
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strB)) {
            bVarE.Z("sortType");
            bVarE.Z("sortOrder");
        } else {
            bVarE.Q("sortType", strA);
            bVarE.Q("sortOrder", strB);
        }
        c(bVar, true, true, (12 & 8) == 0);
    }

    public final void m(@NotNull u9.b<cb.a> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561489090")) {
            iSurgeon.surgeon$dispatch("-1561489090", new Object[]{this, bVar});
            return;
        }
        i.f(bVar, "callback");
        com.alibaba.aliexpress.android.search.image.presenter.b bVarE = e();
        if (bVarE != null) {
            bVarE.Y();
        }
        c(bVar, false, true, (12 & 8) == 0);
    }

    public final void n(@NotNull u9.b<cb.a> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862281616")) {
            iSurgeon.surgeon$dispatch("-862281616", new Object[]{this, bVar});
        } else {
            i.f(bVar, "callBack");
            c(bVar, false, true, (12 & 8) == 0);
        }
    }
}
