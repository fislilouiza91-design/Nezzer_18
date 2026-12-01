package rw;

import android.graphics.Bitmap;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.android.aehome.page.f;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.m;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a = "homepage";

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<IAncItemModel> a;

        @NotNull
        public final List<AHETemplateItem> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends IAncItemModel> list, @NotNull List<? extends AHETemplateItem> list2) {
            i.f(list, "floors");
            i.f(list2, "templates");
            this.a = list;
            this.b = list2;
        }

        @NotNull
        public final List<IAncItemModel> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1019253385") ? (List) iSurgeon.surgeon$dispatch("-1019253385", new Object[]{this}) : this.a;
        }

        @NotNull
        public final List<AHETemplateItem> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1894427469") ? (List) iSurgeon.surgeon$dispatch("1894427469", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1293738334")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1293738334", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1818013419") ? ((Integer) iSurgeon.surgeon$dispatch("-1818013419", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1732108401")) {
                return (String) iSurgeon.surgeon$dispatch("-1732108401", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SnapshotResult(floors=");
            sb.append(this.a);
            sb.append(", templates=");
            return d20.c.a(sb, this.b, ')');
        }
    }

    public final zv.b a(IDMComponent iDMComponent, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1255916391")) {
            return (zv.b) iSurgeon.surgeon$dispatch("1255916391", new Object[]{this, iDMComponent, jSONObject, jSONObject2, str});
        }
        Boolean bool = jSONObject.getBoolean("isAHESP");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String string = jSONObject2.getString("version");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject2.getString("id");
        if (string2 == null && (string2 = jSONObject.getString("id")) == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (zBooleanValue) {
            jSONObject3.put("renderFlow", "snapShot");
            jSONObject3.put("isSnapShot", Boolean.TRUE);
        } else {
            jSONObject3.put("renderFlow", "snapShot");
            jSONObject3.put("isSnapShot", Boolean.FALSE);
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.putAll(jSONObject);
        jSONObject4.put("id", string2);
        jSONObject4.put("floor_version", string);
        if (!jSONObject4.containsKey("cellId")) {
            jSONObject4.put("cellId", string2);
        }
        JSONObject jSONObjectB = f.b(jSONObject4, jSONObject3, AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        String containerType = iDMComponent.getContainerType();
        if (containerType == null) {
            containerType = IGlobalHouyiService.Constant.TYPE_AHE;
        }
        jSONObjectB.put("engineType", containerType);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("name", str);
        jSONObject5.put("version", string);
        jSONObject5.put(DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING);
        l lVar = l.a;
        jSONObjectB.put(AHEWrapperView.TEMPLATE, jSONObject5);
        jSONObjectB.put(AHEWrapperView.DATA, jSONObject4);
        zv.b bVar = new zv.b();
        bVar.C(jSONObjectB);
        bVar.W0(iDMComponent);
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final a b() {
        a aVar;
        zv.b bVarA;
        long j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191717892")) {
            return (a) iSurgeon.surgeon$dispatch("-1191717892", new Object[]{this});
        }
        a aVar2 = null;
        try {
            e eVar = e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [Snapshot] loadSnapshotData start");
                if (eVar.g()) {
                    eVar.a().add("[Snapshot] loadSnapshotData start");
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            nt.f fVarE = AncSnapshotManager.e(AncSnapshotManager.a, this.a);
            if (fVarE.b().isEmpty()) {
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [Snapshot] loadSnapshotData empty dataList");
                    if (eVar.g()) {
                        eVar.a().add("[Snapshot] loadSnapshotData empty dataList");
                    }
                }
                j jVar = j.a;
                jVar.r1(true);
                jVar.s1(false);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = fVarE.b().iterator();
            while (true) {
                aVar = aVar2;
                if (!it.hasNext()) {
                    break;
                }
                try {
                    IDMComponent iDMComponent = (IDMComponent) it.next();
                    JSONObject data = iDMComponent.getData();
                    if (data != null) {
                        j = jCurrentTimeMillis;
                        String string = data.getString("filePath");
                        if (string != null) {
                            SoftReference<Bitmap> softReference = zb0.c.a.a().get(string);
                            if ((softReference != null ? (Bitmap) softReference.get() : aVar) == null) {
                                AHESnapshotModel.Companion companion = AHESnapshotModel.Companion;
                                JSONObject data2 = iDMComponent.getData();
                                i.e(data2, "item.data");
                                AHESnapshotModel aHESnapshotModelFromJSON = companion.fromJSON(data2);
                                e eVar2 = e.a;
                                if (eVar2.f()) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("[Snapshot] snapshot floor = ");
                                    sb.append(aHESnapshotModelFromJSON != null ? aHESnapshotModelFromJSON.getFilePath() : aVar);
                                    String string2 = sb.toString();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("HomeFlowLog_New");
                                    sb2.append(": ");
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("[Snapshot] snapshot floor = ");
                                    sb3.append(aHESnapshotModelFromJSON != null ? aHESnapshotModelFromJSON.getFilePath() : aVar);
                                    sb2.append(sb3.toString());
                                    System.out.println((Object) sb2.toString());
                                    if (eVar2.g()) {
                                        eVar2.a().add(string2);
                                    }
                                }
                                if (aHESnapshotModelFromJSON != null) {
                                    arrayList.add(aHESnapshotModelFromJSON);
                                }
                            }
                        }
                    } else {
                        j = jCurrentTimeMillis;
                    }
                    aVar2 = aVar;
                    jCurrentTimeMillis = j;
                } catch (Exception e) {
                    e = e;
                }
                e = e;
                if (e.a.f()) {
                    System.out.println((Object) m.a(e, new StringBuilder("[Snapshot] loadSnapshotData error: "), new StringBuilder("HomeFlowLog_New: ")));
                }
                j.a.s1(false);
            }
            long j2 = jCurrentTimeMillis;
            if (!arrayList.isEmpty()) {
                zb0.c.a.d(arrayList);
                e eVar3 = e.a;
                if (eVar3.f()) {
                    String str = "[Snapshot] preloadAHESnapshotImage = " + arrayList;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("HomeFlowLog_New");
                    sb4.append(": ");
                    sb4.append("[Snapshot] preloadAHESnapshotImage = " + arrayList);
                    System.out.println((Object) sb4.toString());
                    if (eVar3.g()) {
                        eVar3.a().add(str);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = fVarE.b().iterator();
            while (it2.hasNext()) {
                IDMComponent iDMComponent2 = (IDMComponent) it2.next();
                JSONObject data3 = iDMComponent2.getData();
                if (data3 != null) {
                    JSONObject containerInfo = iDMComponent2.getContainerInfo();
                    if (containerInfo == null) {
                        containerInfo = new JSONObject();
                    }
                    String string3 = containerInfo.getString("name");
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    Iterator it3 = it2;
                    if (!w.u(string3, "searchbar", true) && !i.a(iDMComponent2.getContainerType(), "native") && (bVarA = a(iDMComponent2, data3, containerInfo, string3)) != null) {
                        arrayList2.add(bVarA);
                    }
                    it2 = it3;
                }
            }
            EmptyList emptyListA = fVarE.a();
            if (emptyListA == null) {
                emptyListA = EmptyList.INSTANCE;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
            e eVar4 = e.a;
            if (eVar4.f()) {
                String str2 = "[Snapshot] loadSnapshotData done cost=" + jCurrentTimeMillis2 + "ms floors=" + arrayList2.size() + " templates=" + emptyListA.size() + " images=" + arrayList.size();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("HomeFlowLog_New");
                sb5.append(": ");
                sb5.append("[Snapshot] loadSnapshotData done cost=" + jCurrentTimeMillis2 + "ms floors=" + arrayList2.size() + " templates=" + emptyListA.size() + " images=" + arrayList.size());
                System.out.println((Object) sb5.toString());
                if (eVar4.g()) {
                    eVar4.a().add(str2);
                }
            }
            j jVar2 = j.a;
            jVar2.r1(false);
            jVar2.s1(!arrayList2.isEmpty());
            return arrayList2.isEmpty() ? aVar : new a(arrayList2, emptyListA);
        } catch (Exception e2) {
            e = e2;
            aVar = null;
        }
    }
}
