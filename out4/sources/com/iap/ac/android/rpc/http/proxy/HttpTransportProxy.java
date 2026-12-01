package com.iap.ac.android.rpc.http.proxy;

import ag0.i;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iap.ac.android.common.json.JsonUtils;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.rpc.http.HttpTransportFactory;
import com.iap.ac.android.common.rpc.interfaces.AbstractHttpTransport;
import com.iap.ac.android.common.rpc.model.HttpMethod;
import com.iap.ac.android.common.rpc.model.HttpRequest;
import com.iap.ac.android.common.rpc.model.HttpResponse;
import com.iap.ac.android.rpc.http.error.HttpError;
import com.iap.ac.android.rpc.http.utils.HttpTransportUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpTransportProxy {
    private static final String TAG = HttpTransportUtils.logTag("HttpTransportProxy");
    private static AbstractHttpTransport mDefaultHttpTransport;

    public interface Delegate {
        void fillCustomizedHeaders(@NonNull Map<String, String> map);

        @NonNull
        String transformUrl(@NonNull String str);
    }

    public static class DelegateAdapter implements Delegate {
        @Override // com.iap.ac.android.rpc.http.proxy.HttpTransportProxy.Delegate
        public void fillCustomizedHeaders(@NonNull Map<String, String> map) {
        }

        @Override // com.iap.ac.android.rpc.http.proxy.HttpTransportProxy.Delegate
        @NonNull
        public String transformUrl(@NonNull String str) {
            return str;
        }
    }

    public static class ProxyInvocationHandler<T> implements InvocationHandler {

        @Nullable
        private Delegate mDelegate;

        @NonNull
        private Class<T> mFacadeClass;

        @NonNull
        private AbstractHttpTransport mHttpTransport;

        public ProxyInvocationHandler(@NonNull Class<T> cls, @NonNull AbstractHttpTransport abstractHttpTransport, @Nullable Delegate delegate) {
            this.mFacadeClass = cls;
            this.mHttpTransport = abstractHttpTransport;
            this.mDelegate = delegate;
        }

        @Nullable
        private Object performRequestInternal(@NonNull Method method, @NonNull HttpRequest httpRequest) throws Exception {
            String name = method.getName();
            ACLog.i(HttpTransportProxy.TAG, "[" + name + "] Request: " + httpRequest.data);
            HttpResponse httpResponsePerformRequest = this.mHttpTransport.performRequest(httpRequest);
            if (httpResponsePerformRequest == null) {
                throw HttpTransportUtils.createException(HttpError.ResponseIsNull, "Network response is null! methodName = " + name);
            }
            if (httpResponsePerformRequest.statusCode != 200) {
                String str = HttpTransportProxy.TAG;
                String str2 = httpRequest.url;
                String strValueOf = String.valueOf(httpResponsePerformRequest.statusCode);
                String str3 = httpResponsePerformRequest.statusMessage;
                StringBuilder sbC = i.c("Response error. url = ", str2, ", methodName = ", name, ", statusCode = ");
                sbC.append(strValueOf);
                sbC.append(", statusMessage = ");
                sbC.append(str3);
                ACLog.e(str, sbC.toString());
                throw HttpTransportUtils.createException(String.valueOf(httpResponsePerformRequest.statusCode), httpResponsePerformRequest.statusMessage);
            }
            Class<?> returnType = method.getReturnType();
            if (returnType == Void.class || returnType == Void.TYPE) {
                return null;
            }
            byte[] bArr = httpResponsePerformRequest.data;
            if (bArr != null && bArr.length > 0) {
                String str4 = new String(bArr);
                ACLog.i(HttpTransportProxy.TAG, "[" + name + "] Response: " + str4);
                if (returnType == String.class) {
                    return str4;
                }
                try {
                    return JsonUtils.fromJson(str4, (Class) returnType);
                } catch (Exception e) {
                    ACLog.e(HttpTransportProxy.TAG, "Parse response JSON failed, error = " + e.getMessage());
                    throw HttpTransportUtils.createException(HttpError.ParseResponseJsonFailed, e.getMessage());
                }
            }
            String str5 = HttpTransportProxy.TAG;
            String str6 = httpRequest.url;
            String strValueOf2 = String.valueOf(httpResponsePerformRequest.statusCode);
            String str7 = httpResponsePerformRequest.statusMessage;
            StringBuilder sbC2 = i.c("Cannot parse response. url = ", str6, ", methodName  = ", name, ", statusCode = ");
            sbC2.append(strValueOf2);
            sbC2.append(", statusMessage = ");
            sbC2.append(str7);
            ACLog.e(str5, sbC2.toString());
            throw HttpTransportUtils.createException(HttpError.ParseResponseFailed, "statusCode = " + httpResponsePerformRequest.statusCode + ", statusMessage = " + httpResponsePerformRequest.statusMessage);
        }

        @NonNull
        private static HttpMethod retrieveRequestMethod(@NonNull Method method) {
            HttpReqMethod httpReqMethod = (HttpReqMethod) method.getAnnotation(HttpReqMethod.class);
            return httpReqMethod != null ? httpReqMethod.value() : HttpMethod.GET;
        }

        @NonNull
        private String retrieveRequestUrl(@NonNull Method method) throws Exception {
            String strValue = ((HttpReqUrl) method.getAnnotation(HttpReqUrl.class)).value();
            Delegate delegate = this.mDelegate;
            if (delegate != null) {
                strValue = delegate.transformUrl(strValue);
            }
            if (TextUtils.isEmpty(strValue)) {
                throw HttpTransportUtils.createException(HttpError.UrlIsEmpty, "Facade HttpReqUrl can not be empty!");
            }
            return strValue;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(@Nullable Object obj, @NonNull Method method, @Nullable Object[] objArr) throws Exception {
            HashMap map;
            Object obj2;
            String name = method.getName();
            if ("toString".equals(name)) {
                return this.mFacadeClass.getSimpleName().concat("-ProxyInstance");
            }
            if ("hashCode".equals(name)) {
                return Integer.valueOf(this.mFacadeClass.getName().hashCode());
            }
            Thread threadCurrentThread = Thread.currentThread();
            String str = HttpTransportProxy.TAG;
            String name2 = threadCurrentThread.getName();
            String strValueOf = String.valueOf(threadCurrentThread.getId());
            String simpleName = this.mFacadeClass.getSimpleName();
            StringBuilder sbC = i.c("[", name2, " : ", strValueOf, "] Call Http transport proxy: ");
            sbC.append(simpleName);
            sbC.append(".");
            sbC.append(name);
            ACLog.v(str, sbC.toString());
            if (!method.isAnnotationPresent(HttpReqUrl.class)) {
                throw HttpTransportUtils.createException(HttpError.NoHttpReqUrlAnnotation, "Facade need HttpReqUrl annotation! methodName = " + name);
            }
            String strRetrieveRequestUrl = retrieveRequestUrl(method);
            ACLog.d(HttpTransportProxy.TAG, "[" + name + "] Request Url: " + strRetrieveRequestUrl);
            HttpMethod httpMethodRetrieveRequestMethod = retrieveRequestMethod(method);
            ACLog.d(HttpTransportProxy.TAG, "[" + name + "] Request Method: " + httpMethodRetrieveRequestMethod.method);
            String json = null;
            if (this.mDelegate != null) {
                map = new HashMap();
                this.mDelegate.fillCustomizedHeaders(map);
            } else {
                map = null;
            }
            if (objArr != null && objArr.length > 0 && (obj2 = objArr[0]) != null) {
                json = JsonUtils.toJson(obj2);
            }
            return performRequestInternal(method, new HttpRequest(strRetrieveRequestUrl, httpMethodRetrieveRequestMethod, map, json));
        }
    }

    public HttpTransportProxy(@NonNull Context context) {
        try {
            mDefaultHttpTransport = HttpTransportFactory.createHttpTransport(context);
        } catch (Exception e) {
            ACLog.e(TAG, "", e);
        }
    }

    public static <T> T getInterfaceProxy(@NonNull Class<T> cls) {
        return (T) getInterfaceProxy(cls, mDefaultHttpTransport);
    }

    public static <T> T getInterfaceProxy(@NonNull Class<T> cls, @NonNull AbstractHttpTransport abstractHttpTransport) {
        return (T) getInterfaceProxy(cls, abstractHttpTransport, null);
    }

    public static <T> T getInterfaceProxy(@NonNull Class<T> cls, @NonNull AbstractHttpTransport abstractHttpTransport, @Nullable Delegate delegate) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ProxyInvocationHandler(cls, abstractHttpTransport, delegate));
    }

    public static <T> T getInterfaceProxy(@NonNull Class<T> cls, @Nullable Delegate delegate) {
        return (T) getInterfaceProxy(cls, mDefaultHttpTransport, delegate);
    }
}
