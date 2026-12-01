package com.uc.webview.internal;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.core.app.q;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import com.uc.webview.base.v;
import com.uc.webview.base.w;
import com.uc.webview.export.WebView;
import com.uc.webview.internal.interfaces.ICore2Sdk;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.stats.z;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ICore2Sdk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f49390b = "b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ boolean f49391c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f49392a = new AtomicInteger(0);

    @Override // com.uc.webview.base.IExtender
    public final Object invoke(int i12, Object[] objArr) {
        int i13 = 3;
        try {
            switch (i12) {
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_INTERCEPT_TOUCH_EVENT /* -206059113 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnInterceptTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
                case 6051140:
                    return EnvInfo.d();
                case 51208322:
                    return EnvInfo.e();
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_OVER_SCROLLED /* 645920145 */:
                    if (objArr != null && objArr.length >= 5) {
                        ((WebView) objArr[0]).coreOnOverScrolled(((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Boolean) objArr[3]).booleanValue(), ((Boolean) objArr[4]).booleanValue());
                        return Boolean.TRUE;
                    }
                    break;
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_TOUCH_EVENT /* 1066264116 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
                default:
                    if (i12 == 1) {
                        d1.f49649c.a((String) objArr[0]);
                        return null;
                    }
                    if (i12 == 2) {
                        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                        if (!zBooleanValue) {
                            i13 = 2;
                        }
                        h.a();
                        if (h.f49405b.get() != i13) {
                            h.a(i13, zBooleanValue ? 7 : 8);
                        }
                        return null;
                    }
                    if (i12 == 3) {
                        String string = (String) objArr[0];
                        Runnable runnable = (Runnable) objArr[1];
                        long jLongValue = ((Long) objArr[2]).longValue();
                        if (string == null) {
                            string = runnable.toString();
                        }
                        com.uc.webview.base.task.l.a(new com.uc.webview.base.task.k(string, runnable), jLongValue);
                        return null;
                    }
                    if (i12 == 4) {
                        return w.a((String) objArr[0], "");
                    }
                    if (i12 == 5) {
                        String[] strArr = (String[]) objArr[0];
                        Object[] objArr2 = (Object[]) objArr[1];
                        if (!f49391c && (strArr == null || objArr2 == null || strArr.length != objArr2.length)) {
                            throw new AssertionError();
                        }
                        v vVarA = w.a();
                        for (int i14 = 0; i14 < strArr.length; i14++) {
                            String str = strArr[i14];
                            Object obj = objArr2[i14];
                            if (obj instanceof Boolean) {
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                vVarA.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    vVarA.f49274a.put(str, bool);
                                }
                            } else if (obj instanceof Long) {
                                Long l12 = (Long) obj;
                                l12.getClass();
                                vVarA.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    vVarA.f49274a.put(str, l12);
                                }
                            } else if (obj instanceof String) {
                                vVarA.a(str, (String) obj);
                            } else {
                                vVarA.a(str, obj.toString());
                            }
                        }
                        vVarA.a();
                        return null;
                    }
                    break;
            }
            String str2 = f49390b;
            StringBuilder sbA = q.a(i12, "unsupport id: ", ", params: ");
            sbA.append(Arrays.toString(objArr));
            Log.d(str2, sbA.toString());
            return null;
        } catch (Throwable th2) {
            Log.e(f49390b, "invoke failed", th2);
            return null;
        }
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onActivityStatus(int i12) {
        String str = f49390b;
        Log.i(str, "onActivityStatus: " + i12);
        int andSet = this.f49392a.getAndSet(i12);
        boolean z12 = (andSet == i12 || andSet == 0) ? false : true;
        if (i12 == 1) {
            if (z12) {
                com.uc.webview.internal.stats.v.f49861a.a(false);
                return;
            }
            return;
        }
        if (i12 != 2) {
            if (i12 == 3) {
                if (z12) {
                    com.uc.webview.internal.stats.v.f49861a.a(true);
                }
            } else if (i12 != 4) {
                if (i12 != 5) {
                    Log.w(str, "onActivityStatus invliad: " + i12);
                } else if (z12) {
                    com.uc.webview.internal.stats.v.f49861a.a(false);
                }
            }
        }
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onInitStatus(int i12, boolean z12) {
        d1.f49647a.a(i12, z12);
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onPageView(int i12, String str) {
        com.uc.webview.internal.stats.v.f49861a.getClass();
        z.a(i12, str, false);
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void postTask(String str, Runnable runnable) {
        if (str == null) {
            str = runnable.toString();
        }
        com.uc.webview.base.task.l.a(str, runnable);
    }
}
