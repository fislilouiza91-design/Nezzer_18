package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzoy;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c9 {
    public String d;
    public HashSet e;
    public androidx.collection.a f;
    public Long g;
    public Long h;

    /* JADX WARN: Code duplicated, block: B:111:0x0257  */
    /* JADX WARN: Code duplicated, block: B:115:0x0261  */
    /* JADX WARN: Code duplicated, block: B:117:0x026a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a4 A[Catch: all -> 0x02bf, SQLiteException -> 0x02c1, LOOP:11: B:125:0x02a4->B:559:?, LOOP_START, TryCatch #23 {all -> 0x02bf, blocks: (B:123:0x029e, B:125:0x02a4, B:127:0x02b5, B:133:0x02c3, B:136:0x02d8, B:147:0x02e9), top: B:504:0x0291 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02b5 A[Catch: all -> 0x02bf, SQLiteException -> 0x02c1, TryCatch #23 {all -> 0x02bf, blocks: (B:123:0x029e, B:125:0x02a4, B:127:0x02b5, B:133:0x02c3, B:136:0x02d8, B:147:0x02e9), top: B:504:0x0291 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02d8 A[Catch: all -> 0x02bf, SQLiteException -> 0x02c1, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x02bf, blocks: (B:123:0x029e, B:125:0x02a4, B:127:0x02b5, B:133:0x02c3, B:136:0x02d8, B:147:0x02e9), top: B:504:0x0291 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0315  */
    /* JADX WARN: Code duplicated, block: B:156:0x0323  */
    /* JADX WARN: Code duplicated, block: B:158:0x033a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0413  */
    /* JADX WARN: Code duplicated, block: B:188:0x0424  */
    /* JADX WARN: Code duplicated, block: B:190:0x0444  */
    /* JADX WARN: Code duplicated, block: B:196:0x045b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0477  */
    /* JADX WARN: Code duplicated, block: B:201:0x0480  */
    /* JADX WARN: Code duplicated, block: B:205:0x048e  */
    /* JADX WARN: Code duplicated, block: B:211:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:217:0x04db  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:224:0x050e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0512  */
    /* JADX WARN: Code duplicated, block: B:230:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x054a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0566  */
    /* JADX WARN: Code duplicated, block: B:246:0x0578  */
    /* JADX WARN: Code duplicated, block: B:249:0x0585  */
    /* JADX WARN: Code duplicated, block: B:256:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:259:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:263:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:264:0x0639  */
    /* JADX WARN: Code duplicated, block: B:267:0x0683  */
    /* JADX WARN: Code duplicated, block: B:273:0x06be  */
    /* JADX WARN: Code duplicated, block: B:280:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:298:0x0723 A[LOOP:3: B:274:0x06c0->B:298:0x0723, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:299:0x0726  */
    /* JADX WARN: Code duplicated, block: B:301:0x072c A[PHI: r0 r18 r33
      0x072c: PHI (r0v144 java.util.Map) = (r0v146 java.util.Map), (r0v154 java.util.Map) binds: [B:314:0x0758, B:300:0x072a] A[DONT_GENERATE, DONT_INLINE]
      0x072c: PHI (r18v10 android.database.Cursor) = (r18v11 android.database.Cursor), (r18v15 android.database.Cursor) binds: [B:314:0x0758, B:300:0x072a] A[DONT_GENERATE, DONT_INLINE]
      0x072c: PHI (r33v5 com.google.android.gms.measurement.internal.aa) = (r33v6 com.google.android.gms.measurement.internal.aa), (r33v8 com.google.android.gms.measurement.internal.aa) binds: [B:314:0x0758, B:300:0x072a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:320:0x0765  */
    /* JADX WARN: Code duplicated, block: B:324:0x0775  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:332:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:334:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:337:0x07e9 A[LOOP:5: B:328:0x079e->B:337:0x07e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x0809  */
    /* JADX WARN: Code duplicated, block: B:347:0x0826  */
    /* JADX WARN: Code duplicated, block: B:350:0x0835  */
    /* JADX WARN: Code duplicated, block: B:352:0x0848  */
    /* JADX WARN: Code duplicated, block: B:356:0x0881  */
    /* JADX WARN: Code duplicated, block: B:365:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:371:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:385:0x08ed A[LOOP:7: B:357:0x0883->B:385:0x08ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:388:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:390:0x08fc A[PHI: r0 r15 r45
      0x08fc: PHI (r0v94 java.util.Map) = (r0v96 java.util.Map), (r0v103 java.util.Map) binds: [B:401:0x0924, B:389:0x08fa] A[DONT_GENERATE, DONT_INLINE]
      0x08fc: PHI (r15v15 android.database.Cursor) = (r15v16 android.database.Cursor), (r15v17 android.database.Cursor) binds: [B:401:0x0924, B:389:0x08fa] A[DONT_GENERATE, DONT_INLINE]
      0x08fc: PHI (r45v4 java.util.Iterator) = (r45v5 java.util.Iterator), (r45v10 java.util.Iterator) binds: [B:401:0x0924, B:389:0x08fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:407:0x0931  */
    /* JADX WARN: Code duplicated, block: B:411:0x0941  */
    /* JADX WARN: Code duplicated, block: B:415:0x0962  */
    /* JADX WARN: Code duplicated, block: B:418:0x0973  */
    /* JADX WARN: Code duplicated, block: B:420:0x098a  */
    /* JADX WARN: Code duplicated, block: B:422:0x0998  */
    /* JADX WARN: Code duplicated, block: B:424:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:426:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:429:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:443:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:447:0x0a4d A[PHI: r16 r17 r46
      0x0a4d: PHI (r16v9 java.lang.String) = (r16v10 java.lang.String), (r2v40 java.lang.String) binds: [B:446:0x0a4b, B:444:0x0a3b] A[DONT_GENERATE, DONT_INLINE]
      0x0a4d: PHI (r17v19 java.util.Map) = (r17v20 java.util.Map), (r3v49 java.util.Map) binds: [B:446:0x0a4b, B:444:0x0a3b] A[DONT_GENERATE, DONT_INLINE]
      0x0a4d: PHI (r46v3 java.util.Map) = (r46v4 java.util.Map), (r46v5 java.util.Map) binds: [B:446:0x0a4b, B:444:0x0a3b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:452:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:50:0x0156 A[PHI: r0 r7 r16 r18
      0x0156: PHI (r0v185 java.util.Map) = (r0v187 java.util.Map), (r0v8 java.util.Map) binds: [B:62:0x017d, B:49:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r7v42 android.database.Cursor) = (r7v43 android.database.Cursor), (r7v44 android.database.Cursor) binds: [B:62:0x017d, B:49:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r16v35 boolean) = (r16v36 boolean), (r16v40 boolean) binds: [B:62:0x017d, B:49:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r18v23 java.lang.String) = (r18v24 java.lang.String), (r18v27 java.lang.String) binds: [B:62:0x017d, B:49:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:528:0x05e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x05d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x071e A[EDGE_INSN: B:532:0x071e->B:297:0x071e BREAK  A[LOOP:3: B:274:0x06c0->B:298:0x0723], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0793 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:535:0x0787 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x07f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x07ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x08e8 A[EDGE_INSN: B:544:0x08e8->B:384:0x08e8 BREAK  A[LOOP:7: B:357:0x0883->B:385:0x08ed], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x0953 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x0a52 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x0a45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x0a1d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x0ace A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:0x0a6e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0455 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x04b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x049f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x058c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0340 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x0222 A[EDGE_INSN: B:595:0x0222->B:95:0x0222 BREAK  A[LOOP:20: B:79:0x01d4->B:96:0x0227], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bc A[Catch: SQLiteException -> 0x01c6, all -> 0x01fe, TRY_LEAVE, TryCatch #21 {all -> 0x01fe, blocks: (B:70:0x01b6, B:72:0x01bc, B:78:0x01cf, B:79:0x01d4, B:80:0x01de, B:81:0x01ee, B:93:0x021c, B:86:0x0201, B:90:0x020f, B:92:0x0215, B:109:0x0242), top: B:501:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf A[Catch: SQLiteException -> 0x01c6, all -> 0x01fe, TRY_ENTER, TryCatch #21 {all -> 0x01fe, blocks: (B:70:0x01b6, B:72:0x01bc, B:78:0x01cf, B:79:0x01d4, B:80:0x01de, B:81:0x01ee, B:93:0x021c, B:86:0x0201, B:90:0x020f, B:92:0x0215, B:109:0x0242), top: B:501:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0227 A[LOOP:20: B:79:0x01d4->B:96:0x0227, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @WorkerThread
    public final ArrayList k(String str, List list, List list2, Long l, Long l2) throws Throwable {
        boolean z;
        boolean z2;
        Map aVar;
        x4 x4Var;
        String str2;
        Cursor cursorQuery;
        x4 x4Var2;
        String str3;
        Map map;
        String str4;
        x4 x4Var3;
        Map map2;
        String str5;
        zzgi zzgiVar;
        BitSet bitSet;
        BitSet bitSet2;
        androidx.collection.a aVar2;
        zzgi zzgiVar2;
        androidx.collection.a aVar3;
        List<zzek> list3;
        long jLongValue;
        Integer numValueOf;
        int i;
        boolean z3;
        Iterator it;
        zzgk zzgkVar;
        Long lValueOf;
        j jVarL;
        String str6;
        Map aVar4;
        ?? r6;
        Cursor cursorRawQuery;
        Map aVar5;
        Iterator it2;
        Integer num;
        zzgi zzgiVar3;
        List list4;
        Map map3;
        Iterator it3;
        x4 x4Var4;
        Integer numValueOf2;
        List arrayList;
        String str7;
        String str8;
        ArrayList arrayList2;
        j jVarL2;
        x4 x4Var5;
        String str9;
        ContentValues contentValues;
        Map aVar6;
        Iterator it4;
        String strZzf;
        Map map4;
        Iterator it5;
        Iterator it6;
        boolean zH;
        Map map5;
        zzet zzetVar;
        Integer numValueOf3;
        da daVar;
        Integer numValueOf4;
        x4 x4Var6;
        String str10;
        Map aVar7;
        Cursor cursor;
        x4 x4Var7;
        String str11;
        Cursor cursorQuery2;
        Integer numValueOf5;
        List list5;
        List arrayList3;
        aa aaVar;
        Map aVar8;
        Iterator it7;
        zzft zzftVar;
        zzft zzftVarA;
        j jVarL3;
        String str12;
        String strZzh;
        p pVarC;
        p pVar;
        String strZzh2;
        Map map6;
        aa aaVar2;
        Iterator it8;
        Integer num2;
        int iIntValue;
        Iterator it9;
        boolean zH2;
        Map map7;
        Iterator it10;
        Map map8;
        p pVar2;
        ba baVar;
        int iZzb;
        z9 z9Var;
        boolean z4;
        x4 x4Var8;
        String str13;
        Map aVar9;
        Cursor cursor2;
        x4 x4Var9;
        Cursor cursor3;
        Cursor cursorQuery3;
        Integer numValueOf6;
        List list6;
        List arrayList4;
        Map aVar10;
        int i2;
        ?? r7;
        Cursor cursorQuery4;
        List arrayList5;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.i(list);
        com.google.android.gms.common.internal.g.i(list2);
        this.d = str;
        this.e = new HashSet();
        this.f = new androidx.collection.a();
        this.g = l;
        this.h = l2;
        Iterator it11 = list.iterator();
        while (true) {
            if (!it11.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((zzft) it11.next()).zzh())) {
                z = true;
                break;
            }
        }
        zzoy.zzc();
        x4 x4Var10 = this.a;
        boolean zO = x4Var10.g.o(this.d, g3.Y);
        zzoy.zzc();
        boolean zO2 = x4Var10.g.o(this.d, g3.X);
        m9 m9Var = this.b;
        if (z) {
            j jVarL4 = m9Var.L();
            String str14 = this.d;
            jVarL4.h();
            jVarL4.g();
            com.google.android.gms.common.internal.g.e(str14);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                jVarL4.y().update(ProtocolConst.KEY_EVENTS, contentValues2, "app_id = ?", new String[]{str14});
            } catch (SQLiteException e) {
                jVarL4.a.d().k().c(p3.n(str14), e, "Error resetting session-scoped event counts. appId");
            }
        }
        Map map9 = Collections.EMPTY_MAP;
        String str15 = "Database error querying filters. appId";
        String str16 = "data";
        String str17 = "audience_id";
        try {
            try {
                try {
                    if (zO2 && zO) {
                        j jVarL5 = m9Var.L();
                        x4 x4Var11 = jVarL5.a;
                        String str18 = this.d;
                        com.google.android.gms.common.internal.g.e(str18);
                        aVar = new androidx.collection.a();
                        try {
                            try {
                                cursorQuery4 = jVarL5.y().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str18}, null, null, null);
                                try {
                                    if (cursorQuery4.moveToFirst()) {
                                        z2 = z;
                                        while (true) {
                                            try {
                                                try {
                                                    zzek zzekVar = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery4.getBlob(1))).zzaD();
                                                    if (zzekVar.zzo()) {
                                                        Integer numValueOf7 = Integer.valueOf(cursorQuery4.getInt(0));
                                                        List list7 = (List) aVar.get(numValueOf7);
                                                        if (list7 == null) {
                                                            arrayList5 = new ArrayList();
                                                            aVar.put(numValueOf7, arrayList5);
                                                        } else {
                                                            arrayList5 = list7;
                                                        }
                                                        arrayList5.add(zzekVar);
                                                    } else {
                                                        str16 = str16;
                                                    }
                                                } catch (IOException e2) {
                                                    str16 = str16;
                                                    x4Var11.d().k().c(p3.n(str18), e2, "Failed to merge filter. appId");
                                                }
                                                try {
                                                    if (!cursorQuery4.moveToNext()) {
                                                        break;
                                                    }
                                                    str16 = str16;
                                                } catch (SQLiteException e3) {
                                                    e = e3;
                                                    x4Var11.d().k().c(p3.n(str18), e, "Database error querying filters. appId");
                                                    map9 = Collections.EMPTY_MAP;
                                                    if (cursorQuery4 != null) {
                                                        cursorQuery4.close();
                                                    }
                                                    aVar = map9;
                                                }
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                str16 = str16;
                                                x4Var11.d().k().c(p3.n(str18), e, "Database error querying filters. appId");
                                                map9 = Collections.EMPTY_MAP;
                                                if (cursorQuery4 != null) {
                                                    cursorQuery4.close();
                                                }
                                                aVar = map9;
                                                j jVarL6 = m9Var.L();
                                                x4Var = jVarL6.a;
                                                str2 = this.d;
                                                jVarL6.h();
                                                jVarL6.g();
                                                com.google.android.gms.common.internal.g.e(str2);
                                                cursorQuery = jVarL6.y().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str2}, null, null, null);
                                                if (cursorQuery.moveToFirst()) {
                                                    aVar10 = new androidx.collection.a();
                                                    while (true) {
                                                        i2 = cursorQuery.getInt(0);
                                                        try {
                                                            aVar10.put(Integer.valueOf(i2), (zzgi) ((zzgh) o9.A(zzgi.zze(), cursorQuery.getBlob(1))).zzaD());
                                                            x4Var2 = x4Var;
                                                            str3 = str15;
                                                        } catch (IOException e5) {
                                                            x4Var2 = x4Var;
                                                            str3 = str15;
                                                            try {
                                                                x4Var.d().k().d("Failed to merge filter results. appId, audienceId, error", p3.n(str2), Integer.valueOf(i2), e5);
                                                            } catch (SQLiteException e6) {
                                                                e = e6;
                                                                str2 = str2;
                                                                x4Var2.d().k().c(p3.n(str2), e, "Database error querying filter results. appId");
                                                                Map map10 = Collections.EMPTY_MAP;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                map = map10;
                                                                if (map.isEmpty()) {
                                                                    str5 = "audience_id";
                                                                    x4Var3 = x4Var10;
                                                                } else {
                                                                    HashSet<Integer> hashSet = new HashSet(map.keySet());
                                                                    if (z2) {
                                                                        String str19 = this.d;
                                                                        jVarL = m9Var.L();
                                                                        str6 = this.d;
                                                                        jVarL.h();
                                                                        jVarL.g();
                                                                        com.google.android.gms.common.internal.g.e(str6);
                                                                        aVar4 = new androidx.collection.a();
                                                                        try {
                                                                            try {
                                                                                cursorRawQuery = jVarL.y().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                                try {
                                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                                        do {
                                                                                            numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                            arrayList = (List) aVar4.get(numValueOf2);
                                                                                            if (arrayList == null) {
                                                                                                arrayList = new ArrayList();
                                                                                                aVar4.put(numValueOf2, arrayList);
                                                                                            }
                                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                                        } while (cursorRawQuery.moveToNext());
                                                                                    } else {
                                                                                        aVar4 = Collections.EMPTY_MAP;
                                                                                    }
                                                                                } catch (SQLiteException e7) {
                                                                                    e = e7;
                                                                                    jVarL.a.d().k().c(p3.n(str6), e, "Database error querying scoped filters. appId");
                                                                                    aVar4 = Collections.EMPTY_MAP;
                                                                                    if (cursorRawQuery != null) {
                                                                                    }
                                                                                    com.google.android.gms.common.internal.g.e(str19);
                                                                                    aVar5 = new androidx.collection.a();
                                                                                    if (!map.isEmpty()) {
                                                                                        it2 = map.keySet().iterator();
                                                                                        while (it2.hasNext()) {
                                                                                            num = (Integer) it2.next();
                                                                                            num.getClass();
                                                                                            zzgiVar3 = (zzgi) map.get(num);
                                                                                            list4 = (List) aVar4.get(num);
                                                                                            if (list4 != null) {
                                                                                            }
                                                                                            map3 = aVar4;
                                                                                            it3 = it2;
                                                                                            x4Var4 = x4Var10;
                                                                                            aVar5.put(num, zzgiVar3);
                                                                                            aVar4 = map3;
                                                                                            it2 = it3;
                                                                                            str17 = str17;
                                                                                            x4Var10 = x4Var4;
                                                                                        }
                                                                                    }
                                                                                    str4 = str17;
                                                                                    x4Var3 = x4Var10;
                                                                                    map2 = aVar5;
                                                                                    for (Integer num3 : hashSet) {
                                                                                        num3.getClass();
                                                                                        zzgiVar = (zzgi) map2.get(num3);
                                                                                        bitSet = new BitSet();
                                                                                        bitSet2 = new BitSet();
                                                                                        aVar2 = new androidx.collection.a();
                                                                                        if (zzgiVar != null) {
                                                                                            for (zzfr zzfrVar : zzgiVar.zzh()) {
                                                                                                if (zzfrVar.zzh()) {
                                                                                                    zzgi zzgiVar4 = zzgiVar;
                                                                                                    Integer numValueOf8 = Integer.valueOf(zzfrVar.zza());
                                                                                                    if (zzfrVar.zzg()) {
                                                                                                        lValueOf = Long.valueOf(zzfrVar.zzb());
                                                                                                    } else {
                                                                                                        lValueOf = null;
                                                                                                    }
                                                                                                    aVar2.put(numValueOf8, lValueOf);
                                                                                                    zzgiVar = zzgiVar4;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        zzgiVar2 = zzgiVar;
                                                                                        aVar3 = new androidx.collection.a();
                                                                                        if (zzgiVar2 != null) {
                                                                                            it = zzgiVar2.zzj().iterator();
                                                                                            while (it.hasNext()) {
                                                                                                zzgkVar = (zzgk) it.next();
                                                                                                if (!zzgkVar.zzi()) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Map map11 = map2;
                                                                                        if (zzgiVar2 != null) {
                                                                                            i = 0;
                                                                                            while (i < zzgiVar2.zzd() * 64) {
                                                                                                if (o9.I(i, zzgiVar2.zzk())) {
                                                                                                    z3 = zO;
                                                                                                    x4Var3.d().l().c(num3, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                                    bitSet2.set(i);
                                                                                                    if (o9.I(i, zzgiVar2.zzi())) {
                                                                                                        bitSet.set(i);
                                                                                                    }
                                                                                                    i++;
                                                                                                    zO = z3;
                                                                                                } else {
                                                                                                    z3 = zO;
                                                                                                }
                                                                                                aVar2.remove(Integer.valueOf(i));
                                                                                                i++;
                                                                                                zO = z3;
                                                                                            }
                                                                                        }
                                                                                        boolean z5 = zO;
                                                                                        zzgi zzgiVar5 = (zzgi) map.get(num3);
                                                                                        if (zO2) {
                                                                                            for (zzek zzekVar2 : list3) {
                                                                                                int iZzb2 = zzekVar2.zzb();
                                                                                                Integer num4 = num3;
                                                                                                jLongValue = this.h.longValue() / 1000;
                                                                                                if (zzekVar2.zzm()) {
                                                                                                    jLongValue = this.g.longValue() / 1000;
                                                                                                }
                                                                                                numValueOf = Integer.valueOf(iZzb2);
                                                                                                if (aVar2.containsKey(numValueOf)) {
                                                                                                    aVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                }
                                                                                                if (aVar3.containsKey(numValueOf)) {
                                                                                                    aVar3.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                }
                                                                                                num3 = num4;
                                                                                            }
                                                                                        }
                                                                                        this.f.put(num3, new z9(this, this.d, zzgiVar5, bitSet, bitSet2, aVar2, aVar3));
                                                                                        zO = z5;
                                                                                        aVar = aVar;
                                                                                        map = map;
                                                                                        str16 = str16;
                                                                                        map2 = map11;
                                                                                    }
                                                                                    str5 = str4;
                                                                                    str7 = str16;
                                                                                    String str20 = str3;
                                                                                    str8 = "Skipping failed audience ID";
                                                                                    if (!list.isEmpty()) {
                                                                                        aaVar = new aa(this);
                                                                                        aVar8 = new androidx.collection.a();
                                                                                        it7 = list.iterator();
                                                                                        while (it7.hasNext()) {
                                                                                            zzftVar = (zzft) it7.next();
                                                                                            zzftVarA = aaVar.a(zzftVar, this.d);
                                                                                            if (zzftVarA != null) {
                                                                                                jVarL3 = m9Var.L();
                                                                                                str12 = this.d;
                                                                                                strZzh = zzftVarA.zzh();
                                                                                                pVarC = jVarL3.C(str12, zzftVar.zzh());
                                                                                                if (pVarC == null) {
                                                                                                    x4 x4Var12 = jVarL3.a;
                                                                                                    x4Var12.d().m().c(p3.n(str12), x4Var12.q().d(strZzh), "Event aggregate wasn't created during raw event logging. appId, event");
                                                                                                    pVar = new p(str12, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                                                                                                } else {
                                                                                                    pVar = new p(pVarC.a, pVarC.b, pVarC.c + 1, pVarC.d + 1, pVarC.e + 1, pVarC.f, pVarC.g, pVarC.h, pVarC.i, pVarC.j, pVarC.k);
                                                                                                }
                                                                                                m9Var.L().n(pVar);
                                                                                                strZzh2 = zzftVarA.zzh();
                                                                                                map6 = (Map) aVar8.get(strZzh2);
                                                                                                if (map6 == null) {
                                                                                                    j jVarL7 = m9Var.L();
                                                                                                    x4Var8 = jVarL7.a;
                                                                                                    str13 = this.d;
                                                                                                    jVarL7.h();
                                                                                                    jVarL7.g();
                                                                                                    com.google.android.gms.common.internal.g.e(str13);
                                                                                                    com.google.android.gms.common.internal.g.e(strZzh2);
                                                                                                    aVar9 = new androidx.collection.a();
                                                                                                    try {
                                                                                                        try {
                                                                                                            aaVar2 = aaVar;
                                                                                                            try {
                                                                                                                cursorQuery3 = jVarL7.y().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str13, strZzh2}, null, null, null);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (cursorQuery3.moveToFirst()) {
                                                                                                                            x4Var9 = x4Var8;
                                                                                                                            while (true) {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        zzek zzekVar3 = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery3.getBlob(1))).zzaD();
                                                                                                                                        numValueOf6 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                                                        list6 = (List) aVar9.get(numValueOf6);
                                                                                                                                        if (list6 == null) {
                                                                                                                                            cursor3 = cursorQuery3;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    arrayList4 = new ArrayList();
                                                                                                                                                    aVar9.put(numValueOf6, arrayList4);
                                                                                                                                                } catch (Throwable th) {
                                                                                                                                                    th = th;
                                                                                                                                                    cursor2 = cursor3;
                                                                                                                                                    if (cursor2 != null) {
                                                                                                                                                        cursor2.close();
                                                                                                                                                    }
                                                                                                                                                    throw th;
                                                                                                                                                }
                                                                                                                                            } catch (SQLiteException e8) {
                                                                                                                                                e = e8;
                                                                                                                                                x4Var9.d().k().c(p3.n(str13), e, str20);
                                                                                                                                                map6 = Collections.EMPTY_MAP;
                                                                                                                                                if (cursor3 != null) {
                                                                                                                                                    cursor3.close();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            cursor3 = cursorQuery3;
                                                                                                                                            arrayList4 = list6;
                                                                                                                                        }
                                                                                                                                        arrayList4.add(zzekVar3);
                                                                                                                                    } catch (IOException e9) {
                                                                                                                                        cursor3 = cursorQuery3;
                                                                                                                                        x4Var9.d().k().c(p3.n(str13), e9, "Failed to merge filter. appId");
                                                                                                                                    }
                                                                                                                                    if (!cursor3.moveToNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    cursorQuery3 = cursor3;
                                                                                                                                } catch (SQLiteException e10) {
                                                                                                                                    e = e10;
                                                                                                                                    cursor3 = cursorQuery3;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            cursor3.close();
                                                                                                                            map6 = aVar9;
                                                                                                                        } else {
                                                                                                                            cursor3 = cursorQuery3;
                                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                                            cursor3.close();
                                                                                                                        }
                                                                                                                    } catch (Throwable th2) {
                                                                                                                        th = th2;
                                                                                                                        cursor3 = cursorQuery3;
                                                                                                                    }
                                                                                                                } catch (SQLiteException e11) {
                                                                                                                    e = e11;
                                                                                                                    cursor3 = cursorQuery3;
                                                                                                                    x4Var9 = x4Var8;
                                                                                                                }
                                                                                                            } catch (SQLiteException e12) {
                                                                                                                e = e12;
                                                                                                                x4Var9 = x4Var8;
                                                                                                                cursor3 = null;
                                                                                                                x4Var9.d().k().c(p3.n(str13), e, str20);
                                                                                                                map6 = Collections.EMPTY_MAP;
                                                                                                                if (cursor3 != null) {
                                                                                                                    cursor3.close();
                                                                                                                }
                                                                                                                aVar8.put(strZzh2, map6);
                                                                                                                it8 = map6.keySet().iterator();
                                                                                                                while (it8.hasNext()) {
                                                                                                                    num2 = (Integer) it8.next();
                                                                                                                    iIntValue = num2.intValue();
                                                                                                                    if (this.e.contains(num2)) {
                                                                                                                        x4Var3.d().l().b(num2, "Skipping failed audience ID");
                                                                                                                    } else {
                                                                                                                        it9 = ((List) map6.get(num2)).iterator();
                                                                                                                        zH2 = true;
                                                                                                                        while (true) {
                                                                                                                            if (it9.hasNext()) {
                                                                                                                                map7 = map6;
                                                                                                                                it10 = it8;
                                                                                                                                map8 = aVar8;
                                                                                                                                pVar2 = pVar;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            zzek zzekVar4 = (zzek) it9.next();
                                                                                                                            map7 = map6;
                                                                                                                            it10 = it8;
                                                                                                                            baVar = new ba(this, this.d, iIntValue, zzekVar4);
                                                                                                                            Long l3 = this.g;
                                                                                                                            Long l4 = this.h;
                                                                                                                            iZzb = zzekVar4.zzb();
                                                                                                                            z9Var = (z9) this.f.get(num2);
                                                                                                                            if (z9Var == null) {
                                                                                                                                z4 = false;
                                                                                                                            } else {
                                                                                                                                z4 = z9Var.d.get(iZzb);
                                                                                                                            }
                                                                                                                            map8 = aVar8;
                                                                                                                            pVar2 = pVar;
                                                                                                                            zH2 = baVar.h(l3, l4, zzftVarA, pVar.c, pVar2, z4);
                                                                                                                            if (zH2) {
                                                                                                                                this.e.add(num2);
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            l(num2).b(baVar);
                                                                                                                            pVar = pVar2;
                                                                                                                            map6 = map7;
                                                                                                                            it8 = it10;
                                                                                                                            aVar8 = map8;
                                                                                                                        }
                                                                                                                        if (!zH2) {
                                                                                                                            this.e.add(num2);
                                                                                                                        }
                                                                                                                        pVar = pVar2;
                                                                                                                        map6 = map7;
                                                                                                                        it8 = it10;
                                                                                                                        aVar8 = map8;
                                                                                                                    }
                                                                                                                }
                                                                                                                it7 = it7;
                                                                                                                aaVar = aaVar2;
                                                                                                            }
                                                                                                        } catch (Throwable th3) {
                                                                                                            th = th3;
                                                                                                            cursor2 = null;
                                                                                                        }
                                                                                                    } catch (SQLiteException e13) {
                                                                                                        e = e13;
                                                                                                        aaVar2 = aaVar;
                                                                                                    }
                                                                                                    aVar8.put(strZzh2, map6);
                                                                                                } else {
                                                                                                    aaVar2 = aaVar;
                                                                                                }
                                                                                                it8 = map6.keySet().iterator();
                                                                                                while (it8.hasNext()) {
                                                                                                    num2 = (Integer) it8.next();
                                                                                                    iIntValue = num2.intValue();
                                                                                                    if (this.e.contains(num2)) {
                                                                                                        x4Var3.d().l().b(num2, "Skipping failed audience ID");
                                                                                                    } else {
                                                                                                        it9 = ((List) map6.get(num2)).iterator();
                                                                                                        zH2 = true;
                                                                                                        while (true) {
                                                                                                            if (it9.hasNext()) {
                                                                                                                map7 = map6;
                                                                                                                it10 = it8;
                                                                                                                map8 = aVar8;
                                                                                                                pVar2 = pVar;
                                                                                                                break;
                                                                                                            }
                                                                                                            zzek zzekVar5 = (zzek) it9.next();
                                                                                                            map7 = map6;
                                                                                                            it10 = it8;
                                                                                                            baVar = new ba(this, this.d, iIntValue, zzekVar5);
                                                                                                            Long l5 = this.g;
                                                                                                            Long l6 = this.h;
                                                                                                            iZzb = zzekVar5.zzb();
                                                                                                            z9Var = (z9) this.f.get(num2);
                                                                                                            if (z9Var == null) {
                                                                                                                z4 = false;
                                                                                                            } else {
                                                                                                                z4 = z9Var.d.get(iZzb);
                                                                                                            }
                                                                                                            map8 = aVar8;
                                                                                                            pVar2 = pVar;
                                                                                                            zH2 = baVar.h(l5, l6, zzftVarA, pVar.c, pVar2, z4);
                                                                                                            if (zH2) {
                                                                                                                this.e.add(num2);
                                                                                                                break;
                                                                                                            }
                                                                                                            l(num2).b(baVar);
                                                                                                            pVar = pVar2;
                                                                                                            map6 = map7;
                                                                                                            it8 = it10;
                                                                                                            aVar8 = map8;
                                                                                                        }
                                                                                                        if (!zH2) {
                                                                                                            this.e.add(num2);
                                                                                                        }
                                                                                                        pVar = pVar2;
                                                                                                        map6 = map7;
                                                                                                        it8 = it10;
                                                                                                        aVar8 = map8;
                                                                                                    }
                                                                                                }
                                                                                                it7 = it7;
                                                                                                aaVar = aaVar2;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (!list2.isEmpty()) {
                                                                                        aVar6 = new androidx.collection.a();
                                                                                        it4 = list2.iterator();
                                                                                        while (it4.hasNext()) {
                                                                                            zzgm zzgmVar = (zzgm) it4.next();
                                                                                            strZzf = zzgmVar.zzf();
                                                                                            map4 = (Map) aVar6.get(strZzf);
                                                                                            if (map4 == null) {
                                                                                                j jVarL8 = m9Var.L();
                                                                                                x4Var6 = jVarL8.a;
                                                                                                str10 = this.d;
                                                                                                jVarL8.h();
                                                                                                jVarL8.g();
                                                                                                com.google.android.gms.common.internal.g.e(str10);
                                                                                                com.google.android.gms.common.internal.g.e(strZzf);
                                                                                                aVar7 = new androidx.collection.a();
                                                                                                try {
                                                                                                    cursorQuery2 = jVarL8.y().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str10, strZzf}, null, null, null);
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                                                it5 = it4;
                                                                                                                while (true) {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                zzet zzetVar2 = (zzet) ((zzes) o9.A(zzet.zzc(), cursorQuery2.getBlob(1))).zzaD();
                                                                                                                                numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                                list5 = (List) aVar7.get(numValueOf5);
                                                                                                                                if (list5 == null) {
                                                                                                                                    x4Var7 = x4Var6;
                                                                                                                                    try {
                                                                                                                                        arrayList3 = new ArrayList();
                                                                                                                                        aVar7.put(numValueOf5, arrayList3);
                                                                                                                                    } catch (SQLiteException e14) {
                                                                                                                                        e = e14;
                                                                                                                                        str11 = str10;
                                                                                                                                        x4Var7.d().k().c(p3.n(str11), e, str20);
                                                                                                                                        map4 = Collections.EMPTY_MAP;
                                                                                                                                        if (cursorQuery2 != null) {
                                                                                                                                            cursorQuery2.close();
                                                                                                                                        }
                                                                                                                                        aVar6.put(strZzf, map4);
                                                                                                                                        for (Integer num5 : map4.keySet()) {
                                                                                                                                            int iIntValue2 = num5.intValue();
                                                                                                                                            if (this.e.contains(num5)) {
                                                                                                                                                x4Var3.d().l().b(num5, str8);
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            it6 = ((List) map4.get(num5)).iterator();
                                                                                                                                            zH = true;
                                                                                                                                            while (true) {
                                                                                                                                                if (it6.hasNext()) {
                                                                                                                                                    zzetVar = (zzet) it6.next();
                                                                                                                                                    map5 = map4;
                                                                                                                                                    if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                                                                                                                        n3 n3VarL = x4Var3.d().l();
                                                                                                                                                        if (zzetVar.zzj()) {
                                                                                                                                                            numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                                                                                                                        } else {
                                                                                                                                                            numValueOf4 = null;
                                                                                                                                                        }
                                                                                                                                                        n3VarL.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                                                                                                                        x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                                                                                                                                    }
                                                                                                                                                    if (zzetVar.zzj()) {
                                                                                                                                                    }
                                                                                                                                                    n3 n3VarM = x4Var3.d().m();
                                                                                                                                                    o3 o3VarN = p3.n(this.d);
                                                                                                                                                    if (zzetVar.zzj()) {
                                                                                                                                                        numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                                                                                                                    } else {
                                                                                                                                                        numValueOf3 = null;
                                                                                                                                                    }
                                                                                                                                                    n3VarM.c(o3VarN, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                                                                    this.e.add(num5);
                                                                                                                                                    map4 = map5;
                                                                                                                                                    str8 = str8;
                                                                                                                                                    aVar6 = aVar6;
                                                                                                                                                } else {
                                                                                                                                                    map5 = map4;
                                                                                                                                                    str8 = str8;
                                                                                                                                                    aVar6 = aVar6;
                                                                                                                                                }
                                                                                                                                                if (!zH) {
                                                                                                                                                    this.e.add(num5);
                                                                                                                                                }
                                                                                                                                                map4 = map5;
                                                                                                                                                str8 = str8;
                                                                                                                                                aVar6 = aVar6;
                                                                                                                                                l(num5).b(daVar);
                                                                                                                                                map4 = map5;
                                                                                                                                                str8 = str8;
                                                                                                                                                aVar6 = aVar6;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        it4 = it5;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    x4Var7 = x4Var6;
                                                                                                                                    arrayList3 = list5;
                                                                                                                                }
                                                                                                                                arrayList3.add(zzetVar2);
                                                                                                                                str11 = str10;
                                                                                                                                try {
                                                                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    str10 = str11;
                                                                                                                                    x4Var6 = x4Var7;
                                                                                                                                } catch (SQLiteException e15) {
                                                                                                                                    e = e15;
                                                                                                                                    x4Var7.d().k().c(p3.n(str11), e, str20);
                                                                                                                                    map4 = Collections.EMPTY_MAP;
                                                                                                                                    if (cursorQuery2 != null) {
                                                                                                                                        cursorQuery2.close();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (SQLiteException e16) {
                                                                                                                                e = e16;
                                                                                                                                x4Var7 = x4Var6;
                                                                                                                                str11 = str10;
                                                                                                                                x4Var7.d().k().c(p3.n(str11), e, str20);
                                                                                                                                map4 = Collections.EMPTY_MAP;
                                                                                                                                if (cursorQuery2 != null) {
                                                                                                                                    cursorQuery2.close();
                                                                                                                                }
                                                                                                                                aVar6.put(strZzf, map4);
                                                                                                                                while (r4.hasNext()) {
                                                                                                                                    int iIntValue3 = num5.intValue();
                                                                                                                                    if (this.e.contains(num5)) {
                                                                                                                                        x4Var3.d().l().b(num5, str8);
                                                                                                                                        break;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    it6 = ((List) map4.get(num5)).iterator();
                                                                                                                                    zH = true;
                                                                                                                                    while (true) {
                                                                                                                                        if (it6.hasNext()) {
                                                                                                                                            zzetVar = (zzet) it6.next();
                                                                                                                                            map5 = map4;
                                                                                                                                            if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                                                                                                                n3 n3VarL2 = x4Var3.d().l();
                                                                                                                                                if (zzetVar.zzj()) {
                                                                                                                                                    numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                                                                                                                } else {
                                                                                                                                                    numValueOf4 = null;
                                                                                                                                                }
                                                                                                                                                n3VarL2.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                                                                                                                x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                                                                                                                            }
                                                                                                                                            if (zzetVar.zzj()) {
                                                                                                                                            }
                                                                                                                                            n3 n3VarM2 = x4Var3.d().m();
                                                                                                                                            o3 o3VarN2 = p3.n(this.d);
                                                                                                                                            if (zzetVar.zzj()) {
                                                                                                                                                numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                                                                                                            } else {
                                                                                                                                                numValueOf3 = null;
                                                                                                                                            }
                                                                                                                                            n3VarM2.c(o3VarN2, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                                                            this.e.add(num5);
                                                                                                                                            map4 = map5;
                                                                                                                                            str8 = str8;
                                                                                                                                            aVar6 = aVar6;
                                                                                                                                        } else {
                                                                                                                                            map5 = map4;
                                                                                                                                            str8 = str8;
                                                                                                                                            aVar6 = aVar6;
                                                                                                                                        }
                                                                                                                                        if (!zH) {
                                                                                                                                            this.e.add(num5);
                                                                                                                                        }
                                                                                                                                        map4 = map5;
                                                                                                                                        str8 = str8;
                                                                                                                                        aVar6 = aVar6;
                                                                                                                                        l(num5).b(daVar);
                                                                                                                                        map4 = map5;
                                                                                                                                        str8 = str8;
                                                                                                                                        aVar6 = aVar6;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                it4 = it5;
                                                                                                                            }
                                                                                                                        } catch (IOException e17) {
                                                                                                                            x4Var7 = x4Var6;
                                                                                                                            str11 = str10;
                                                                                                                            x4Var7.d().k().c(p3.n(str11), e17, "Failed to merge filter");
                                                                                                                        }
                                                                                                                    } catch (SQLiteException e18) {
                                                                                                                        e = e18;
                                                                                                                    }
                                                                                                                }
                                                                                                                cursorQuery2.close();
                                                                                                                map4 = aVar7;
                                                                                                            } else {
                                                                                                                it5 = it4;
                                                                                                                map4 = Collections.EMPTY_MAP;
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                        } catch (Throwable th4) {
                                                                                                            th = th4;
                                                                                                            cursor = cursorQuery2;
                                                                                                            if (cursor != null) {
                                                                                                                cursor.close();
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (SQLiteException e19) {
                                                                                                        e = e19;
                                                                                                        it5 = it4;
                                                                                                    }
                                                                                                } catch (SQLiteException e20) {
                                                                                                    e = e20;
                                                                                                    it5 = it4;
                                                                                                    x4Var7 = x4Var6;
                                                                                                    str11 = str10;
                                                                                                    cursorQuery2 = null;
                                                                                                } catch (Throwable th5) {
                                                                                                    th = th5;
                                                                                                    cursor = null;
                                                                                                }
                                                                                                aVar6.put(strZzf, map4);
                                                                                            } else {
                                                                                                it5 = it4;
                                                                                            }
                                                                                            while (r4.hasNext()) {
                                                                                                int iIntValue4 = num5.intValue();
                                                                                                if (this.e.contains(num5)) {
                                                                                                    x4Var3.d().l().b(num5, str8);
                                                                                                    break;
                                                                                                    break;
                                                                                                }
                                                                                                it6 = ((List) map4.get(num5)).iterator();
                                                                                                zH = true;
                                                                                                while (true) {
                                                                                                    if (it6.hasNext()) {
                                                                                                        zzetVar = (zzet) it6.next();
                                                                                                        map5 = map4;
                                                                                                        if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                                                                            n3 n3VarL3 = x4Var3.d().l();
                                                                                                            if (zzetVar.zzj()) {
                                                                                                                numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                                                                            } else {
                                                                                                                numValueOf4 = null;
                                                                                                            }
                                                                                                            n3VarL3.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                                                                            x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                                                                                        }
                                                                                                        if (zzetVar.zzj()) {
                                                                                                        }
                                                                                                        n3 n3VarM3 = x4Var3.d().m();
                                                                                                        o3 o3VarN3 = p3.n(this.d);
                                                                                                        if (zzetVar.zzj()) {
                                                                                                            numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                                                                        } else {
                                                                                                            numValueOf3 = null;
                                                                                                        }
                                                                                                        n3VarM3.c(o3VarN3, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                        this.e.add(num5);
                                                                                                        map4 = map5;
                                                                                                        str8 = str8;
                                                                                                        aVar6 = aVar6;
                                                                                                    } else {
                                                                                                        map5 = map4;
                                                                                                        str8 = str8;
                                                                                                        aVar6 = aVar6;
                                                                                                    }
                                                                                                    if (!zH) {
                                                                                                        this.e.add(num5);
                                                                                                    }
                                                                                                    map4 = map5;
                                                                                                    str8 = str8;
                                                                                                    aVar6 = aVar6;
                                                                                                    l(num5).b(daVar);
                                                                                                    map4 = map5;
                                                                                                    str8 = str8;
                                                                                                    aVar6 = aVar6;
                                                                                                }
                                                                                            }
                                                                                            it4 = it5;
                                                                                        }
                                                                                    }
                                                                                    arrayList2 = new ArrayList();
                                                                                    Set<Integer> setKeySet = this.f.keySet();
                                                                                    setKeySet.removeAll(this.e);
                                                                                    for (Integer num6 : setKeySet) {
                                                                                        int iIntValue5 = num6.intValue();
                                                                                        z9 z9Var2 = (z9) this.f.get(num6);
                                                                                        com.google.android.gms.common.internal.g.i(z9Var2);
                                                                                        zzfp zzfpVarA = z9Var2.a(iIntValue5);
                                                                                        arrayList2.add(zzfpVarA);
                                                                                        jVarL2 = m9Var.L();
                                                                                        x4Var5 = jVarL2.a;
                                                                                        str9 = this.d;
                                                                                        zzgi zzgiVarZzd = zzfpVarA.zzd();
                                                                                        jVarL2.h();
                                                                                        jVarL2.g();
                                                                                        com.google.android.gms.common.internal.g.e(str9);
                                                                                        com.google.android.gms.common.internal.g.i(zzgiVarZzd);
                                                                                        byte[] bArrZzbx = zzgiVarZzd.zzbx();
                                                                                        contentValues = new ContentValues();
                                                                                        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str9);
                                                                                        contentValues.put(str5, num6);
                                                                                        contentValues.put("current_results", bArrZzbx);
                                                                                        try {
                                                                                            try {
                                                                                                if (jVarL2.y().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                                    x4Var5.d().k().b(p3.n(str9), "Failed to insert filter results (got -1). appId");
                                                                                                }
                                                                                            } catch (SQLiteException e21) {
                                                                                                e = e21;
                                                                                                x4Var5.d().k().c(p3.n(str9), e, "Error storing filter results. appId");
                                                                                            }
                                                                                        } catch (SQLiteException e22) {
                                                                                            e = e22;
                                                                                        }
                                                                                    }
                                                                                    return arrayList2;
                                                                                }
                                                                            } catch (SQLiteException e23) {
                                                                                e = e23;
                                                                                cursorRawQuery = null;
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                r6 = 0;
                                                                                if (r6 != 0) {
                                                                                    r6.close();
                                                                                }
                                                                                throw th;
                                                                            }
                                                                            cursorRawQuery.close();
                                                                            com.google.android.gms.common.internal.g.e(str19);
                                                                            aVar5 = new androidx.collection.a();
                                                                            if (!map.isEmpty()) {
                                                                                it2 = map.keySet().iterator();
                                                                                while (it2.hasNext()) {
                                                                                    num = (Integer) it2.next();
                                                                                    num.getClass();
                                                                                    zzgiVar3 = (zzgi) map.get(num);
                                                                                    list4 = (List) aVar4.get(num);
                                                                                    if (list4 != null) {
                                                                                    }
                                                                                    map3 = aVar4;
                                                                                    it3 = it2;
                                                                                    x4Var4 = x4Var10;
                                                                                    aVar5.put(num, zzgiVar3);
                                                                                    aVar4 = map3;
                                                                                    it2 = it3;
                                                                                    str17 = str17;
                                                                                    x4Var10 = x4Var4;
                                                                                }
                                                                            }
                                                                            str4 = str17;
                                                                            x4Var3 = x4Var10;
                                                                            map2 = aVar5;
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            r6 = hashSet;
                                                                        }
                                                                    } else {
                                                                        str4 = "audience_id";
                                                                        x4Var3 = x4Var10;
                                                                        map2 = map;
                                                                    }
                                                                    while (r16.hasNext()) {
                                                                        num3.getClass();
                                                                        zzgiVar = (zzgi) map2.get(num3);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        aVar2 = new androidx.collection.a();
                                                                        if (zzgiVar != null) {
                                                                            while (r3.hasNext()) {
                                                                                if (zzfrVar.zzh()) {
                                                                                    zzgi zzgiVar6 = zzgiVar;
                                                                                    Integer numValueOf9 = Integer.valueOf(zzfrVar.zza());
                                                                                    if (zzfrVar.zzg()) {
                                                                                        lValueOf = Long.valueOf(zzfrVar.zzb());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    aVar2.put(numValueOf9, lValueOf);
                                                                                    zzgiVar = zzgiVar6;
                                                                                }
                                                                            }
                                                                        }
                                                                        zzgiVar2 = zzgiVar;
                                                                        aVar3 = new androidx.collection.a();
                                                                        if (zzgiVar2 != null) {
                                                                            it = zzgiVar2.zzj().iterator();
                                                                            while (it.hasNext()) {
                                                                                zzgkVar = (zzgk) it.next();
                                                                                if (!zzgkVar.zzi()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map12 = map2;
                                                                        if (zzgiVar2 != null) {
                                                                            i = 0;
                                                                            while (i < zzgiVar2.zzd() * 64) {
                                                                                if (o9.I(i, zzgiVar2.zzk())) {
                                                                                    z3 = zO;
                                                                                    x4Var3.d().l().c(num3, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                    bitSet2.set(i);
                                                                                    if (o9.I(i, zzgiVar2.zzi())) {
                                                                                        bitSet.set(i);
                                                                                    }
                                                                                    i++;
                                                                                    zO = z3;
                                                                                } else {
                                                                                    z3 = zO;
                                                                                }
                                                                                aVar2.remove(Integer.valueOf(i));
                                                                                i++;
                                                                                zO = z3;
                                                                            }
                                                                        }
                                                                        boolean z6 = zO;
                                                                        zzgi zzgiVar7 = (zzgi) map.get(num3);
                                                                        if (zO2) {
                                                                            while (r2.hasNext()) {
                                                                                int iZzb3 = zzekVar2.zzb();
                                                                                Integer num7 = num3;
                                                                                jLongValue = this.h.longValue() / 1000;
                                                                                if (zzekVar2.zzm()) {
                                                                                    jLongValue = this.g.longValue() / 1000;
                                                                                }
                                                                                numValueOf = Integer.valueOf(iZzb3);
                                                                                if (aVar2.containsKey(numValueOf)) {
                                                                                    aVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                }
                                                                                if (aVar3.containsKey(numValueOf)) {
                                                                                    aVar3.put(numValueOf, Long.valueOf(jLongValue));
                                                                                }
                                                                                num3 = num7;
                                                                            }
                                                                        }
                                                                        this.f.put(num3, new z9(this, this.d, zzgiVar7, bitSet, bitSet2, aVar2, aVar3));
                                                                        zO = z6;
                                                                        aVar = aVar;
                                                                        map = map;
                                                                        str16 = str16;
                                                                        map2 = map12;
                                                                    }
                                                                    str5 = str4;
                                                                }
                                                                str7 = str16;
                                                                String str21 = str3;
                                                                str8 = "Skipping failed audience ID";
                                                                if (!list.isEmpty()) {
                                                                    aaVar = new aa(this);
                                                                    aVar8 = new androidx.collection.a();
                                                                    it7 = list.iterator();
                                                                    while (it7.hasNext()) {
                                                                        zzftVar = (zzft) it7.next();
                                                                        zzftVarA = aaVar.a(zzftVar, this.d);
                                                                        if (zzftVarA != null) {
                                                                            jVarL3 = m9Var.L();
                                                                            str12 = this.d;
                                                                            strZzh = zzftVarA.zzh();
                                                                            pVarC = jVarL3.C(str12, zzftVar.zzh());
                                                                            if (pVarC == null) {
                                                                                x4 x4Var13 = jVarL3.a;
                                                                                x4Var13.d().m().c(p3.n(str12), x4Var13.q().d(strZzh), "Event aggregate wasn't created during raw event logging. appId, event");
                                                                                pVar = new p(str12, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                                                                            } else {
                                                                                pVar = new p(pVarC.a, pVarC.b, pVarC.c + 1, pVarC.d + 1, pVarC.e + 1, pVarC.f, pVarC.g, pVarC.h, pVarC.i, pVarC.j, pVarC.k);
                                                                            }
                                                                            m9Var.L().n(pVar);
                                                                            strZzh2 = zzftVarA.zzh();
                                                                            map6 = (Map) aVar8.get(strZzh2);
                                                                            if (map6 == null) {
                                                                                j jVarL9 = m9Var.L();
                                                                                x4Var8 = jVarL9.a;
                                                                                str13 = this.d;
                                                                                jVarL9.h();
                                                                                jVarL9.g();
                                                                                com.google.android.gms.common.internal.g.e(str13);
                                                                                com.google.android.gms.common.internal.g.e(strZzh2);
                                                                                aVar9 = new androidx.collection.a();
                                                                                aaVar2 = aaVar;
                                                                                cursorQuery3 = jVarL9.y().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str13, strZzh2}, null, null, null);
                                                                                if (cursorQuery3.moveToFirst()) {
                                                                                    x4Var9 = x4Var8;
                                                                                    while (true) {
                                                                                        zzek zzekVar6 = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery3.getBlob(1))).zzaD();
                                                                                        numValueOf6 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                        list6 = (List) aVar9.get(numValueOf6);
                                                                                        if (list6 == null) {
                                                                                            cursor3 = cursorQuery3;
                                                                                            arrayList4 = new ArrayList();
                                                                                            aVar9.put(numValueOf6, arrayList4);
                                                                                        } else {
                                                                                            cursor3 = cursorQuery3;
                                                                                            arrayList4 = list6;
                                                                                        }
                                                                                        arrayList4.add(zzekVar6);
                                                                                        if (!cursor3.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        cursorQuery3 = cursor3;
                                                                                    }
                                                                                    cursor3.close();
                                                                                    map6 = aVar9;
                                                                                } else {
                                                                                    cursor3 = cursorQuery3;
                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                    cursor3.close();
                                                                                }
                                                                                aVar8.put(strZzh2, map6);
                                                                            } else {
                                                                                aaVar2 = aaVar;
                                                                            }
                                                                            it8 = map6.keySet().iterator();
                                                                            while (it8.hasNext()) {
                                                                                num2 = (Integer) it8.next();
                                                                                iIntValue = num2.intValue();
                                                                                if (this.e.contains(num2)) {
                                                                                    x4Var3.d().l().b(num2, "Skipping failed audience ID");
                                                                                } else {
                                                                                    it9 = ((List) map6.get(num2)).iterator();
                                                                                    zH2 = true;
                                                                                    while (true) {
                                                                                        if (it9.hasNext()) {
                                                                                            map7 = map6;
                                                                                            it10 = it8;
                                                                                            map8 = aVar8;
                                                                                            pVar2 = pVar;
                                                                                            break;
                                                                                        }
                                                                                        zzek zzekVar7 = (zzek) it9.next();
                                                                                        map7 = map6;
                                                                                        it10 = it8;
                                                                                        baVar = new ba(this, this.d, iIntValue, zzekVar7);
                                                                                        Long l7 = this.g;
                                                                                        Long l8 = this.h;
                                                                                        iZzb = zzekVar7.zzb();
                                                                                        z9Var = (z9) this.f.get(num2);
                                                                                        if (z9Var == null) {
                                                                                            z4 = false;
                                                                                        } else {
                                                                                            z4 = z9Var.d.get(iZzb);
                                                                                        }
                                                                                        map8 = aVar8;
                                                                                        pVar2 = pVar;
                                                                                        zH2 = baVar.h(l7, l8, zzftVarA, pVar.c, pVar2, z4);
                                                                                        if (zH2) {
                                                                                            this.e.add(num2);
                                                                                            break;
                                                                                        }
                                                                                        l(num2).b(baVar);
                                                                                        pVar = pVar2;
                                                                                        map6 = map7;
                                                                                        it8 = it10;
                                                                                        aVar8 = map8;
                                                                                    }
                                                                                    if (!zH2) {
                                                                                        this.e.add(num2);
                                                                                    }
                                                                                    pVar = pVar2;
                                                                                    map6 = map7;
                                                                                    it8 = it10;
                                                                                    aVar8 = map8;
                                                                                }
                                                                            }
                                                                            it7 = it7;
                                                                            aaVar = aaVar2;
                                                                        }
                                                                    }
                                                                }
                                                                if (!list2.isEmpty()) {
                                                                    aVar6 = new androidx.collection.a();
                                                                    it4 = list2.iterator();
                                                                    while (it4.hasNext()) {
                                                                        zzgm zzgmVar2 = (zzgm) it4.next();
                                                                        strZzf = zzgmVar2.zzf();
                                                                        map4 = (Map) aVar6.get(strZzf);
                                                                        if (map4 == null) {
                                                                            j jVarL10 = m9Var.L();
                                                                            x4Var6 = jVarL10.a;
                                                                            str10 = this.d;
                                                                            jVarL10.h();
                                                                            jVarL10.g();
                                                                            com.google.android.gms.common.internal.g.e(str10);
                                                                            com.google.android.gms.common.internal.g.e(strZzf);
                                                                            aVar7 = new androidx.collection.a();
                                                                            cursorQuery2 = jVarL10.y().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str10, strZzf}, null, null, null);
                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                it5 = it4;
                                                                                while (true) {
                                                                                    zzet zzetVar3 = (zzet) ((zzes) o9.A(zzet.zzc(), cursorQuery2.getBlob(1))).zzaD();
                                                                                    numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                    list5 = (List) aVar7.get(numValueOf5);
                                                                                    if (list5 == null) {
                                                                                        x4Var7 = x4Var6;
                                                                                        arrayList3 = new ArrayList();
                                                                                        aVar7.put(numValueOf5, arrayList3);
                                                                                    } else {
                                                                                        x4Var7 = x4Var6;
                                                                                        arrayList3 = list5;
                                                                                    }
                                                                                    arrayList3.add(zzetVar3);
                                                                                    str11 = str10;
                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    str10 = str11;
                                                                                    x4Var6 = x4Var7;
                                                                                }
                                                                                cursorQuery2.close();
                                                                                map4 = aVar7;
                                                                            } else {
                                                                                it5 = it4;
                                                                                map4 = Collections.EMPTY_MAP;
                                                                                cursorQuery2.close();
                                                                            }
                                                                            aVar6.put(strZzf, map4);
                                                                        } else {
                                                                            it5 = it4;
                                                                        }
                                                                        while (r4.hasNext()) {
                                                                            int iIntValue6 = num5.intValue();
                                                                            if (this.e.contains(num5)) {
                                                                                x4Var3.d().l().b(num5, str8);
                                                                                break;
                                                                                break;
                                                                            }
                                                                            it6 = ((List) map4.get(num5)).iterator();
                                                                            zH = true;
                                                                            while (true) {
                                                                                if (it6.hasNext()) {
                                                                                    zzetVar = (zzet) it6.next();
                                                                                    map5 = map4;
                                                                                    if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                                                        n3 n3VarL4 = x4Var3.d().l();
                                                                                        if (zzetVar.zzj()) {
                                                                                            numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                                                        } else {
                                                                                            numValueOf4 = null;
                                                                                        }
                                                                                        n3VarL4.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                                                        x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                                                                    }
                                                                                    if (zzetVar.zzj()) {
                                                                                    }
                                                                                    n3 n3VarM4 = x4Var3.d().m();
                                                                                    o3 o3VarN4 = p3.n(this.d);
                                                                                    if (zzetVar.zzj()) {
                                                                                        numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                                                    } else {
                                                                                        numValueOf3 = null;
                                                                                    }
                                                                                    n3VarM4.c(o3VarN4, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                    this.e.add(num5);
                                                                                    map4 = map5;
                                                                                    str8 = str8;
                                                                                    aVar6 = aVar6;
                                                                                } else {
                                                                                    map5 = map4;
                                                                                    str8 = str8;
                                                                                    aVar6 = aVar6;
                                                                                }
                                                                                if (!zH) {
                                                                                    this.e.add(num5);
                                                                                }
                                                                                map4 = map5;
                                                                                str8 = str8;
                                                                                aVar6 = aVar6;
                                                                                l(num5).b(daVar);
                                                                                map4 = map5;
                                                                                str8 = str8;
                                                                                aVar6 = aVar6;
                                                                            }
                                                                        }
                                                                        it4 = it5;
                                                                    }
                                                                }
                                                                arrayList2 = new ArrayList();
                                                                Set<Integer> setKeySet2 = this.f.keySet();
                                                                setKeySet2.removeAll(this.e);
                                                                while (r3.hasNext()) {
                                                                    int iIntValue7 = num6.intValue();
                                                                    z9 z9Var3 = (z9) this.f.get(num6);
                                                                    com.google.android.gms.common.internal.g.i(z9Var3);
                                                                    zzfp zzfpVarA2 = z9Var3.a(iIntValue7);
                                                                    arrayList2.add(zzfpVarA2);
                                                                    jVarL2 = m9Var.L();
                                                                    x4Var5 = jVarL2.a;
                                                                    str9 = this.d;
                                                                    zzgi zzgiVarZzd2 = zzfpVarA2.zzd();
                                                                    jVarL2.h();
                                                                    jVarL2.g();
                                                                    com.google.android.gms.common.internal.g.e(str9);
                                                                    com.google.android.gms.common.internal.g.i(zzgiVarZzd2);
                                                                    byte[] bArrZzbx2 = zzgiVarZzd2.zzbx();
                                                                    contentValues = new ContentValues();
                                                                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str9);
                                                                    contentValues.put(str5, num6);
                                                                    contentValues.put("current_results", bArrZzbx2);
                                                                    if (jVarL2.y().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                        x4Var5.d().k().b(p3.n(str9), "Failed to insert filter results (got -1). appId");
                                                                    }
                                                                }
                                                                return arrayList2;
                                                            }
                                                        }
                                                        try {
                                                            if (!cursorQuery.moveToNext()) {
                                                                break;
                                                            }
                                                            x4Var = x4Var2;
                                                            str15 = str3;
                                                            str2 = str2;
                                                        } catch (SQLiteException e24) {
                                                            e = e24;
                                                            x4Var2.d().k().c(p3.n(str2), e, "Database error querying filter results. appId");
                                                            Map map13 = Collections.EMPTY_MAP;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            map = map13;
                                                        }
                                                    }
                                                    cursorQuery.close();
                                                    map = aVar10;
                                                } else {
                                                    Map map14 = Collections.EMPTY_MAP;
                                                    cursorQuery.close();
                                                    map = map14;
                                                    str3 = "Database error querying filters. appId";
                                                }
                                                if (map.isEmpty()) {
                                                    str5 = "audience_id";
                                                    x4Var3 = x4Var10;
                                                } else {
                                                    HashSet<Integer> hashSet2 = new HashSet(map.keySet());
                                                    if (z2) {
                                                        String str110 = this.d;
                                                        jVarL = m9Var.L();
                                                        str6 = this.d;
                                                        jVarL.h();
                                                        jVarL.g();
                                                        com.google.android.gms.common.internal.g.e(str6);
                                                        aVar4 = new androidx.collection.a();
                                                        cursorRawQuery = jVarL.y().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                        if (cursorRawQuery.moveToFirst()) {
                                                            do {
                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                arrayList = (List) aVar4.get(numValueOf2);
                                                                if (arrayList == null) {
                                                                    arrayList = new ArrayList();
                                                                    aVar4.put(numValueOf2, arrayList);
                                                                }
                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                            } while (cursorRawQuery.moveToNext());
                                                        } else {
                                                            aVar4 = Collections.EMPTY_MAP;
                                                        }
                                                        cursorRawQuery.close();
                                                        com.google.android.gms.common.internal.g.e(str110);
                                                        aVar5 = new androidx.collection.a();
                                                        if (!map.isEmpty()) {
                                                            it2 = map.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.getClass();
                                                                zzgiVar3 = (zzgi) map.get(num);
                                                                list4 = (List) aVar4.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map3 = aVar4;
                                                                it3 = it2;
                                                                x4Var4 = x4Var10;
                                                                aVar5.put(num, zzgiVar3);
                                                                aVar4 = map3;
                                                                it2 = it3;
                                                                str17 = str17;
                                                                x4Var10 = x4Var4;
                                                            }
                                                        }
                                                        str4 = str17;
                                                        x4Var3 = x4Var10;
                                                        map2 = aVar5;
                                                    } else {
                                                        str4 = "audience_id";
                                                        x4Var3 = x4Var10;
                                                        map2 = map;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num3.getClass();
                                                        zzgiVar = (zzgi) map2.get(num3);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        aVar2 = new androidx.collection.a();
                                                        if (zzgiVar != null) {
                                                            while (r3.hasNext()) {
                                                                if (zzfrVar.zzh()) {
                                                                    zzgi zzgiVar8 = zzgiVar;
                                                                    Integer numValueOf10 = Integer.valueOf(zzfrVar.zza());
                                                                    if (zzfrVar.zzg()) {
                                                                        lValueOf = Long.valueOf(zzfrVar.zzb());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    aVar2.put(numValueOf10, lValueOf);
                                                                    zzgiVar = zzgiVar8;
                                                                }
                                                            }
                                                        }
                                                        zzgiVar2 = zzgiVar;
                                                        aVar3 = new androidx.collection.a();
                                                        if (zzgiVar2 != null) {
                                                            it = zzgiVar2.zzj().iterator();
                                                            while (it.hasNext()) {
                                                                zzgkVar = (zzgk) it.next();
                                                                if (!zzgkVar.zzi()) {
                                                                }
                                                            }
                                                        }
                                                        Map map15 = map2;
                                                        if (zzgiVar2 != null) {
                                                            i = 0;
                                                            while (i < zzgiVar2.zzd() * 64) {
                                                                if (o9.I(i, zzgiVar2.zzk())) {
                                                                    z3 = zO;
                                                                    x4Var3.d().l().c(num3, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                    bitSet2.set(i);
                                                                    if (o9.I(i, zzgiVar2.zzi())) {
                                                                        bitSet.set(i);
                                                                    }
                                                                    i++;
                                                                    zO = z3;
                                                                } else {
                                                                    z3 = zO;
                                                                }
                                                                aVar2.remove(Integer.valueOf(i));
                                                                i++;
                                                                zO = z3;
                                                            }
                                                        }
                                                        boolean z7 = zO;
                                                        zzgi zzgiVar9 = (zzgi) map.get(num3);
                                                        if (zO2) {
                                                            while (r2.hasNext()) {
                                                                int iZzb4 = zzekVar2.zzb();
                                                                Integer num8 = num3;
                                                                jLongValue = this.h.longValue() / 1000;
                                                                if (zzekVar2.zzm()) {
                                                                    jLongValue = this.g.longValue() / 1000;
                                                                }
                                                                numValueOf = Integer.valueOf(iZzb4);
                                                                if (aVar2.containsKey(numValueOf)) {
                                                                    aVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                if (aVar3.containsKey(numValueOf)) {
                                                                    aVar3.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                num3 = num8;
                                                            }
                                                        }
                                                        this.f.put(num3, new z9(this, this.d, zzgiVar9, bitSet, bitSet2, aVar2, aVar3));
                                                        zO = z7;
                                                        aVar = aVar;
                                                        map = map;
                                                        str16 = str16;
                                                        map2 = map15;
                                                    }
                                                    str5 = str4;
                                                }
                                                str7 = str16;
                                                String str22 = str3;
                                                str8 = "Skipping failed audience ID";
                                                if (!list.isEmpty()) {
                                                    aaVar = new aa(this);
                                                    aVar8 = new androidx.collection.a();
                                                    it7 = list.iterator();
                                                    while (it7.hasNext()) {
                                                        zzftVar = (zzft) it7.next();
                                                        zzftVarA = aaVar.a(zzftVar, this.d);
                                                        if (zzftVarA != null) {
                                                            jVarL3 = m9Var.L();
                                                            str12 = this.d;
                                                            strZzh = zzftVarA.zzh();
                                                            pVarC = jVarL3.C(str12, zzftVar.zzh());
                                                            if (pVarC == null) {
                                                                x4 x4Var14 = jVarL3.a;
                                                                x4Var14.d().m().c(p3.n(str12), x4Var14.q().d(strZzh), "Event aggregate wasn't created during raw event logging. appId, event");
                                                                pVar = new p(str12, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                                                            } else {
                                                                pVar = new p(pVarC.a, pVarC.b, pVarC.c + 1, pVarC.d + 1, pVarC.e + 1, pVarC.f, pVarC.g, pVarC.h, pVarC.i, pVarC.j, pVarC.k);
                                                            }
                                                            m9Var.L().n(pVar);
                                                            strZzh2 = zzftVarA.zzh();
                                                            map6 = (Map) aVar8.get(strZzh2);
                                                            if (map6 == null) {
                                                                j jVarL11 = m9Var.L();
                                                                x4Var8 = jVarL11.a;
                                                                str13 = this.d;
                                                                jVarL11.h();
                                                                jVarL11.g();
                                                                com.google.android.gms.common.internal.g.e(str13);
                                                                com.google.android.gms.common.internal.g.e(strZzh2);
                                                                aVar9 = new androidx.collection.a();
                                                                aaVar2 = aaVar;
                                                                cursorQuery3 = jVarL11.y().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str13, strZzh2}, null, null, null);
                                                                if (cursorQuery3.moveToFirst()) {
                                                                    x4Var9 = x4Var8;
                                                                    while (true) {
                                                                        zzek zzekVar8 = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery3.getBlob(1))).zzaD();
                                                                        numValueOf6 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                        list6 = (List) aVar9.get(numValueOf6);
                                                                        if (list6 == null) {
                                                                            cursor3 = cursorQuery3;
                                                                            arrayList4 = new ArrayList();
                                                                            aVar9.put(numValueOf6, arrayList4);
                                                                        } else {
                                                                            cursor3 = cursorQuery3;
                                                                            arrayList4 = list6;
                                                                        }
                                                                        arrayList4.add(zzekVar8);
                                                                        if (!cursor3.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        cursorQuery3 = cursor3;
                                                                    }
                                                                    cursor3.close();
                                                                    map6 = aVar9;
                                                                } else {
                                                                    cursor3 = cursorQuery3;
                                                                    map6 = Collections.EMPTY_MAP;
                                                                    cursor3.close();
                                                                }
                                                                aVar8.put(strZzh2, map6);
                                                            } else {
                                                                aaVar2 = aaVar;
                                                            }
                                                            it8 = map6.keySet().iterator();
                                                            while (it8.hasNext()) {
                                                                num2 = (Integer) it8.next();
                                                                iIntValue = num2.intValue();
                                                                if (this.e.contains(num2)) {
                                                                    x4Var3.d().l().b(num2, "Skipping failed audience ID");
                                                                } else {
                                                                    it9 = ((List) map6.get(num2)).iterator();
                                                                    zH2 = true;
                                                                    while (true) {
                                                                        if (it9.hasNext()) {
                                                                            map7 = map6;
                                                                            it10 = it8;
                                                                            map8 = aVar8;
                                                                            pVar2 = pVar;
                                                                            break;
                                                                        }
                                                                        zzek zzekVar9 = (zzek) it9.next();
                                                                        map7 = map6;
                                                                        it10 = it8;
                                                                        baVar = new ba(this, this.d, iIntValue, zzekVar9);
                                                                        Long l9 = this.g;
                                                                        Long l10 = this.h;
                                                                        iZzb = zzekVar9.zzb();
                                                                        z9Var = (z9) this.f.get(num2);
                                                                        if (z9Var == null) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = z9Var.d.get(iZzb);
                                                                        }
                                                                        map8 = aVar8;
                                                                        pVar2 = pVar;
                                                                        zH2 = baVar.h(l9, l10, zzftVarA, pVar.c, pVar2, z4);
                                                                        if (zH2) {
                                                                            this.e.add(num2);
                                                                            break;
                                                                        }
                                                                        l(num2).b(baVar);
                                                                        pVar = pVar2;
                                                                        map6 = map7;
                                                                        it8 = it10;
                                                                        aVar8 = map8;
                                                                    }
                                                                    if (!zH2) {
                                                                        this.e.add(num2);
                                                                    }
                                                                    pVar = pVar2;
                                                                    map6 = map7;
                                                                    it8 = it10;
                                                                    aVar8 = map8;
                                                                }
                                                            }
                                                            it7 = it7;
                                                            aaVar = aaVar2;
                                                        }
                                                    }
                                                }
                                                if (!list2.isEmpty()) {
                                                    aVar6 = new androidx.collection.a();
                                                    it4 = list2.iterator();
                                                    while (it4.hasNext()) {
                                                        zzgm zzgmVar3 = (zzgm) it4.next();
                                                        strZzf = zzgmVar3.zzf();
                                                        map4 = (Map) aVar6.get(strZzf);
                                                        if (map4 == null) {
                                                            j jVarL12 = m9Var.L();
                                                            x4Var6 = jVarL12.a;
                                                            str10 = this.d;
                                                            jVarL12.h();
                                                            jVarL12.g();
                                                            com.google.android.gms.common.internal.g.e(str10);
                                                            com.google.android.gms.common.internal.g.e(strZzf);
                                                            aVar7 = new androidx.collection.a();
                                                            cursorQuery2 = jVarL12.y().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str10, strZzf}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                it5 = it4;
                                                                while (true) {
                                                                    zzet zzetVar4 = (zzet) ((zzes) o9.A(zzet.zzc(), cursorQuery2.getBlob(1))).zzaD();
                                                                    numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) aVar7.get(numValueOf5);
                                                                    if (list5 == null) {
                                                                        x4Var7 = x4Var6;
                                                                        arrayList3 = new ArrayList();
                                                                        aVar7.put(numValueOf5, arrayList3);
                                                                    } else {
                                                                        x4Var7 = x4Var6;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(zzetVar4);
                                                                    str11 = str10;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    str10 = str11;
                                                                    x4Var6 = x4Var7;
                                                                }
                                                                cursorQuery2.close();
                                                                map4 = aVar7;
                                                            } else {
                                                                it5 = it4;
                                                                map4 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            aVar6.put(strZzf, map4);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        while (r4.hasNext()) {
                                                            int iIntValue8 = num5.intValue();
                                                            if (this.e.contains(num5)) {
                                                                x4Var3.d().l().b(num5, str8);
                                                                break;
                                                                break;
                                                            }
                                                            it6 = ((List) map4.get(num5)).iterator();
                                                            zH = true;
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    zzetVar = (zzet) it6.next();
                                                                    map5 = map4;
                                                                    if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                                        n3 n3VarL5 = x4Var3.d().l();
                                                                        if (zzetVar.zzj()) {
                                                                            numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                                        } else {
                                                                            numValueOf4 = null;
                                                                        }
                                                                        n3VarL5.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                                        x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                                                    }
                                                                    if (zzetVar.zzj()) {
                                                                    }
                                                                    n3 n3VarM5 = x4Var3.d().m();
                                                                    o3 o3VarN5 = p3.n(this.d);
                                                                    if (zzetVar.zzj()) {
                                                                        numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                                    } else {
                                                                        numValueOf3 = null;
                                                                    }
                                                                    n3VarM5.c(o3VarN5, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                    this.e.add(num5);
                                                                    map4 = map5;
                                                                    str8 = str8;
                                                                    aVar6 = aVar6;
                                                                } else {
                                                                    map5 = map4;
                                                                    str8 = str8;
                                                                    aVar6 = aVar6;
                                                                }
                                                                if (!zH) {
                                                                    this.e.add(num5);
                                                                }
                                                                map4 = map5;
                                                                str8 = str8;
                                                                aVar6 = aVar6;
                                                                l(num5).b(daVar);
                                                                map4 = map5;
                                                                str8 = str8;
                                                                aVar6 = aVar6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                Set<Integer> setKeySet3 = this.f.keySet();
                                                setKeySet3.removeAll(this.e);
                                                while (r3.hasNext()) {
                                                    int iIntValue9 = num6.intValue();
                                                    z9 z9Var4 = (z9) this.f.get(num6);
                                                    com.google.android.gms.common.internal.g.i(z9Var4);
                                                    zzfp zzfpVarA3 = z9Var4.a(iIntValue9);
                                                    arrayList2.add(zzfpVarA3);
                                                    jVarL2 = m9Var.L();
                                                    x4Var5 = jVarL2.a;
                                                    str9 = this.d;
                                                    zzgi zzgiVarZzd3 = zzfpVarA3.zzd();
                                                    jVarL2.h();
                                                    jVarL2.g();
                                                    com.google.android.gms.common.internal.g.e(str9);
                                                    com.google.android.gms.common.internal.g.i(zzgiVarZzd3);
                                                    byte[] bArrZzbx3 = zzgiVarZzd3.zzbx();
                                                    contentValues = new ContentValues();
                                                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str9);
                                                    contentValues.put(str5, num6);
                                                    contentValues.put("current_results", bArrZzbx3);
                                                    if (jVarL2.y().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        x4Var5.d().k().b(p3.n(str9), "Failed to insert filter results (got -1). appId");
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        cursorQuery4.close();
                                    } else {
                                        z2 = z;
                                        str16 = "data";
                                        cursorQuery4.close();
                                    }
                                } catch (SQLiteException e25) {
                                    e = e25;
                                    z2 = z;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                r7 = jVarL5;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e26) {
                            e = e26;
                            z2 = z;
                            str16 = "data";
                            cursorQuery4 = null;
                        } catch (Throwable th9) {
                            th = th9;
                            r7 = 0;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                        j jVarL13 = m9Var.L();
                        x4Var = jVarL13.a;
                        str2 = this.d;
                        jVarL13.h();
                        jVarL13.g();
                        com.google.android.gms.common.internal.g.e(str2);
                        cursorQuery = jVarL13.y().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str2}, null, null, null);
                        if (cursorQuery.moveToFirst()) {
                            Map map16 = Collections.EMPTY_MAP;
                            cursorQuery.close();
                            map = map16;
                            str3 = "Database error querying filters. appId";
                        } else {
                            aVar10 = new androidx.collection.a();
                            while (true) {
                                i2 = cursorQuery.getInt(0);
                                aVar10.put(Integer.valueOf(i2), (zzgi) ((zzgh) o9.A(zzgi.zze(), cursorQuery.getBlob(1))).zzaD());
                                x4Var2 = x4Var;
                                str3 = str15;
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                    break;
                                }
                                x4Var = x4Var2;
                                str15 = str3;
                                str2 = str2;
                            }
                            cursorQuery.close();
                            map = aVar10;
                        }
                        if (map.isEmpty()) {
                            str5 = "audience_id";
                            x4Var3 = x4Var10;
                        } else {
                            HashSet<Integer> hashSet3 = new HashSet(map.keySet());
                            if (z2) {
                                String str111 = this.d;
                                jVarL = m9Var.L();
                                str6 = this.d;
                                jVarL.h();
                                jVarL.g();
                                com.google.android.gms.common.internal.g.e(str6);
                                aVar4 = new androidx.collection.a();
                                cursorRawQuery = jVarL.y().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) aVar4.get(numValueOf2);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            aVar4.put(numValueOf2, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    aVar4 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                com.google.android.gms.common.internal.g.e(str111);
                                aVar5 = new androidx.collection.a();
                                if (!map.isEmpty()) {
                                    it2 = map.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.getClass();
                                        zzgiVar3 = (zzgi) map.get(num);
                                        list4 = (List) aVar4.get(num);
                                        if (list4 != null || list4.isEmpty()) {
                                            map3 = aVar4;
                                            it3 = it2;
                                            x4Var4 = x4Var10;
                                            aVar5.put(num, zzgiVar3);
                                            aVar4 = map3;
                                            it2 = it3;
                                            str17 = str17;
                                            x4Var10 = x4Var4;
                                        } else {
                                            map3 = aVar4;
                                            it3 = it2;
                                            List listD = m9Var.P().D(zzgiVar3.zzi(), list4);
                                            if (listD.isEmpty()) {
                                                aVar4 = map3;
                                                it2 = it3;
                                            } else {
                                                zzgh zzghVar = (zzgh) zzgiVar3.zzbB();
                                                zzghVar.zzf();
                                                zzghVar.zzb(listD);
                                                List listD2 = m9Var.P().D(zzgiVar3.zzk(), list4);
                                                zzghVar.zzh();
                                                zzghVar.zzd(listD2);
                                                ArrayList arrayList6 = new ArrayList();
                                                Iterator it12 = zzgiVar3.zzh().iterator();
                                                while (it12.hasNext()) {
                                                    Iterator it13 = it12;
                                                    zzfr zzfrVar2 = (zzfr) it12.next();
                                                    x4 x4Var15 = x4Var10;
                                                    if (!list4.contains(Integer.valueOf(zzfrVar2.zza()))) {
                                                        arrayList6.add(zzfrVar2);
                                                    }
                                                    it12 = it13;
                                                    x4Var10 = x4Var15;
                                                }
                                                x4Var4 = x4Var10;
                                                zzghVar.zze();
                                                zzghVar.zza(arrayList6);
                                                ArrayList arrayList7 = new ArrayList();
                                                for (zzgk zzgkVar2 : zzgiVar3.zzj()) {
                                                    if (!list4.contains(Integer.valueOf(zzgkVar2.zzb()))) {
                                                        arrayList7.add(zzgkVar2);
                                                    }
                                                }
                                                zzghVar.zzg();
                                                zzghVar.zzc(arrayList7);
                                                aVar5.put(num, (zzgi) zzghVar.zzaD());
                                                aVar4 = map3;
                                                it2 = it3;
                                                str17 = str17;
                                                x4Var10 = x4Var4;
                                            }
                                        }
                                    }
                                }
                                str4 = str17;
                                x4Var3 = x4Var10;
                                map2 = aVar5;
                            } else {
                                str4 = "audience_id";
                                x4Var3 = x4Var10;
                                map2 = map;
                            }
                            while (r16.hasNext()) {
                                num3.getClass();
                                zzgiVar = (zzgi) map2.get(num3);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                aVar2 = new androidx.collection.a();
                                if (zzgiVar != null && zzgiVar.zza() != 0) {
                                    while (r3.hasNext()) {
                                        if (zzfrVar.zzh()) {
                                            zzgi zzgiVar10 = zzgiVar;
                                            Integer numValueOf11 = Integer.valueOf(zzfrVar.zza());
                                            if (zzfrVar.zzg()) {
                                                lValueOf = Long.valueOf(zzfrVar.zzb());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar2.put(numValueOf11, lValueOf);
                                            zzgiVar = zzgiVar10;
                                        }
                                    }
                                }
                                zzgiVar2 = zzgiVar;
                                aVar3 = new androidx.collection.a();
                                if (zzgiVar2 != null && zzgiVar2.zzc() != 0) {
                                    it = zzgiVar2.zzj().iterator();
                                    while (it.hasNext()) {
                                        zzgkVar = (zzgk) it.next();
                                        if (!zzgkVar.zzi() && zzgkVar.zza() > 0) {
                                            aVar3.put(Integer.valueOf(zzgkVar.zzb()), Long.valueOf(zzgkVar.zzc(zzgkVar.zza() - 1)));
                                            it = it;
                                            map2 = map2;
                                        }
                                    }
                                }
                                Map map17 = map2;
                                if (zzgiVar2 != null) {
                                    i = 0;
                                    while (i < zzgiVar2.zzd() * 64) {
                                        if (o9.I(i, zzgiVar2.zzk())) {
                                            z3 = zO;
                                            x4Var3.d().l().c(num3, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                            bitSet2.set(i);
                                            if (o9.I(i, zzgiVar2.zzi())) {
                                                bitSet.set(i);
                                            }
                                            i++;
                                            zO = z3;
                                        } else {
                                            z3 = zO;
                                        }
                                        aVar2.remove(Integer.valueOf(i));
                                        i++;
                                        zO = z3;
                                    }
                                }
                                boolean z8 = zO;
                                zzgi zzgiVar11 = (zzgi) map.get(num3);
                                if (zO2 && z8 && (list3 = (List) aVar.get(num3)) != null && this.h != null && this.g != null) {
                                    while (r2.hasNext()) {
                                        int iZzb5 = zzekVar2.zzb();
                                        Integer num9 = num3;
                                        jLongValue = this.h.longValue() / 1000;
                                        if (zzekVar2.zzm()) {
                                            jLongValue = this.g.longValue() / 1000;
                                        }
                                        numValueOf = Integer.valueOf(iZzb5);
                                        if (aVar2.containsKey(numValueOf)) {
                                            aVar2.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        if (aVar3.containsKey(numValueOf)) {
                                            aVar3.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        num3 = num9;
                                    }
                                }
                                this.f.put(num3, new z9(this, this.d, zzgiVar11, bitSet, bitSet2, aVar2, aVar3));
                                zO = z8;
                                aVar = aVar;
                                map = map;
                                str16 = str16;
                                map2 = map17;
                            }
                            str5 = str4;
                        }
                        str7 = str16;
                        String str23 = str3;
                        str8 = "Skipping failed audience ID";
                        if (!list.isEmpty()) {
                            aaVar = new aa(this);
                            aVar8 = new androidx.collection.a();
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                zzftVar = (zzft) it7.next();
                                zzftVarA = aaVar.a(zzftVar, this.d);
                                if (zzftVarA != null) {
                                    jVarL3 = m9Var.L();
                                    str12 = this.d;
                                    strZzh = zzftVarA.zzh();
                                    pVarC = jVarL3.C(str12, zzftVar.zzh());
                                    if (pVarC == null) {
                                        x4 x4Var16 = jVarL3.a;
                                        x4Var16.d().m().c(p3.n(str12), x4Var16.q().d(strZzh), "Event aggregate wasn't created during raw event logging. appId, event");
                                        pVar = new p(str12, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                                    } else {
                                        pVar = new p(pVarC.a, pVarC.b, pVarC.c + 1, pVarC.d + 1, pVarC.e + 1, pVarC.f, pVarC.g, pVarC.h, pVarC.i, pVarC.j, pVarC.k);
                                    }
                                    m9Var.L().n(pVar);
                                    strZzh2 = zzftVarA.zzh();
                                    map6 = (Map) aVar8.get(strZzh2);
                                    if (map6 == null) {
                                        j jVarL14 = m9Var.L();
                                        x4Var8 = jVarL14.a;
                                        str13 = this.d;
                                        jVarL14.h();
                                        jVarL14.g();
                                        com.google.android.gms.common.internal.g.e(str13);
                                        com.google.android.gms.common.internal.g.e(strZzh2);
                                        aVar9 = new androidx.collection.a();
                                        aaVar2 = aaVar;
                                        cursorQuery3 = jVarL14.y().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str13, strZzh2}, null, null, null);
                                        if (cursorQuery3.moveToFirst()) {
                                            x4Var9 = x4Var8;
                                            while (true) {
                                                zzek zzekVar10 = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery3.getBlob(1))).zzaD();
                                                numValueOf6 = Integer.valueOf(cursorQuery3.getInt(0));
                                                list6 = (List) aVar9.get(numValueOf6);
                                                if (list6 == null) {
                                                    cursor3 = cursorQuery3;
                                                    arrayList4 = new ArrayList();
                                                    aVar9.put(numValueOf6, arrayList4);
                                                } else {
                                                    cursor3 = cursorQuery3;
                                                    arrayList4 = list6;
                                                }
                                                arrayList4.add(zzekVar10);
                                                if (!cursor3.moveToNext()) {
                                                    break;
                                                    break;
                                                }
                                                cursorQuery3 = cursor3;
                                            }
                                            cursor3.close();
                                            map6 = aVar9;
                                        } else {
                                            cursor3 = cursorQuery3;
                                            map6 = Collections.EMPTY_MAP;
                                            cursor3.close();
                                        }
                                        aVar8.put(strZzh2, map6);
                                    } else {
                                        aaVar2 = aaVar;
                                    }
                                    it8 = map6.keySet().iterator();
                                    while (it8.hasNext()) {
                                        num2 = (Integer) it8.next();
                                        iIntValue = num2.intValue();
                                        if (this.e.contains(num2)) {
                                            x4Var3.d().l().b(num2, "Skipping failed audience ID");
                                        } else {
                                            it9 = ((List) map6.get(num2)).iterator();
                                            zH2 = true;
                                            while (true) {
                                                if (it9.hasNext()) {
                                                    map7 = map6;
                                                    it10 = it8;
                                                    map8 = aVar8;
                                                    pVar2 = pVar;
                                                    break;
                                                }
                                                zzek zzekVar11 = (zzek) it9.next();
                                                map7 = map6;
                                                it10 = it8;
                                                baVar = new ba(this, this.d, iIntValue, zzekVar11);
                                                Long l11 = this.g;
                                                Long l12 = this.h;
                                                iZzb = zzekVar11.zzb();
                                                z9Var = (z9) this.f.get(num2);
                                                if (z9Var == null) {
                                                    z4 = false;
                                                } else {
                                                    z4 = z9Var.d.get(iZzb);
                                                }
                                                map8 = aVar8;
                                                pVar2 = pVar;
                                                zH2 = baVar.h(l11, l12, zzftVarA, pVar.c, pVar2, z4);
                                                if (zH2) {
                                                    this.e.add(num2);
                                                    break;
                                                }
                                                l(num2).b(baVar);
                                                pVar = pVar2;
                                                map6 = map7;
                                                it8 = it10;
                                                aVar8 = map8;
                                            }
                                            if (!zH2) {
                                                this.e.add(num2);
                                            }
                                            pVar = pVar2;
                                            map6 = map7;
                                            it8 = it10;
                                            aVar8 = map8;
                                        }
                                    }
                                    it7 = it7;
                                    aaVar = aaVar2;
                                }
                            }
                        }
                        if (!list2.isEmpty()) {
                            aVar6 = new androidx.collection.a();
                            it4 = list2.iterator();
                            while (it4.hasNext()) {
                                zzgm zzgmVar4 = (zzgm) it4.next();
                                strZzf = zzgmVar4.zzf();
                                map4 = (Map) aVar6.get(strZzf);
                                if (map4 == null) {
                                    j jVarL15 = m9Var.L();
                                    x4Var6 = jVarL15.a;
                                    str10 = this.d;
                                    jVarL15.h();
                                    jVarL15.g();
                                    com.google.android.gms.common.internal.g.e(str10);
                                    com.google.android.gms.common.internal.g.e(strZzf);
                                    aVar7 = new androidx.collection.a();
                                    cursorQuery2 = jVarL15.y().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str10, strZzf}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        it5 = it4;
                                        while (true) {
                                            zzet zzetVar5 = (zzet) ((zzes) o9.A(zzet.zzc(), cursorQuery2.getBlob(1))).zzaD();
                                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) aVar7.get(numValueOf5);
                                            if (list5 == null) {
                                                x4Var7 = x4Var6;
                                                arrayList3 = new ArrayList();
                                                aVar7.put(numValueOf5, arrayList3);
                                            } else {
                                                x4Var7 = x4Var6;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(zzetVar5);
                                            str11 = str10;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            str10 = str11;
                                            x4Var6 = x4Var7;
                                        }
                                        cursorQuery2.close();
                                        map4 = aVar7;
                                    } else {
                                        it5 = it4;
                                        map4 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    aVar6.put(strZzf, map4);
                                } else {
                                    it5 = it4;
                                }
                                while (r4.hasNext()) {
                                    int iIntValue10 = num5.intValue();
                                    if (this.e.contains(num5)) {
                                        x4Var3.d().l().b(num5, str8);
                                        break;
                                        break;
                                    }
                                    it6 = ((List) map4.get(num5)).iterator();
                                    zH = true;
                                    while (true) {
                                        if (it6.hasNext()) {
                                            zzetVar = (zzet) it6.next();
                                            map5 = map4;
                                            if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                                n3 n3VarL6 = x4Var3.d().l();
                                                if (zzetVar.zzj()) {
                                                    numValueOf4 = Integer.valueOf(zzetVar.zza());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                n3VarL6.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                                x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                                            }
                                            if (zzetVar.zzj() || zzetVar.zza() > 256) {
                                                n3 n3VarM6 = x4Var3.d().m();
                                                o3 o3VarN6 = p3.n(this.d);
                                                if (zzetVar.zzj()) {
                                                    numValueOf3 = Integer.valueOf(zzetVar.zza());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                n3VarM6.c(o3VarN6, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                this.e.add(num5);
                                                map4 = map5;
                                                str8 = str8;
                                                aVar6 = aVar6;
                                            } else {
                                                daVar = new da(this, this.d, iIntValue10, zzetVar);
                                                Long l13 = this.g;
                                                Long l14 = this.h;
                                                int iZza = zzetVar.zza();
                                                z9 z9Var5 = (z9) this.f.get(num5);
                                                zH = daVar.h(l13, l14, zzgmVar4, z9Var5 == null ? false : z9Var5.d.get(iZza));
                                                if (zH) {
                                                    l(num5).b(daVar);
                                                    map4 = map5;
                                                    str8 = str8;
                                                    aVar6 = aVar6;
                                                } else {
                                                    this.e.add(num5);
                                                }
                                            }
                                        } else {
                                            map5 = map4;
                                            str8 = str8;
                                            aVar6 = aVar6;
                                        }
                                        if (!zH) {
                                            this.e.add(num5);
                                        }
                                        map4 = map5;
                                        str8 = str8;
                                        aVar6 = aVar6;
                                    }
                                }
                                it4 = it5;
                            }
                        }
                        arrayList2 = new ArrayList();
                        Set<Integer> setKeySet4 = this.f.keySet();
                        setKeySet4.removeAll(this.e);
                        while (r3.hasNext()) {
                            int iIntValue11 = num6.intValue();
                            z9 z9Var6 = (z9) this.f.get(num6);
                            com.google.android.gms.common.internal.g.i(z9Var6);
                            zzfp zzfpVarA4 = z9Var6.a(iIntValue11);
                            arrayList2.add(zzfpVarA4);
                            jVarL2 = m9Var.L();
                            x4Var5 = jVarL2.a;
                            str9 = this.d;
                            zzgi zzgiVarZzd4 = zzfpVarA4.zzd();
                            jVarL2.h();
                            jVarL2.g();
                            com.google.android.gms.common.internal.g.e(str9);
                            com.google.android.gms.common.internal.g.i(zzgiVarZzd4);
                            byte[] bArrZzbx4 = zzgiVarZzd4.zzbx();
                            contentValues = new ContentValues();
                            contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str9);
                            contentValues.put(str5, num6);
                            contentValues.put("current_results", bArrZzbx4);
                            if (jVarL2.y().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                x4Var5.d().k().b(p3.n(str9), "Failed to insert filter results (got -1). appId");
                            }
                        }
                        return arrayList2;
                    }
                    z2 = z;
                    str16 = "data";
                    if (cursorQuery.moveToFirst()) {
                        Map map18 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map = map18;
                        str3 = "Database error querying filters. appId";
                    } else {
                        aVar10 = new androidx.collection.a();
                        while (true) {
                            i2 = cursorQuery.getInt(0);
                            aVar10.put(Integer.valueOf(i2), (zzgi) ((zzgh) o9.A(zzgi.zze(), cursorQuery.getBlob(1))).zzaD());
                            x4Var2 = x4Var;
                            str3 = str15;
                            if (!cursorQuery.moveToNext()) {
                                break;
                                break;
                            }
                            x4Var = x4Var2;
                            str15 = str3;
                            str2 = str2;
                        }
                        cursorQuery.close();
                        map = aVar10;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e27) {
                e = e27;
                x4Var2 = x4Var;
                str3 = "Database error querying filters. appId";
            }
            cursorQuery = jVarL13.y().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str2}, null, null, null);
        } catch (SQLiteException e28) {
            e = e28;
            x4Var2 = x4Var;
            str3 = "Database error querying filters. appId";
            str2 = str2;
            cursorQuery = null;
        } catch (Throwable th11) {
            th = th11;
            cursorQuery = null;
        }
        aVar = map9;
        j jVarL16 = m9Var.L();
        x4Var = jVarL16.a;
        str2 = this.d;
        jVarL16.h();
        jVarL16.g();
        com.google.android.gms.common.internal.g.e(str2);
        if (map.isEmpty()) {
            str5 = "audience_id";
            x4Var3 = x4Var10;
        } else {
            HashSet<Integer> hashSet4 = new HashSet(map.keySet());
            if (z2) {
                String str112 = this.d;
                jVarL = m9Var.L();
                str6 = this.d;
                jVarL.h();
                jVarL.g();
                com.google.android.gms.common.internal.g.e(str6);
                aVar4 = new androidx.collection.a();
                cursorRawQuery = jVarL.y().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) aVar4.get(numValueOf2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            aVar4.put(numValueOf2, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    aVar4 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                com.google.android.gms.common.internal.g.e(str112);
                aVar5 = new androidx.collection.a();
                if (!map.isEmpty()) {
                    it2 = map.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.getClass();
                        zzgiVar3 = (zzgi) map.get(num);
                        list4 = (List) aVar4.get(num);
                        if (list4 != null) {
                        }
                        map3 = aVar4;
                        it3 = it2;
                        x4Var4 = x4Var10;
                        aVar5.put(num, zzgiVar3);
                        aVar4 = map3;
                        it2 = it3;
                        str17 = str17;
                        x4Var10 = x4Var4;
                    }
                }
                str4 = str17;
                x4Var3 = x4Var10;
                map2 = aVar5;
            } else {
                str4 = "audience_id";
                x4Var3 = x4Var10;
                map2 = map;
            }
            while (r16.hasNext()) {
                num3.getClass();
                zzgiVar = (zzgi) map2.get(num3);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                aVar2 = new androidx.collection.a();
                if (zzgiVar != null) {
                    while (r3.hasNext()) {
                        if (zzfrVar.zzh()) {
                            zzgi zzgiVar12 = zzgiVar;
                            Integer numValueOf12 = Integer.valueOf(zzfrVar.zza());
                            if (zzfrVar.zzg()) {
                                lValueOf = Long.valueOf(zzfrVar.zzb());
                            } else {
                                lValueOf = null;
                            }
                            aVar2.put(numValueOf12, lValueOf);
                            zzgiVar = zzgiVar12;
                        }
                    }
                }
                zzgiVar2 = zzgiVar;
                aVar3 = new androidx.collection.a();
                if (zzgiVar2 != null) {
                    it = zzgiVar2.zzj().iterator();
                    while (it.hasNext()) {
                        zzgkVar = (zzgk) it.next();
                        if (!zzgkVar.zzi()) {
                        }
                    }
                }
                Map map19 = map2;
                if (zzgiVar2 != null) {
                    i = 0;
                    while (i < zzgiVar2.zzd() * 64) {
                        if (o9.I(i, zzgiVar2.zzk())) {
                            z3 = zO;
                            x4Var3.d().l().c(num3, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                            bitSet2.set(i);
                            if (o9.I(i, zzgiVar2.zzi())) {
                                bitSet.set(i);
                            }
                            i++;
                            zO = z3;
                        } else {
                            z3 = zO;
                        }
                        aVar2.remove(Integer.valueOf(i));
                        i++;
                        zO = z3;
                    }
                }
                boolean z9 = zO;
                zzgi zzgiVar13 = (zzgi) map.get(num3);
                if (zO2) {
                    while (r2.hasNext()) {
                        int iZzb6 = zzekVar2.zzb();
                        Integer num10 = num3;
                        jLongValue = this.h.longValue() / 1000;
                        if (zzekVar2.zzm()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        numValueOf = Integer.valueOf(iZzb6);
                        if (aVar2.containsKey(numValueOf)) {
                            aVar2.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        if (aVar3.containsKey(numValueOf)) {
                            aVar3.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        num3 = num10;
                    }
                }
                this.f.put(num3, new z9(this, this.d, zzgiVar13, bitSet, bitSet2, aVar2, aVar3));
                zO = z9;
                aVar = aVar;
                map = map;
                str16 = str16;
                map2 = map19;
            }
            str5 = str4;
        }
        str7 = str16;
        String str24 = str3;
        str8 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            aaVar = new aa(this);
            aVar8 = new androidx.collection.a();
            it7 = list.iterator();
            while (it7.hasNext()) {
                zzftVar = (zzft) it7.next();
                zzftVarA = aaVar.a(zzftVar, this.d);
                if (zzftVarA != null) {
                    jVarL3 = m9Var.L();
                    str12 = this.d;
                    strZzh = zzftVarA.zzh();
                    pVarC = jVarL3.C(str12, zzftVar.zzh());
                    if (pVarC == null) {
                        x4 x4Var17 = jVarL3.a;
                        x4Var17.d().m().c(p3.n(str12), x4Var17.q().d(strZzh), "Event aggregate wasn't created during raw event logging. appId, event");
                        pVar = new p(str12, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                    } else {
                        pVar = new p(pVarC.a, pVarC.b, pVarC.c + 1, pVarC.d + 1, pVarC.e + 1, pVarC.f, pVarC.g, pVarC.h, pVarC.i, pVarC.j, pVarC.k);
                    }
                    m9Var.L().n(pVar);
                    strZzh2 = zzftVarA.zzh();
                    map6 = (Map) aVar8.get(strZzh2);
                    if (map6 == null) {
                        j jVarL17 = m9Var.L();
                        x4Var8 = jVarL17.a;
                        str13 = this.d;
                        jVarL17.h();
                        jVarL17.g();
                        com.google.android.gms.common.internal.g.e(str13);
                        com.google.android.gms.common.internal.g.e(strZzh2);
                        aVar9 = new androidx.collection.a();
                        aaVar2 = aaVar;
                        cursorQuery3 = jVarL17.y().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str13, strZzh2}, null, null, null);
                        if (cursorQuery3.moveToFirst()) {
                            x4Var9 = x4Var8;
                            while (true) {
                                zzek zzekVar12 = (zzek) ((com.google.android.gms.internal.measurement.zzej) o9.A(zzek.zzc(), cursorQuery3.getBlob(1))).zzaD();
                                numValueOf6 = Integer.valueOf(cursorQuery3.getInt(0));
                                list6 = (List) aVar9.get(numValueOf6);
                                if (list6 == null) {
                                    cursor3 = cursorQuery3;
                                    arrayList4 = new ArrayList();
                                    aVar9.put(numValueOf6, arrayList4);
                                } else {
                                    cursor3 = cursorQuery3;
                                    arrayList4 = list6;
                                }
                                arrayList4.add(zzekVar12);
                                if (!cursor3.moveToNext()) {
                                    break;
                                    break;
                                }
                                cursorQuery3 = cursor3;
                            }
                            cursor3.close();
                            map6 = aVar9;
                        } else {
                            cursor3 = cursorQuery3;
                            map6 = Collections.EMPTY_MAP;
                            cursor3.close();
                        }
                        aVar8.put(strZzh2, map6);
                    } else {
                        aaVar2 = aaVar;
                    }
                    it8 = map6.keySet().iterator();
                    while (it8.hasNext()) {
                        num2 = (Integer) it8.next();
                        iIntValue = num2.intValue();
                        if (this.e.contains(num2)) {
                            x4Var3.d().l().b(num2, "Skipping failed audience ID");
                        } else {
                            it9 = ((List) map6.get(num2)).iterator();
                            zH2 = true;
                            while (true) {
                                if (it9.hasNext()) {
                                    map7 = map6;
                                    it10 = it8;
                                    map8 = aVar8;
                                    pVar2 = pVar;
                                    break;
                                }
                                zzek zzekVar13 = (zzek) it9.next();
                                map7 = map6;
                                it10 = it8;
                                baVar = new ba(this, this.d, iIntValue, zzekVar13);
                                Long l15 = this.g;
                                Long l16 = this.h;
                                iZzb = zzekVar13.zzb();
                                z9Var = (z9) this.f.get(num2);
                                if (z9Var == null) {
                                    z4 = false;
                                } else {
                                    z4 = z9Var.d.get(iZzb);
                                }
                                map8 = aVar8;
                                pVar2 = pVar;
                                zH2 = baVar.h(l15, l16, zzftVarA, pVar.c, pVar2, z4);
                                if (zH2) {
                                    this.e.add(num2);
                                    break;
                                }
                                l(num2).b(baVar);
                                pVar = pVar2;
                                map6 = map7;
                                it8 = it10;
                                aVar8 = map8;
                            }
                            if (!zH2) {
                                this.e.add(num2);
                            }
                            pVar = pVar2;
                            map6 = map7;
                            it8 = it10;
                            aVar8 = map8;
                        }
                    }
                    it7 = it7;
                    aaVar = aaVar2;
                }
            }
        }
        if (!list2.isEmpty()) {
            aVar6 = new androidx.collection.a();
            it4 = list2.iterator();
            while (it4.hasNext()) {
                zzgm zzgmVar5 = (zzgm) it4.next();
                strZzf = zzgmVar5.zzf();
                map4 = (Map) aVar6.get(strZzf);
                if (map4 == null) {
                    j jVarL18 = m9Var.L();
                    x4Var6 = jVarL18.a;
                    str10 = this.d;
                    jVarL18.h();
                    jVarL18.g();
                    com.google.android.gms.common.internal.g.e(str10);
                    com.google.android.gms.common.internal.g.e(strZzf);
                    aVar7 = new androidx.collection.a();
                    cursorQuery2 = jVarL18.y().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str10, strZzf}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        it5 = it4;
                        while (true) {
                            zzet zzetVar6 = (zzet) ((zzes) o9.A(zzet.zzc(), cursorQuery2.getBlob(1))).zzaD();
                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) aVar7.get(numValueOf5);
                            if (list5 == null) {
                                x4Var7 = x4Var6;
                                arrayList3 = new ArrayList();
                                aVar7.put(numValueOf5, arrayList3);
                            } else {
                                x4Var7 = x4Var6;
                                arrayList3 = list5;
                            }
                            arrayList3.add(zzetVar6);
                            str11 = str10;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            str10 = str11;
                            x4Var6 = x4Var7;
                        }
                        cursorQuery2.close();
                        map4 = aVar7;
                    } else {
                        it5 = it4;
                        map4 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    aVar6.put(strZzf, map4);
                } else {
                    it5 = it4;
                }
                while (r4.hasNext()) {
                    int iIntValue12 = num5.intValue();
                    if (this.e.contains(num5)) {
                        x4Var3.d().l().b(num5, str8);
                        break;
                        break;
                    }
                    it6 = ((List) map4.get(num5)).iterator();
                    zH = true;
                    while (true) {
                        if (it6.hasNext()) {
                            zzetVar = (zzet) it6.next();
                            map5 = map4;
                            if (Log.isLoggable(x4Var3.d().r(), 2)) {
                                n3 n3VarL7 = x4Var3.d().l();
                                if (zzetVar.zzj()) {
                                    numValueOf4 = Integer.valueOf(zzetVar.zza());
                                } else {
                                    numValueOf4 = null;
                                }
                                n3VarL7.d("Evaluating filter. audience, filter, property", num5, numValueOf4, x4Var3.q().f(zzetVar.zze()));
                                x4Var3.d().l().b(m9Var.P().C(zzetVar), "Filter definition");
                            }
                            if (zzetVar.zzj()) {
                            }
                            n3 n3VarM7 = x4Var3.d().m();
                            o3 o3VarN7 = p3.n(this.d);
                            if (zzetVar.zzj()) {
                                numValueOf3 = Integer.valueOf(zzetVar.zza());
                            } else {
                                numValueOf3 = null;
                            }
                            n3VarM7.c(o3VarN7, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                            this.e.add(num5);
                            map4 = map5;
                            str8 = str8;
                            aVar6 = aVar6;
                        } else {
                            map5 = map4;
                            str8 = str8;
                            aVar6 = aVar6;
                        }
                        if (!zH) {
                            this.e.add(num5);
                        }
                        map4 = map5;
                        str8 = str8;
                        aVar6 = aVar6;
                        l(num5).b(daVar);
                        map4 = map5;
                        str8 = str8;
                        aVar6 = aVar6;
                    }
                }
                it4 = it5;
            }
        }
        arrayList2 = new ArrayList();
        Set<Integer> setKeySet5 = this.f.keySet();
        setKeySet5.removeAll(this.e);
        while (r3.hasNext()) {
            int iIntValue13 = num6.intValue();
            z9 z9Var7 = (z9) this.f.get(num6);
            com.google.android.gms.common.internal.g.i(z9Var7);
            zzfp zzfpVarA5 = z9Var7.a(iIntValue13);
            arrayList2.add(zzfpVarA5);
            jVarL2 = m9Var.L();
            x4Var5 = jVarL2.a;
            str9 = this.d;
            zzgi zzgiVarZzd5 = zzfpVarA5.zzd();
            jVarL2.h();
            jVarL2.g();
            com.google.android.gms.common.internal.g.e(str9);
            com.google.android.gms.common.internal.g.i(zzgiVarZzd5);
            byte[] bArrZzbx5 = zzgiVarZzd5.zzbx();
            contentValues = new ContentValues();
            contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str9);
            contentValues.put(str5, num6);
            contentValues.put("current_results", bArrZzbx5);
            if (jVarL2.y().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                x4Var5.d().k().b(p3.n(str9), "Failed to insert filter results (got -1). appId");
            }
        }
        return arrayList2;
    }

    public final z9 l(Integer num) {
        if (this.f.containsKey(num)) {
            return (z9) this.f.get(num);
        }
        z9 z9Var = new z9(this, this.d);
        this.f.put(num, z9Var);
        return z9Var;
    }

    @Override // com.google.android.gms.measurement.internal.c9
    public final void j() {
    }
}
