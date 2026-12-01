package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.WorkerThread;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzkn;
import com.google.android.gms.internal.measurement.zzkx;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzmh;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqu;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.analysis.v3.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o9 extends c9 {
    public static zzmh A(zzkx zzkxVar, byte[] bArr) throws zzll {
        zzkn zzknVarZza = zzkn.zza();
        return zzknVarZza != null ? zzkxVar.zzaz(bArr, zzknVarZza) : zzkxVar.zzay(bArr);
    }

    public static ArrayList E(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static HashMap F(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(F((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(F((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(F((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static boolean I(int i, List list) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static boolean K(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static final void k(zzfs zzfsVar, String str, Long l) {
        List listZzp = zzfsVar.zzp();
        int i = 0;
        while (true) {
            if (i >= listZzp.size()) {
                i = -1;
                break;
            } else if (str.equals(((zzfx) listZzp.get(i)).zzg())) {
                break;
            } else {
                i++;
            }
        }
        com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
        zzfwVarZze.zzj(str);
        if (androidx.fragment.app.g0.b(l)) {
            zzfwVarZze.zzi(l.longValue());
        }
        if (i >= 0) {
            zzfsVar.zzj(i, zzfwVarZze);
        } else {
            zzfsVar.zze(zzfwVarZze);
        }
    }

    public static final zzfx l(zzft zzftVar, String str) {
        for (zzfx zzfxVar : zzftVar.zzi()) {
            if (zzfxVar.zzg().equals(str)) {
                return zzfxVar;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v9, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable m(zzft zzftVar, String str) {
        zzfx zzfxVarL = l(zzftVar, str);
        if (zzfxVarL == null) {
            return null;
        }
        if (zzfxVarL.zzy()) {
            return zzfxVarL.zzh();
        }
        if (zzfxVarL.zzw()) {
            return Long.valueOf(zzfxVarL.zzd());
        }
        if (zzfxVarL.zzu()) {
            return Double.valueOf(zzfxVarL.zza());
        }
        if (zzfxVarL.zzc() <= 0) {
            return null;
        }
        List<zzfx> listZzi = zzfxVarL.zzi();
        ArrayList arrayList = new ArrayList();
        for (zzfx zzfxVar : listZzi) {
            if (zzfxVar != null) {
                Bundle bundle = new Bundle();
                for (zzfx zzfxVar2 : zzfxVar.zzi()) {
                    if (zzfxVar2.zzy()) {
                        bundle.putString(zzfxVar2.zzg(), zzfxVar2.zzh());
                    } else if (zzfxVar2.zzw()) {
                        bundle.putLong(zzfxVar2.zzg(), zzfxVar2.zzd());
                    } else if (zzfxVar2.zzu()) {
                        bundle.putDouble(zzfxVar2.zzg(), zzfxVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static final void p(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final String q(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static final void r(StringBuilder sb, String str, zzgi zzgiVar) {
        if (zzgiVar == null) {
            return;
        }
        p(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (zzgiVar.zzb() != 0) {
            p(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : zzgiVar.zzi()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (zzgiVar.zzd() != 0) {
            p(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : zzgiVar.zzk()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (zzgiVar.zza() != 0) {
            p(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (zzfr zzfrVar : zzgiVar.zzh()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb.append(zzfrVar.zzh() ? Integer.valueOf(zzfrVar.zza()) : null);
                sb.append(Constants.Symbol.COLON);
                sb.append(zzfrVar.zzg() ? Long.valueOf(zzfrVar.zzb()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (zzgiVar.zzc() != 0) {
            p(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (zzgk zzgkVar : zzgiVar.zzj()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb.append(zzgkVar.zzi() ? Integer.valueOf(zzgkVar.zzb()) : null);
                sb.append(": [");
                Iterator it = zzgkVar.zzf().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(AVFSCacheConstants.COMMA_SEP);
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        p(3, sb);
        sb.append("}\n");
    }

    public static final void s(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        p(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void t(StringBuilder sb, int i, String str, zzer zzerVar) {
        String str2;
        if (zzerVar == null) {
            return;
        }
        p(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (zzerVar.zzg()) {
            int iZzm = zzerVar.zzm();
            if (iZzm == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iZzm == 2) {
                str2 = "LESS_THAN";
            } else if (iZzm != 3) {
                str2 = iZzm != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            s(sb, i, "comparison_type", str2);
        }
        if (zzerVar.zzi()) {
            s(sb, i, "match_as_float", Boolean.valueOf(zzerVar.zzf()));
        }
        if (zzerVar.zzh()) {
            s(sb, i, "comparison_value", zzerVar.zzc());
        }
        if (zzerVar.zzk()) {
            s(sb, i, "min_comparison_value", zzerVar.zze());
        }
        if (zzerVar.zzj()) {
            s(sb, i, "max_comparison_value", zzerVar.zzd());
        }
        p(i, sb);
        sb.append("}\n");
    }

    public static int u(zzgc zzgcVar, String str) {
        for (int i = 0; i < zzgcVar.zzb(); i++) {
            if (str.equals(zzgcVar.zzap(i).zzf())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle w(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(w((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static zzau y(zzaa zzaaVar) {
        Object obj;
        Bundle bundleW = w(zzaaVar.zze(), true);
        String string = (!bundleW.containsKey("_o") || (obj = bundleW.get("_o")) == null) ? "app" : obj.toString();
        String strA = t0.a(zzaaVar.zzd(), v5.a, v5.c);
        if (strA == null) {
            strA = zzaaVar.zzd();
        }
        return new zzau(strA, new zzas(bundleW), string, zzaaVar.zza());
    }

    public final String B(zzgb zzgbVar) {
        if (zzgbVar == null) {
            return "";
        }
        StringBuilder sbA = m0.b.a("\nbatch {\n");
        for (zzgd zzgdVar : zzgbVar.zzd()) {
            if (zzgdVar != null) {
                p(1, sbA);
                sbA.append("bundle {\n");
                if (zzgdVar.zzbl()) {
                    s(sbA, 1, "protocol_version", Integer.valueOf(zzgdVar.zzd()));
                }
                zzqu.zzc();
                x4 x4Var = this.a;
                if (x4Var.g.o(zzgdVar.zzy(), g3.l0) && zzgdVar.zzbo()) {
                    s(sbA, 1, "session_stitching_token", zzgdVar.zzL());
                }
                s(sbA, 1, "platform", zzgdVar.zzJ());
                if (zzgdVar.zzbh()) {
                    s(sbA, 1, "gmp_version", Long.valueOf(zzgdVar.zzm()));
                }
                if (zzgdVar.zzbt()) {
                    s(sbA, 1, "uploading_gmp_version", Long.valueOf(zzgdVar.zzs()));
                }
                if (zzgdVar.zzbf()) {
                    s(sbA, 1, "dynamite_version", Long.valueOf(zzgdVar.zzj()));
                }
                if (zzgdVar.zzbc()) {
                    s(sbA, 1, "config_version", Long.valueOf(zzgdVar.zzh()));
                }
                s(sbA, 1, "gmp_app_id", zzgdVar.zzG());
                s(sbA, 1, "admob_app_id", zzgdVar.zzx());
                s(sbA, 1, HiAnalyticsConstant.BI_KEY_APP_ID, zzgdVar.zzy());
                s(sbA, 1, "app_version", zzgdVar.zzB());
                if (zzgdVar.zzba()) {
                    s(sbA, 1, "app_version_major", Integer.valueOf(zzgdVar.zza()));
                }
                s(sbA, 1, "firebase_instance_id", zzgdVar.zzF());
                if (zzgdVar.zzbe()) {
                    s(sbA, 1, "dev_cert_hash", Long.valueOf(zzgdVar.zzi()));
                }
                s(sbA, 1, "app_store", zzgdVar.zzA());
                if (zzgdVar.zzbs()) {
                    s(sbA, 1, "upload_timestamp_millis", Long.valueOf(zzgdVar.zzr()));
                }
                if (zzgdVar.zzbp()) {
                    s(sbA, 1, "start_timestamp_millis", Long.valueOf(zzgdVar.zzp()));
                }
                if (zzgdVar.zzbg()) {
                    s(sbA, 1, "end_timestamp_millis", Long.valueOf(zzgdVar.zzk()));
                }
                if (zzgdVar.zzbk()) {
                    s(sbA, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzgdVar.zzo()));
                }
                if (zzgdVar.zzbj()) {
                    s(sbA, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzgdVar.zzn()));
                }
                s(sbA, 1, "app_instance_id", zzgdVar.zzz());
                s(sbA, 1, "resettable_device_id", zzgdVar.zzK());
                s(sbA, 1, "ds_id", zzgdVar.zzE());
                if (zzgdVar.zzbi()) {
                    s(sbA, 1, "limited_ad_tracking", Boolean.valueOf(zzgdVar.zzaY()));
                }
                s(sbA, 1, "os_version", zzgdVar.zzI());
                s(sbA, 1, "device_model", zzgdVar.zzD());
                s(sbA, 1, "user_default_language", zzgdVar.zzM());
                if (zzgdVar.zzbr()) {
                    s(sbA, 1, "time_zone_offset_minutes", Integer.valueOf(zzgdVar.zzf()));
                }
                if (zzgdVar.zzbb()) {
                    s(sbA, 1, "bundle_sequential_index", Integer.valueOf(zzgdVar.zzb()));
                }
                if (zzgdVar.zzbn()) {
                    s(sbA, 1, "service_upload", Boolean.valueOf(zzgdVar.zzaZ()));
                }
                s(sbA, 1, "health_monitor", zzgdVar.zzH());
                if (zzgdVar.zzbm()) {
                    s(sbA, 1, "retry_counter", Integer.valueOf(zzgdVar.zze()));
                }
                if (zzgdVar.zzbd()) {
                    s(sbA, 1, "consent_signals", zzgdVar.zzC());
                }
                zzpz.zzc();
                if (x4Var.g.o(null, g3.x0) && zzgdVar.zzbq()) {
                    s(sbA, 1, "target_os_version", Long.valueOf(zzgdVar.zzq()));
                }
                List<zzgm> listZzP = zzgdVar.zzP();
                k3 k3Var = x4Var.m;
                if (listZzP != null) {
                    for (zzgm zzgmVar : listZzP) {
                        if (zzgmVar != null) {
                            p(2, sbA);
                            sbA.append("user_property {\n");
                            s(sbA, 2, "set_timestamp_millis", zzgmVar.zzs() ? Long.valueOf(zzgmVar.zzc()) : null);
                            s(sbA, 2, AuthenticationTokenClaims.JSON_KEY_NAME, k3Var.f(zzgmVar.zzf()));
                            s(sbA, 2, "string_value", zzgmVar.zzg());
                            s(sbA, 2, "int_value", zzgmVar.zzr() ? Long.valueOf(zzgmVar.zzb()) : null);
                            s(sbA, 2, "double_value", zzgmVar.zzq() ? Double.valueOf(zzgmVar.zza()) : null);
                            p(2, sbA);
                            sbA.append("}\n");
                        }
                    }
                }
                List<zzfp> listZzN = zzgdVar.zzN();
                if (listZzN != null) {
                    for (zzfp zzfpVar : listZzN) {
                        if (zzfpVar != null) {
                            p(2, sbA);
                            sbA.append("audience_membership {\n");
                            if (zzfpVar.zzk()) {
                                s(sbA, 2, "audience_id", Integer.valueOf(zzfpVar.zza()));
                            }
                            if (zzfpVar.zzm()) {
                                s(sbA, 2, "new_audience", Boolean.valueOf(zzfpVar.zzj()));
                            }
                            r(sbA, "current_data", zzfpVar.zzd());
                            if (zzfpVar.zzn()) {
                                r(sbA, "previous_data", zzfpVar.zze());
                            }
                            p(2, sbA);
                            sbA.append("}\n");
                        }
                    }
                }
                List<zzft> listZzO = zzgdVar.zzO();
                if (listZzO != null) {
                    for (zzft zzftVar : listZzO) {
                        if (zzftVar != null) {
                            p(2, sbA);
                            sbA.append("event {\n");
                            s(sbA, 2, AuthenticationTokenClaims.JSON_KEY_NAME, k3Var.d(zzftVar.zzh()));
                            if (zzftVar.zzu()) {
                                s(sbA, 2, "timestamp_millis", Long.valueOf(zzftVar.zzd()));
                            }
                            if (zzftVar.zzt()) {
                                s(sbA, 2, "previous_timestamp_millis", Long.valueOf(zzftVar.zzc()));
                            }
                            if (zzftVar.zzs()) {
                                s(sbA, 2, "count", Integer.valueOf(zzftVar.zza()));
                            }
                            if (zzftVar.zzb() != 0) {
                                n(sbA, 2, zzftVar.zzi());
                            }
                            p(2, sbA);
                            sbA.append("}\n");
                        }
                    }
                }
                p(1, sbA);
                sbA.append("}\n");
            }
        }
        sbA.append("}\n");
        return sbA.toString();
    }

    public final String C(zzet zzetVar) {
        StringBuilder sbA = m0.b.a("\nproperty_filter {\n");
        if (zzetVar.zzj()) {
            s(sbA, 0, "filter_id", Integer.valueOf(zzetVar.zza()));
        }
        s(sbA, 0, "property_name", this.a.m.f(zzetVar.zze()));
        String strQ = q(zzetVar.zzg(), zzetVar.zzh(), zzetVar.zzi());
        if (!strQ.isEmpty()) {
            s(sbA, 0, "filter_type", strQ);
        }
        o(sbA, 1, zzetVar.zzb());
        sbA.append("}\n");
        return sbA.toString();
    }

    public final List D(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            x4 x4Var = this.a;
            if (iIntValue < 0) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.i.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue2 = num.intValue() / 64;
                if (iIntValue2 >= arrayList.size()) {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.i.c(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue2, Long.valueOf(((Long) arrayList.get(iIntValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public final void G(com.google.android.gms.internal.measurement.zzfw zzfwVar, Object obj) {
        zzfwVar.zzg();
        zzfwVar.zze();
        zzfwVar.zzd();
        zzfwVar.zzf();
        if (obj instanceof String) {
            zzfwVar.zzk((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzfwVar.zzi(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzfwVar.zzh(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.f.b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.zzfw zzfwVarZze2 = zzfx.zze();
                    zzfwVarZze2.zzj(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        zzfwVarZze2.zzi(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        zzfwVarZze2.zzk((String) obj2);
                    } else if (obj2 instanceof Double) {
                        zzfwVarZze2.zzh(((Double) obj2).doubleValue());
                    }
                    zzfwVarZze.zzc(zzfwVarZze2);
                }
                if (zzfwVarZze.zza() > 0) {
                    arrayList.add((zzfx) zzfwVarZze.zzaD());
                }
            }
        }
        zzfwVar.zzb(arrayList);
    }

    public final void H(zzgl zzglVar, Object obj) {
        com.google.android.gms.common.internal.g.i(obj);
        zzglVar.zzc();
        zzglVar.zzb();
        zzglVar.zza();
        if (obj instanceof String) {
            zzglVar.zzh((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzglVar.zze(((Long) obj).longValue());
        } else {
            if (obj instanceof Double) {
                zzglVar.zzd(((Double) obj).doubleValue());
                return;
            }
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.f.b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final boolean J(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        this.a.n.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public final byte[] L(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.f.b(e, "Failed to gzip content");
            throw e;
        }
    }

    public final void n(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfx zzfxVar = (zzfx) it.next();
            if (zzfxVar != null) {
                p(i2, sb);
                sb.append("param {\n");
                s(sb, i2, AuthenticationTokenClaims.JSON_KEY_NAME, zzfxVar.zzx() ? this.a.m.e(zzfxVar.zzg()) : null);
                s(sb, i2, "string_value", zzfxVar.zzy() ? zzfxVar.zzh() : null);
                s(sb, i2, "int_value", zzfxVar.zzw() ? Long.valueOf(zzfxVar.zzd()) : null);
                s(sb, i2, "double_value", zzfxVar.zzu() ? Double.valueOf(zzfxVar.zza()) : null);
                if (zzfxVar.zzc() > 0) {
                    n(sb, i2, zzfxVar.zzi());
                }
                p(i2, sb);
                sb.append("}\n");
            }
        }
    }

    public final void o(StringBuilder sb, int i, zzem zzemVar) {
        String str;
        if (zzemVar == null) {
            return;
        }
        p(i, sb);
        sb.append("filter {\n");
        if (zzemVar.zzh()) {
            s(sb, i, "complement", Boolean.valueOf(zzemVar.zzg()));
        }
        if (zzemVar.zzj()) {
            s(sb, i, "param_name", this.a.m.e(zzemVar.zze()));
        }
        if (zzemVar.zzk()) {
            int i2 = i + 1;
            zzey zzeyVarZzd = zzemVar.zzd();
            if (zzeyVarZzd != null) {
                p(i2, sb);
                sb.append("string_filter {\n");
                if (zzeyVarZzd.zzi()) {
                    switch (zzeyVarZzd.zzj()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    s(sb, i2, "match_type", str);
                }
                if (zzeyVarZzd.zzh()) {
                    s(sb, i2, "expression", zzeyVarZzd.zzd());
                }
                if (zzeyVarZzd.zzg()) {
                    s(sb, i2, "case_sensitive", Boolean.valueOf(zzeyVarZzd.zzf()));
                }
                if (zzeyVarZzd.zza() > 0) {
                    p(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : zzeyVarZzd.zze()) {
                        p(i + 3, sb);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                p(i2, sb);
                sb.append("}\n");
            }
        }
        if (zzemVar.zzi()) {
            t(sb, i + 1, "number_filter", zzemVar.zzc());
        }
        p(i, sb);
        sb.append("}\n");
    }

    @WorkerThread
    public final long v(byte[] bArr) {
        com.google.android.gms.common.internal.g.i(bArr);
        x4 x4Var = this.a;
        s9 s9Var = x4Var.l;
        x4.i(s9Var);
        s9Var.g();
        MessageDigest messageDigestN = s9.n();
        if (messageDigestN != null) {
            return s9.i0(messageDigestN.digest(bArr));
        }
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        p3Var.f.a("Failed to get MD5");
        return 0L;
    }

    public final Parcelable x(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.f.a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzft z(o oVar) {
        zzfs zzfsVarZze = zzft.zze();
        zzfsVarZze.zzl(oVar.e);
        zzas zzasVar = oVar.f;
        for (String str : zzasVar.zza.keySet()) {
            com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
            zzfwVarZze.zzj(str);
            Object objZzf = zzasVar.zzf(str);
            com.google.android.gms.common.internal.g.i(objZzf);
            G(zzfwVarZze, objZzf);
            zzfsVarZze.zze(zzfwVarZze);
        }
        return (zzft) zzfsVarZze.zzaD();
    }

    @Override // com.google.android.gms.measurement.internal.c9
    public final void j() {
    }
}
