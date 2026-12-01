package u0;

import android.support.v4.media.session.PlaybackStateCompat;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateTypeEnum;
import android.text.TextUtils;
import c1.n;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.ArrayList;
import r0.e;
import y.f;
import y.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZipAppTypeEnum f70181a;
    public String errorCode;
    public boolean isInUse;
    public int tempPriority;
    public String name = "";
    public String installedVersion = Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE;
    public long installedSeq = 0;
    public int status = -1;
    public boolean isOptional = false;
    public String mappingUrl = "";
    public ArrayList<String> folders = new ArrayList<>();
    public boolean isPreViewApp = false;
    public boolean isDamage = false;
    public boolean isInstantApp = false;
    public ArrayList<String> localFolders = new ArrayList<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f70185v = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f70186z = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f70184t = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f70183s = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f70182f = 5;

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0977a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70187a;

        static {
            int[] iArr = new int[EnvEnum.values().length];
            f70187a = iArr;
            try {
                iArr[EnvEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70187a[EnvEnum.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70187a[EnvEnum.DAILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean equals(a aVar) {
        String str;
        String str2 = this.f70185v;
        if (str2 == null || aVar == null || (str = aVar.f70185v) == null || str2.equals(str)) {
            return aVar == null || this.f70183s == aVar.f70183s;
        }
        return false;
    }

    public String genMidPath(boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append(MMYYInputEditText.Separator);
        sb2.append((z12 || Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE.equals(this.installedVersion)) ? this.f70185v : this.installedVersion);
        return sb2.toString();
    }

    public ZipAppTypeEnum getAppType() {
        for (ZipAppTypeEnum zipAppTypeEnum : ZipAppTypeEnum.values()) {
            if (zipAppTypeEnum.getValue() == (this.f70182f & 240)) {
                this.f70181a = zipAppTypeEnum;
                if (zipAppTypeEnum == ZipAppTypeEnum.ZIP_APP_TYPE_MINI_APP) {
                    this.isInstantApp = true;
                    this.f70181a = ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP;
                }
                return this.f70181a;
            }
        }
        return ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN;
    }

    public ZipUpdateInfoEnum getInfo() {
        for (ZipUpdateInfoEnum zipUpdateInfoEnum : ZipUpdateInfoEnum.values()) {
            if (zipUpdateInfoEnum.getValue() == (this.f70182f & 12288)) {
                return zipUpdateInfoEnum;
            }
        }
        return ZipUpdateInfoEnum.ZIP_APP_TYPE_NORMAL;
    }

    public boolean getIs2GUpdate() {
        return (this.f70182f & PlaybackStateCompat.ACTION_PREPARE) != 0;
    }

    public boolean getIs3GUpdate() {
        return (this.f70182f & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0;
    }

    public String getNameAndSeq() {
        return this.name + "-" + this.installedSeq;
    }

    public String getNameandVersion() {
        return this.name + BaseParamBuilder.DIVIDER + this.f70185v;
    }

    public int getPriority() {
        return (int) (this.f70182f & 15);
    }

    public ZipUpdateTypeEnum getUpdateType() {
        for (ZipUpdateTypeEnum zipUpdateTypeEnum : ZipUpdateTypeEnum.values()) {
            if (zipUpdateTypeEnum.getValue() == (this.f70182f & 3840)) {
                return zipUpdateTypeEnum;
            }
        }
        return ZipUpdateTypeEnum.ZIP_UPDATE_TYPE_PASSIVE;
    }

    public String getZipUrl() {
        if (this.f70186z.contains("wapp")) {
            this.f70186z = "";
        }
        e.a packageZipPrefixAdapter = e.getPackageZipPrefixAdapter();
        if (packageZipPrefixAdapter != null) {
            String packageZipPrefix = packageZipPrefixAdapter.getPackageZipPrefix(y.a.f73551l, this.isPreViewApp);
            if (!TextUtils.isEmpty(packageZipPrefix)) {
                this.f70186z = packageZipPrefix;
                n.a();
            }
        }
        if (TextUtils.isEmpty(this.f70186z)) {
            if (this.isPreViewApp && (isAppInstalled() || this.isInstantApp)) {
                this.isPreViewApp = false;
            }
            if (this.isPreViewApp) {
                g gVar = f.f73589a;
                if (TextUtils.isEmpty(gVar.f73602l)) {
                    int i12 = C0977a.f70187a[y.a.f73551l.ordinal()];
                    if (i12 == 1) {
                        this.f70186z = "http://wapp.m.taobao.com/";
                    } else if (i12 == 2) {
                        this.f70186z = "http://wapp.wapa.taobao.com/";
                    } else if (i12 != 3) {
                        this.f70186z = "http://wapp.m.taobao.com/";
                    } else {
                        this.f70186z = "http://wapp.waptest.taobao.com/";
                    }
                } else {
                    this.f70186z = gVar.f73602l;
                }
            } else {
                g gVar2 = f.f73589a;
                if (TextUtils.isEmpty(gVar2.f73601k)) {
                    int i13 = C0977a.f70187a[y.a.f73551l.ordinal()];
                    if (i13 == 1) {
                        this.f70186z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else if (i13 == 2) {
                        this.f70186z = "http://h5.wapa.taobao.com/";
                    } else if (i13 != 3) {
                        this.f70186z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else {
                        this.f70186z = "http://h5.waptest.taobao.com/";
                    }
                } else {
                    this.f70186z = gVar2.f73601k;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(this.f70186z);
        if ('/' != sb2.charAt(sb2.length() - 1)) {
            sb2.append(MMYYInputEditText.Separator);
        }
        sb2.append("app/");
        sb2.append(this.name);
        sb2.append("/app-");
        sb2.append(this.f70183s);
        if (!this.isPreViewApp && !y.a.f73551l.equals(EnvEnum.PRE) && this.f70185v.equals(this.installedVersion) && this.f70183s != this.installedSeq) {
            sb2.append("-incr");
        }
        sb2.append(".zip");
        return sb2.toString();
    }

    public boolean isAppInstalled() {
        return (0 == this.installedSeq || this.status == v0.b.ZIP_REMOVED) ? false : true;
    }
}
