package lib.android.paypal.com.magnessdk;

import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static b i;
    public f a;
    public i20.f b;
    public dx1.g c;
    public HandlerThread d;
    public i e;
    public e f;
    public final y g;
    public final z h;

    public b() {
        y yVar;
        synchronized (y.class) {
            try {
                if (y.c == null) {
                    y.c = new y();
                }
                yVar = y.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = yVar;
        this.h = z.i();
    }

    public static synchronized b b() {
        try {
            if (i == null) {
                i = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public final a a(@NonNull Context context, @Nullable @Size(max = 32) String str) throws InvalidInputException {
        x xVar;
        i20.f fVar;
        String string;
        TelephonyManager telephonyManager;
        GsmCellLocation gsmCellLocation;
        CdmaCellLocation cdmaCellLocation;
        Boolean.toString(true);
        boolean z = lib.android.paypal.com.magnessdk.log.a.a;
        if (str != null && str.length() > 32) {
            throw new InvalidInputException(c.EnumC0116c.CMID_EXCEPTION_MESSAGE.toString());
        }
        Boolean.toString(true);
        if (str != null && str.length() > 32) {
            throw new InvalidInputException(c.EnumC0116c.CMID_EXCEPTION_MESSAGE.toString());
        }
        if (this.b == null) {
            int version = MagnesSource.DEFAULT.getVersion();
            Environment environment = Environment.LIVE;
            i20.f fVar2 = new i20.f();
            fVar2.a = version;
            fVar2.b = null;
            fVar2.d = context;
            fVar2.e = environment;
            fVar2.c = false;
            this.b = fVar2;
            c(fVar2);
        }
        this.a.getClass();
        if (f.c) {
            i iVar = new i();
            this.e = iVar;
            iVar.l(this.b, this.f, this.a);
            f.c = false;
        }
        v vVar = new v();
        vVar.c = -1;
        vVar.d = -1L;
        vVar.e = -1;
        vVar.f = -1;
        vVar.g = -1;
        vVar.h = -1;
        vVar.J = -1L;
        vVar.K = -1L;
        vVar.Z = -1L;
        vVar.a0 = -1;
        vVar.b0 = -1;
        vVar.c0 = -1;
        vVar.d0 = -1;
        synchronized (x.class) {
            try {
                if (x.l == null) {
                    x.l = new x();
                }
                xVar = x.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        vVar.t0 = xVar;
        vVar.r0 = true;
        i20.f fVar3 = this.b;
        e eVar = this.f;
        f fVar4 = this.a;
        String str2 = this.e.c;
        dx1.g gVar = this.c;
        vVar.s0 = fVar4;
        Context context2 = (Context) fVar3.d;
        vVar.T = fVar3.c;
        vVar.e0 = (TelephonyManager) context2.getSystemService("phone");
        vVar.f0 = (WifiManager) context2.getApplicationContext().getSystemService("wifi");
        vVar.i0 = (LocationManager) context2.getSystemService("location");
        vVar.g0 = (ConnectivityManager) context2.getSystemService("connectivity");
        int i2 = Build.VERSION.SDK_INT;
        vVar.h0 = (BatteryManager) context2.getSystemService("batterymanager");
        vVar.j0 = (PowerManager) context2.getSystemService("power");
        vVar.k0 = context2.getPackageManager();
        boolean zD = vVar.d(context2, "android.permission.ACCESS_FINE_LOCATION");
        vVar.P = zD;
        vVar.O = zD || vVar.d(context2, "android.permission.ACCESS_COARSE_LOCATION");
        vVar.R = vVar.d(context2, "android.permission.READ_EXTERNAL_STORAGE");
        vVar.S = vVar.d(context2, "android.permission.WRITE_EXTERNAL_STORAGE");
        vVar.Q = vVar.d(context2, "android.permission.READ_PHONE_STATE");
        vVar.V = vVar.d(context2, "android.permission.ACCESS_NETWORK_STATE");
        vVar.U = vVar.d(context2, "android.permission.ACCESS_WIFI_STATE");
        vVar.J = System.currentTimeMillis();
        vVar.B = fVar4.a.optString(c.j.CONF_VERSION.toString());
        vVar.k = str;
        vVar.F = str2;
        if (str == null) {
            vVar.k = h.b(false);
        }
        TelephonyManager telephonyManager2 = vVar.e0;
        if (telephonyManager2 != null) {
            int phoneType = telephonyManager2.getPhoneType();
            if (phoneType != 0) {
                try {
                    if (phoneType == 1) {
                        vVar.w = "gsm";
                        try {
                            if (i2 >= 26) {
                                List<CellInfo> allCellInfo = vVar.A() ? telephonyManager2.getAllCellInfo() : null;
                                if (allCellInfo != null && allCellInfo.size() != 0) {
                                    for (CellInfo cellInfo : allCellInfo) {
                                        if (cellInfo instanceof CellInfoGsm) {
                                            vVar.a0 = ((CellInfoGsm) cellInfo).getCellIdentity().getLac();
                                            vVar.Z = ((CellInfoGsm) cellInfo).getCellIdentity().getCid();
                                        }
                                        if (cellInfo instanceof CellInfoLte) {
                                            vVar.a0 = ((CellInfoLte) cellInfo).getCellIdentity().getTac();
                                            vVar.Z = ((CellInfoLte) cellInfo).getCellIdentity().getCi();
                                        }
                                        if (cellInfo instanceof CellInfoWcdma) {
                                            vVar.a0 = ((CellInfoWcdma) cellInfo).getCellIdentity().getLac();
                                            vVar.Z = ((CellInfoWcdma) cellInfo).getCellIdentity().getCid();
                                        }
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            if (p.a(cellInfo)) {
                                                vVar.a0 = a10.d.a(t.a(cellInfo).getCellIdentity());
                                                vVar.Z = t.a(cellInfo).getCellIdentity().getCid();
                                            }
                                            if (l.a(cellInfo)) {
                                                CellIdentityNr cellIdentityNrA = q.a(m.a(cellInfo).getCellIdentity());
                                                vVar.a0 = cellIdentityNrA.getTac();
                                                vVar.Z = cellIdentityNrA.getNci();
                                            }
                                        }
                                        fVar3 = fVar3;
                                    }
                                }
                            } else {
                                fVar = fVar3;
                                if (vVar.A()) {
                                    CellLocation cellLocation = telephonyManager2.getCellLocation();
                                    gsmCellLocation = (GsmCellLocation) ((cellLocation == null || !GsmCellLocation.class.isAssignableFrom(cellLocation.getClass())) ? null : GsmCellLocation.class.cast(cellLocation));
                                } else {
                                    gsmCellLocation = null;
                                }
                                vVar.a0 = gsmCellLocation == null ? -1 : gsmCellLocation.getLac();
                                vVar.Z = gsmCellLocation == null ? -1L : gsmCellLocation.getCid();
                            }
                        } catch (Exception e) {
                            e = e;
                            lib.android.paypal.com.magnessdk.log.a.a(v.class, e);
                        }
                    } else if (phoneType != 2) {
                        vVar.w = "unknown (" + telephonyManager2.getPhoneType() + ")";
                    } else {
                        vVar.w = "cdma";
                        if (i2 >= 26) {
                            List<CellInfo> allCellInfo2 = vVar.A() ? telephonyManager2.getAllCellInfo() : null;
                            if (allCellInfo2 != null && allCellInfo2.size() != 0) {
                                for (CellInfo cellInfo2 : allCellInfo2) {
                                    if (cellInfo2 instanceof CellInfoCdma) {
                                        vVar.b0 = ((CellInfoCdma) cellInfo2).getCellIdentity().getBasestationId();
                                        vVar.d0 = ((CellInfoCdma) cellInfo2).getCellIdentity().getNetworkId();
                                        vVar.c0 = ((CellInfoCdma) cellInfo2).getCellIdentity().getSystemId();
                                    }
                                }
                            }
                        } else {
                            if (vVar.A()) {
                                CellLocation cellLocation2 = telephonyManager2.getCellLocation();
                                cdmaCellLocation = (CdmaCellLocation) ((cellLocation2 == null || !CdmaCellLocation.class.isAssignableFrom(cellLocation2.getClass())) ? null : CdmaCellLocation.class.cast(cellLocation2));
                            } else {
                                cdmaCellLocation = null;
                            }
                            vVar.b0 = cdmaCellLocation == null ? -1 : cdmaCellLocation.getBaseStationId();
                            vVar.d0 = cdmaCellLocation == null ? -1 : cdmaCellLocation.getNetworkId();
                            vVar.c0 = cdmaCellLocation == null ? -1 : cdmaCellLocation.getSystemId();
                        }
                    }
                    fVar = fVar3;
                } catch (Exception e2) {
                    e = e2;
                    fVar = fVar3;
                }
            } else {
                fVar = fVar3;
                vVar.w = SchedulerSupport.NONE;
            }
        } else {
            fVar = fVar3;
        }
        WifiManager wifiManager = vVar.f0;
        if (wifiManager != null) {
            vVar.Y = vVar.U ? wifiManager.getConnectionInfo() : null;
        }
        ConnectivityManager connectivityManager = vVar.g0;
        if (connectivityManager != null) {
            vVar.X = vVar.V ? connectivityManager.getActiveNetworkInfo() : null;
        }
        if (i2 >= 29) {
            vVar.N = vVar.d(context2, "android.permission.READ_PRIVILEGED_PHONE_STATE") || ((telephonyManager = vVar.e0) != null && telephonyManager.hasCarrierPrivileges());
        }
        x xVar2 = vVar.t0;
        xVar2.g = gVar;
        xVar2.e = fVar4;
        i20.f fVar5 = fVar;
        xVar2.h = fVar5;
        xVar2.f = new JSONArray();
        vVar.o(82, fVar5);
        vVar.o(81, fVar5);
        vVar.o(16, fVar5);
        vVar.o(21, fVar5);
        vVar.o(75, fVar5);
        vVar.o(23, fVar5);
        vVar.o(27, fVar5);
        vVar.o(28, fVar5);
        vVar.o(56, fVar5);
        vVar.o(72, fVar5);
        vVar.o(42, fVar5);
        vVar.o(43, fVar5);
        vVar.o(45, fVar5);
        vVar.o(53, fVar5);
        vVar.o(80, fVar5);
        vVar.o(71, fVar5);
        vVar.o(4, fVar5);
        vVar.o(57, fVar5);
        vVar.o(58, fVar5);
        vVar.o(6, fVar5);
        vVar.o(30, fVar5);
        vVar.o(29, fVar5);
        vVar.o(13, fVar5);
        vVar.o(68, fVar5);
        vVar.o(49, fVar5);
        vVar.o(84, fVar5);
        vVar.o(5, fVar5);
        vVar.o(48, fVar5);
        vVar.o(11, fVar5);
        vVar.o(85, fVar5);
        vVar.o(46, fVar5);
        vVar.o(79, fVar5);
        vVar.o(87, fVar5);
        vVar.o(98, fVar5);
        vVar.o(99, fVar5);
        g.a = false;
        if (vVar.r0) {
            if (vVar.f(eVar, fVar5.a, g.b, "s", (Context) fVar5.d)) {
                String str3 = vVar.k;
                JSONObject jSONObject = vVar.q0;
                xVar2.c = str3;
                xVar2.d = jSONObject;
                xVar2.i(96, fVar5);
                xVar2.i(97, fVar5);
                xVar2.i(102, fVar5);
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new w(xVar2, jSONObject), xVar2.e.a.optInt(c.j.SENSOR_COLLECT_TIME.toString(), 5), TimeUnit.SECONDS);
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
            }
        }
        if (vVar.f(eVar, fVar5.a, g.b, "hw", (Context) fVar5.d)) {
            vVar.o(89, fVar5);
            vVar.o(92, fVar5);
            vVar.o(93, fVar5);
            vVar.o(91, fVar5);
        }
        boolean z2 = lib.android.paypal.com.magnessdk.log.a.a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("pairing_id", vVar.k);
            String string2 = c.e.BASE_STATION_ID.toString();
            int i3 = vVar.c;
            jSONObject2.put(string2, i3 == -1 ? null : Integer.valueOf(i3));
            jSONObject2.put(c.e.BSSID.toString(), vVar.i);
            jSONObject2.put(c.e.BSSID_ARRAY.toString(), vVar.I == null ? null : new JSONArray((Collection) vVar.I));
            String string3 = c.e.CELL_ID.toString();
            long j = vVar.d;
            jSONObject2.put(string3, j == -1 ? null : Long.valueOf(j));
            jSONObject2.put(c.e.CONN_TYPE.toString(), vVar.q);
            jSONObject2.put(c.e.CONF_VERSION.toString(), vVar.B);
            jSONObject2.put(c.e.IS_DEV_MODE_ON.toString(), vVar.W);
            jSONObject2.put(c.e.DEVICE_ID.toString(), vVar.r);
            jSONObject2.put(c.e.DC_ID.toString(), vVar.p);
            String string4 = c.e.DEVICE_UPTIME.toString();
            long j2 = vVar.K;
            jSONObject2.put(string4, j2 == -1 ? null : Long.valueOf(j2));
            jSONObject2.put(c.e.IP_ADDRS.toString(), vVar.s);
            jSONObject2.put(c.e.IP_ADDRESSES.toString(), vVar.G == null ? null : new JSONArray((Collection) vVar.G));
            jSONObject2.put(c.e.KNOWN_APPS.toString(), vVar.H == null ? null : new JSONArray((Collection) vVar.H));
            jSONObject2.put(c.e.LOCALE_COUNTRY.toString(), vVar.u);
            jSONObject2.put(c.e.LOCALE_LANG.toString(), vVar.v);
            jSONObject2.put(c.e.LOCATION.toString(), v.n(vVar.l0));
            String string5 = c.e.LOCATION_AREA_CODE.toString();
            int i4 = vVar.h;
            jSONObject2.put(string5, i4 == -1 ? null : Integer.valueOf(i4));
            jSONObject2.put(c.e.PHONE_TYPE.toString(), vVar.w);
            jSONObject2.put(c.e.RISK_COMP_SESSION_ID.toString(), vVar.x);
            jSONObject2.put(c.e.ROAMING.toString(), vVar.L);
            jSONObject2.put(c.e.SIM_OPERATOR_NAME.toString(), vVar.D);
            jSONObject2.put(c.e.SIM_SERIAL_NUMBER.toString(), vVar.y);
            jSONObject2.put(c.e.SSID.toString(), vVar.z);
            String string6 = c.e.CDMA_NETWORK_ID.toString();
            int i5 = vVar.g;
            jSONObject2.put(string6, i5 == -1 ? null : Integer.valueOf(i5));
            String string7 = c.e.CDMA_SYSTEM_ID.toString();
            int i6 = vVar.f;
            jSONObject2.put(string7, i6 == -1 ? null : Integer.valueOf(i6));
            jSONObject2.put(c.e.SUBSCRIBER_ID.toString(), vVar.A);
            String string8 = c.e.TIMESTAMP.toString();
            long j3 = vVar.J;
            jSONObject2.put(string8, j3 == -1 ? null : Long.valueOf(j3));
            jSONObject2.put(c.e.TZ_NAME.toString(), vVar.t);
            jSONObject2.put(c.e.DS.toString(), vVar.M);
            String string9 = c.e.TZ.toString();
            int i7 = vVar.e;
            jSONObject2.put(string9, i7 == -1 ? null : Integer.valueOf(i7));
            jSONObject2.put(c.e.NETWORK_OPERATOR.toString(), vVar.j);
            jSONObject2.put(c.e.SERIAL_NUMBER.toString(), vVar.l);
            jSONObject2.put(c.e.VPN_SETTING.toString(), vVar.n);
            jSONObject2.put(c.e.PROXY_SETTING.toString(), vVar.m);
            jSONObject2.put(c.e.C.toString(), vVar.o);
            jSONObject2.put(c.e.MG_ID.toString(), vVar.C);
            jSONObject2.put(c.e.PL.toString(), vVar.E);
            jSONObject2.put(c.e.BATTERY.toString(), vVar.m0);
            jSONObject2.put(c.e.MEMORY.toString(), vVar.n0);
            jSONObject2.put(c.e.DISK.toString(), vVar.o0);
            jSONObject2.put(c.e.SCREEN.toString(), vVar.p0);
            jSONObject2.put(c.e.SR.toString(), vVar.q0);
            jSONObject2.put(c.e.T.toString(), g.a);
        } catch (Exception e3) {
            lib.android.paypal.com.magnessdk.log.a.a(v.class, e3);
        }
        JSONObject jSONObjectJ = this.e.j();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objOpt = jSONObjectJ.opt(next);
                if (objOpt == null || !(objOpt instanceof JSONObject)) {
                    objOpt = jSONObject2.get(next);
                } else {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        ((JSONObject) objOpt).put(next2, jSONObject3.get(next2));
                    }
                }
                jSONObjectJ.put(next, objOpt);
            } catch (JSONException e4) {
                lib.android.paypal.com.magnessdk.log.a.a(i.class, e4);
            }
        }
        try {
            jSONObjectJ.toString(2);
            boolean z3 = lib.android.paypal.com.magnessdk.log.a.a;
            string = jSONObjectJ.getString("pairing_id");
        } catch (JSONException e5) {
            lib.android.paypal.com.magnessdk.log.a.a(b.class, e5);
            string = null;
        }
        a aVar = new a();
        aVar.a = string;
        cx1.b bVar = new cx1.b(c.h.d.DEVICE_INFO_URL, jSONObjectJ, false, this.b, this.c);
        bVar.e.getClass();
        bVar.a();
        i20.f fVar6 = this.b;
        fVar6.getClass();
        if (((Environment) fVar6.e) == Environment.LIVE) {
            cx1.a aVar2 = new cx1.a(c.h.d.PRODUCTION_BEACON_URL, fVar6, this.c, jSONObjectJ);
            aVar2.e.getClass();
            aVar2.a();
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @NonNull
    public final void c(@NonNull i20.f fVar) {
        JSONObject jSONObject;
        dx1.g gVar;
        this.b = fVar;
        if (this.d == null) {
            HandlerThread handlerThread = new HandlerThread("MagnesHandlerThread");
            this.d = handlerThread;
            handlerThread.start();
            Looper looper = this.d.getLooper();
            dx1.g gVar2 = dx1.g.b;
            synchronized (dx1.g.class) {
                try {
                    if (dx1.g.b == null) {
                        dx1.g gVar3 = new dx1.g(looper);
                        gVar3.a = new WeakReference<>(this);
                        dx1.g.b = gVar3;
                    }
                    gVar = dx1.g.b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.c = gVar;
        }
        dx1.g gVar4 = this.c;
        f fVar2 = new f();
        Context context = (Context) fVar.d;
        try {
            try {
                try {
                    jSONObject = c.a(context, "REMOTE_CONFIG");
                    if (jSONObject != null) {
                        if (f.f(jSONObject.optString(c.e.CONF_VERSION.toString(), ""))) {
                            if (c.c(jSONObject, Long.parseLong(fVar2.d(context, "REMOTE_CONFIG")), c.EnumC0117c.REMOTE)) {
                                cx1.a aVar = new cx1.a(c.h.d.REMOTE_CONFIG_URL, fVar, gVar4, null);
                                aVar.e.getClass();
                                aVar.a();
                            }
                            boolean z = lib.android.paypal.com.magnessdk.log.a.a;
                        } else {
                            boolean z2 = lib.android.paypal.com.magnessdk.log.a.a;
                            File file = new File(context.getFilesDir(), "REMOTE_CONFIG_DATA");
                            File file2 = new File(context.getFilesDir(), "REMOTE_CONFIG_TIME");
                            if (bx1.a.b(file)) {
                                bx1.a.b(file2);
                            }
                        }
                        f.g(jSONObject);
                        fVar2.a = jSONObject;
                        jSONObject.toString(2);
                        this.a = fVar2;
                        this.f = new e(fVar, this.c);
                        this.g.getClass();
                        this.h.getClass();
                        if (this.e == null) {
                            i iVar = new i();
                            this.e = iVar;
                            iVar.l(fVar, this.f, this.a);
                        }
                    }
                    cx1.a aVar2 = new cx1.a(c.h.d.REMOTE_CONFIG_URL, fVar, gVar4, null);
                    aVar2.e.getClass();
                    aVar2.a();
                } catch (Exception e) {
                    lib.android.paypal.com.magnessdk.log.a.a(f.class, e);
                }
                jSONObject.put(c.j.CONF_VERSION.toString(), "5.0");
                jSONObject.put(c.j.CONF_REFRESH_TIME_KEY.toString(), 86400);
                jSONObject.put(c.j.CONF_ENDPOINT_URL.toString(), c.h.d.DEVICE_INFO_URL.toString());
            } catch (JSONException e2) {
                lib.android.paypal.com.magnessdk.log.a.a(f.class, e2);
            }
            jSONObject.toString(2);
        } catch (JSONException e3) {
            lib.android.paypal.com.magnessdk.log.a.a(f.class, e3);
        }
        boolean z3 = lib.android.paypal.com.magnessdk.log.a.a;
        jSONObject = new JSONObject();
        f.g(jSONObject);
        fVar2.a = jSONObject;
        this.a = fVar2;
        this.f = new e(fVar, this.c);
        this.g.getClass();
        this.h.getClass();
        if (this.e == null) {
            i iVar2 = new i();
            this.e = iVar2;
            iVar2.l(fVar, this.f, this.a);
        }
    }
}
