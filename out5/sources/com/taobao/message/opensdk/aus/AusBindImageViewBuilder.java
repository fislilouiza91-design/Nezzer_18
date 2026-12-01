package com.taobao.message.opensdk.aus;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.a;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.aus.downloadtoken.GetDownloadToken;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.phenix.request.SchemeInfo;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AusBindImageViewBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AusBindImageViewBuilder";
    private Drawable error;
    private Integer height;
    private boolean ifInvalid;
    private GetResultListener<String, Object> listener;
    private String ossKey;
    private Drawable placeholder;
    private Integer rotation;
    private String url;
    private Integer width;

    public static class DefaultCacheKeyInspector extends CacheKeyInspector {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private Integer heigth;
        private String ossKey;
        private Integer rotation;
        private Integer width;

        public DefaultCacheKeyInspector(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
            this.ossKey = TextUtils.isEmpty(str) ? String.valueOf(System.currentTimeMillis()) : str;
            this.width = num;
            this.heigth = num2;
            this.rotation = num3;
        }

        private String getCacheKey(@NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "572545014")) {
                return (String) iSurgeon.surgeon$dispatch("572545014", new Object[]{this, str});
            }
            StringBuilder sb = new StringBuilder(str);
            sb.append("_");
            sb.append(this.ossKey);
            if (this.width != null) {
                sb.append("_");
                sb.append(this.width);
            }
            if (this.heigth != null) {
                sb.append("_");
                sb.append(this.heigth);
            }
            if (this.rotation != null) {
                sb.append("_");
                sb.append(this.rotation);
            }
            return sb.toString();
        }

        @Override // com.taobao.phenix.cache.CacheKeyInspector
        public String inspectDiskCacheKey(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "161759847") ? (String) iSurgeon.surgeon$dispatch("161759847", new Object[]{this, str, str2}) : getCacheKey("disk");
        }

        @Override // com.taobao.phenix.cache.CacheKeyInspector
        public String inspectMemoryCacheKey(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-531690421") ? (String) iSurgeon.surgeon$dispatch("-531690421", new Object[]{this, str, str2}) : getCacheKey("memory");
        }
    }

    private void bindImageView(@NonNull final ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902823219")) {
            iSurgeon.surgeon$dispatch("-1902823219", new Object[]{this, imageView});
            return;
        }
        Object tag = imageView.getTag(2131362213);
        if (tag instanceof AusBindImageViewBuilder) {
            ((AusBindImageViewBuilder) tag).cancel();
        }
        imageView.setTag(2131362213, this);
        imageView.setImageDrawable(this.placeholder);
        if (TextUtils.isEmpty(this.url)) {
            bindImageViewByOsskey(imageView);
        } else {
            Phenix.instance().load(this.url, new DefaultCacheKeyInspector(this.ossKey, this.width, this.height, this.rotation)).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.message.opensdk.aus.AusBindImageViewBuilder.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1282735475")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-1282735475", new Object[]{this, failPhenixEvent})).booleanValue();
                    }
                    MessageLog.e(AusBindImageViewBuilder.TAG, "loadUrl error");
                    AusBindImageViewBuilder.this.bindImageViewByOsskey(imageView);
                    return false;
                }
            }).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.message.opensdk.aus.AusBindImageViewBuilder.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2079122606")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-2079122606", new Object[]{this, succPhenixEvent})).booleanValue();
                    }
                    if (succPhenixEvent.getDrawable() != null && !succPhenixEvent.isIntermediate()) {
                        AusBindImageViewBuilder.this.setDrawable(imageView, succPhenixEvent.getDrawable());
                        imageView.setTag(2131367485, AusBindImageViewBuilder.this.url);
                    }
                    return true;
                }
            }).fetch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindImageViewByOsskey(@NonNull final ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91540506")) {
            iSurgeon.surgeon$dispatch("-91540506", new Object[]{this, imageView});
        } else if (!TextUtils.isEmpty(this.ossKey)) {
            getRemoteUrlByOssKey(this.ossKey, this.width, this.height, this.rotation, new GetResultListener<String, Object>() { // from class: com.taobao.message.opensdk.aus.AusBindImageViewBuilder.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-424319412")) {
                        iSurgeon2.surgeon$dispatch("-424319412", new Object[]{this, str, str2, obj});
                        return;
                    }
                    AusBindImageViewBuilder.this.switchImage2Error(imageView);
                    if (AusBindImageViewBuilder.this.listener != null) {
                        AusBindImageViewBuilder.this.listener.onError(str, str2, obj);
                    }
                }

                public void onSuccess(String str, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "174388839")) {
                        iSurgeon2.surgeon$dispatch("174388839", new Object[]{this, str, obj});
                        return;
                    }
                    if (!AusBindImageViewBuilder.this.ifInvalid) {
                        PhenixCreator phenixCreatorLoad = Phenix.instance().load(str, new DefaultCacheKeyInspector(AusBindImageViewBuilder.this.ossKey, AusBindImageViewBuilder.this.width, AusBindImageViewBuilder.this.height, AusBindImageViewBuilder.this.rotation));
                        phenixCreatorLoad.placeholder(AusBindImageViewBuilder.this.placeholder);
                        phenixCreatorLoad.error(AusBindImageViewBuilder.this.error);
                        phenixCreatorLoad.into(imageView);
                        imageView.setTag(2131367485, AusBindImageViewBuilder.this.url);
                    }
                    if (AusBindImageViewBuilder.this.listener != null) {
                        AusBindImageViewBuilder.this.listener.onSuccess(str, obj);
                    }
                }
            });
        } else {
            MessageLog.e(TAG, "osskey is null");
            switchImage2Error(imageView);
        }
    }

    @Nullable
    private Drawable getDrawableByRes(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687284266")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-687284266", new Object[]{this, Integer.valueOf(i)});
        }
        try {
            Resources resources = Env.getApplication().getResources();
            Resources.Theme theme = Env.getApplication().getTheme();
            ThreadLocal threadLocal = a.a;
            return a.a.a(resources, i, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private void getRemoteUrlByOssKey(@NonNull String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @NonNull GetResultListener<String, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122780768")) {
            iSurgeon.surgeon$dispatch("122780768", new Object[]{this, str, num, num2, num3, getResultListener});
        } else {
            new GetDownloadToken().getDownloadToken(str, num, num2, num3, getResultListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawable(@NonNull ImageView imageView, Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100410604")) {
            iSurgeon.surgeon$dispatch("-1100410604", new Object[]{this, imageView, drawable});
        } else {
            if (this.ifInvalid) {
                return;
            }
            imageView.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchImage2Error(@NonNull ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610651853")) {
            iSurgeon.surgeon$dispatch("-1610651853", new Object[]{this, imageView});
            return;
        }
        if (this.ifInvalid) {
            return;
        }
        imageView.setImageDrawable(null);
        Drawable drawable = this.error;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.q(imageView, drawable);
        imageView.setTag(2131367485, null);
    }

    public void bind(@NonNull ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036441297")) {
            iSurgeon.surgeon$dispatch("2036441297", new Object[]{this, imageView});
        } else {
            bindImageView(imageView);
        }
    }

    public void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490862266")) {
            iSurgeon.surgeon$dispatch("1490862266", new Object[]{this});
        } else {
            this.ifInvalid = true;
        }
    }

    public AusBindImageViewBuilder error(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427799814")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("1427799814", new Object[]{this, drawable});
        }
        this.error = drawable;
        return this;
    }

    public AusBindImageViewBuilder errorRes(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135402461")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("2135402461", new Object[]{this, num});
        }
        this.error = getDrawableByRes(num.intValue());
        return this;
    }

    public AusBindImageViewBuilder height(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822234546")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-1822234546", new Object[]{this, num});
        }
        this.height = num;
        return this;
    }

    public AusBindImageViewBuilder local(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503441661")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-503441661", new Object[]{this, str});
        }
        this.url = SchemeInfo.wrapFile(str);
        return this;
    }

    public AusBindImageViewBuilder ossKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600442166")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-600442166", new Object[]{this, str});
        }
        this.ossKey = str;
        return this;
    }

    public AusBindImageViewBuilder placeholder(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282187761")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("1282187761", new Object[]{this, drawable});
        }
        this.placeholder = drawable;
        return this;
    }

    public AusBindImageViewBuilder placeholderRes(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796705784")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-1796705784", new Object[]{this, num});
        }
        this.placeholder = getDrawableByRes(num.intValue());
        return this;
    }

    public AusBindImageViewBuilder remoteUrlListener(GetResultListener<String, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014466002")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("2014466002", new Object[]{this, getResultListener});
        }
        this.listener = getResultListener;
        return this;
    }

    public AusBindImageViewBuilder rotation(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005720471")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("1005720471", new Object[]{this, num});
        }
        this.rotation = num;
        return this;
    }

    public AusBindImageViewBuilder url(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110449977")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("-110449977", new Object[]{this, str});
        }
        this.url = str;
        return this;
    }

    public AusBindImageViewBuilder width(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253604785")) {
            return (AusBindImageViewBuilder) iSurgeon.surgeon$dispatch("253604785", new Object[]{this, num});
        }
        this.width = num;
        return this;
    }
}
