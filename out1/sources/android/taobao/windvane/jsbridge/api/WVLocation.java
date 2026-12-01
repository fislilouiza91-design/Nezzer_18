package android.taobao.windvane.jsbridge.api;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import c1.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVLocation extends WVApiPlugin implements LocationListener, Handler.Callback {
    private static final int GPS_TIMEOUT = 15000;
    private static final String TAG = "WVLocation";
    private Handler mHandler;
    private int MIN_TIME = 20000;
    private int MIN_DISTANCE = 30;
    private ArrayList<WVCallBackContext> mCallbacks = new ArrayList<>();
    private boolean getLocationSuccess = false;
    private boolean enableAddress = false;
    private LocationManager locationManager = null;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f517a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f517a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f517a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "no permission"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f519b;

        public b(WVCallBackContext wVCallBackContext, String str) {
            this.f518a = wVCallBackContext;
            this.f519b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVLocation.this.requestLocation(this.f518a, this.f519b);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVLocation.this.mHandler.sendEmptyMessageDelayed(1, 15000L);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Location f522a;

        public d(Location location) {
            this.f522a = location;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVResult wVResult = new WVResult();
            JSONObject jSONObject = new JSONObject();
            Location location = this.f522a;
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            try {
                jSONObject.put("longitude", longitude);
                jSONObject.put("latitude", latitude);
                jSONObject.put("altitude", location.getAltitude());
                jSONObject.put("accuracy", location.getAccuracy());
                jSONObject.put("heading", location.getBearing());
                jSONObject.put("speed", location.getSpeed());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            wVResult.addData("coords", jSONObject);
            if (n.e()) {
                n.a();
            }
            WVLocation wVLocation = WVLocation.this;
            if (wVLocation.enableAddress) {
                Address address = wVLocation.getAddress(latitude, longitude);
                JSONObject jSONObject2 = new JSONObject();
                if (address != null) {
                    try {
                        jSONObject2.put("country", address.getCountryName());
                        jSONObject2.put("province", address.getAdminArea());
                        jSONObject2.put("city", address.getLocality());
                        jSONObject2.put("cityCode", address.getPostalCode());
                        jSONObject2.put("area", address.getSubLocality());
                        jSONObject2.put("road", address.getThoroughfare());
                        StringBuilder sb2 = new StringBuilder();
                        for (int i10 = 1; i10 <= 2; i10++) {
                            if (!TextUtils.isEmpty(address.getAddressLine(i10))) {
                                sb2.append(address.getAddressLine(i10));
                            }
                        }
                        jSONObject2.put("addressLine", sb2.toString());
                        if (n.e()) {
                            address.getAddressLine(0);
                            n.a();
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                } else if (n.e()) {
                    n.h();
                }
                wVResult.addData("address", jSONObject2);
            }
            try {
                Iterator it = wVLocation.mCallbacks.iterator();
                while (it.hasNext()) {
                    ((WVCallBackContext) it.next()).success(wVResult);
                }
                wVLocation.mCallbacks.clear();
                if (n.e()) {
                    wVResult.toJsonString();
                    n.a();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public WVLocation() {
        this.mHandler = null;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Address getAddress(double d10, double d11) {
        try {
            List<Address> fromLocation = new Geocoder(this.mContext).getFromLocation(d10, d11, 1);
            if (fromLocation == null || fromLocation.size() <= 0) {
                return null;
            }
            return fromLocation.get(0);
        } catch (Exception e10) {
            e10.getMessage();
            n.g();
            return null;
        }
    }

    private void registerLocation(boolean z10) {
        if (this.locationManager == null) {
            this.locationManager = (LocationManager) this.mContext.getSystemService("location");
        }
        try {
            this.getLocationSuccess = false;
            this.locationManager.requestLocationUpdates("network", this.MIN_TIME, this.MIN_DISTANCE, this);
            this.locationManager.requestLocationUpdates("gps", this.MIN_TIME, this.MIN_DISTANCE, this);
            if (n.e()) {
                n.a();
            }
        } catch (Exception e10) {
            e10.getMessage();
            n.g();
        }
    }

    private void wrapResult(Location location) {
        ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
        if (arrayList == null || arrayList.isEmpty()) {
            n.a();
            return;
        }
        if (location != null) {
            AsyncTask.execute(new d(location));
            return;
        }
        n.h();
        Iterator<WVCallBackContext> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().error(new WVResult());
        }
        this.mCallbacks.clear();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"getLocation".equals(str)) {
            return false;
        }
        getLocation(wVCallBackContext, str2);
        return true;
    }

    public synchronized void getLocation(WVCallBackContext wVCallBackContext, String str) {
        try {
            x0.b.a aVarA = x0.b.a(this.mContext, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
            aVarA.f16844c = new b(wVCallBackContext, str);
            aVarA.f16845d = new a(wVCallBackContext);
            aVarA.a();
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this);
                ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!this.getLocationSuccess) {
                        Iterator<WVCallBackContext> it = this.mCallbacks.iterator();
                        while (it.hasNext()) {
                            it.next().error(new WVResult());
                        }
                        this.mCallbacks.clear();
                        return true;
                    }
                }
                n.a();
                return false;
            } catch (Exception e10) {
                e10.getMessage();
                n.g();
                Iterator<WVCallBackContext> it2 = this.mCallbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().error(new WVResult());
                }
                this.mCallbacks.clear();
            }
        }
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            if (!this.getLocationSuccess) {
                try {
                    locationManager.removeUpdates(this);
                } catch (Exception unused) {
                }
            }
            this.locationManager = null;
        }
        ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (n.e()) {
            n.a();
        }
        if (this.locationManager == null) {
            return;
        }
        wrapResult(location);
        this.locationManager.removeUpdates(this);
        this.getLocationSuccess = true;
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        if (n.e()) {
            n.a();
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        if (n.e()) {
            n.a();
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i10, Bundle bundle) {
        if (n.e()) {
            n.a();
        }
    }

    public void requestLocation(WVCallBackContext wVCallBackContext, String str) {
        boolean zOptBoolean;
        if (TextUtils.isEmpty(str)) {
            zOptBoolean = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                zOptBoolean = jSONObject.optBoolean("enableHighAcuracy");
                this.enableAddress = jSONObject.optBoolean("address");
            } catch (JSONException unused) {
                n.g();
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        if (this.mCallbacks == null) {
            this.mCallbacks = new ArrayList<>();
        }
        this.mCallbacks.add(wVCallBackContext);
        registerLocation(zOptBoolean);
        a1.b.b().a(new c());
    }
}
